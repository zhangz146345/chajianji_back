package com.example;
import com.example.entity.Insertmachine;
import com.example.entity.Shutdownrecord;
import com.example.entity.Utilizationrecord;
import com.example.mapper.InsertmachineDao;
import com.example.mapper.ShutdownrecordDao;
import com.example.mapper.UtilizationrecordDao;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component

public class TimeTask {

    private static final DateTimeFormatter MINUTE_FORMAT = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
    @Resource
    public   ShutdownrecordDao shutdownrecordDao;
    @Resource
    public UtilizationrecordDao utilizationrecordDao;
    @Resource
    public InsertmachineDao insertmachineDao;

    @Scheduled(cron = "59 59 23 * * ?")  //每天23:59:59执行定时器，用于计算稼动率
    public void calcUtilization() {
        List<Insertmachine> insertmachineList=insertmachineDao.selectTotalLine();
        for(Insertmachine insertmachine:insertmachineList){

            LocalDateTime recordtime= LocalDateTime.now();
            System.out.println("每日任务执行：" + insertmachine.getLinenumber()+","+recordtime);
            List<Shutdownrecord> shutdownrecordList=shutdownrecordDao.selectByCondition(insertmachine.getLinenumber(), LocalDate.now().atStartOfDay(),LocalDate.now()
                    .atTime(23, 59, 59));
            Double totaldowntimelong=calcTotalDowntime(shutdownrecordList);
            String utilization=String.format("%.2f",(1.0-totaldowntimelong/1440.0));
            Utilizationrecord utilizationrecord=new Utilizationrecord();
            utilizationrecord.setUtilization(utilization);
            utilizationrecord.setLinenumber(insertmachine.getLinenumber());
            utilizationrecord.setRecordtime(Date.from(
                    recordtime.atZone(ZoneId.systemDefault())
                            .toInstant()) );
            utilizationrecordDao.insert(utilizationrecord);//插入数据
        }
        //删除第三天前的停机记录 只保留三天
        shutdownrecordDao.deleteByTimeRange(LocalDate.now().minusDays(3).atStartOfDay(),LocalDate.now().minusDays(3).atTime(23, 59, 59));
    }

    @Scheduled(fixedRate = 30 * 60 * 1000)  //30分钟执行一次，用于判断线体是否停机
    public void shutdownDetection() {
        List<Insertmachine> insertmachineList=insertmachineDao.selectTotalLine();
        for(Insertmachine insertmachine:insertmachineList){
            List<Shutdownrecord> shutdownrecordList=shutdownrecordDao.selectByCondition(insertmachine.getLinenumber(),LocalDateTime.now().minusMinutes(30),LocalDateTime.now());
            if(shutdownrecordList!=null&&shutdownrecordList.size()>0){ //有记录表示停机
                Insertmachine insertmachine1=new Insertmachine();
                insertmachine1.setLinenumber(insertmachine.getLinenumber());
                insertmachine1.setLinestate("停机");
                insertmachineDao.updateByPrimaryKey(insertmachine1);
            }
            else //无记录，表示没停机
            {
                Insertmachine insertmachine1=new Insertmachine();
                insertmachine1.setLinenumber(insertmachine.getLinenumber());
                insertmachine1.setLinestate("运行");
                insertmachineDao.updateByPrimaryKey(insertmachine1);
            }
        }
    }

    public static double calcTotalDowntime(List<Shutdownrecord> shutdownrecordList) {

        // 1. 按分钟分组，取每组最大的 downtimelong
        Map<String, Double> maxPerMinute = shutdownrecordList.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getDowntime().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().format(MINUTE_FORMAT),   // 分组键：yyyyMMddHHmm
                        Collectors.mapping(r -> Double.parseDouble(r.getDowntimelong()),  // 把 String→double
                                Collectors.maxBy(Double::compare))            // 取最大
                ))
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey,
                        e -> e.getValue().orElse(0.0)));                // Optional→double

        // 2. 累加所有最大值
        return maxPerMinute.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();
    }
}
