package com.example.controller;
import com.example.entity.*;
import com.example.mapper.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.var;
import org.apache.commons.io.FileUtils;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/chajianji")
@EnableScheduling

public class chajianji {

    @Resource
    private ChipDao chipDao;
    @Resource
    private GripperDao gripperDao;
    @Resource
    private FixtureDao fixtureDao;
    @Resource
    private FixturewidthDao fixturewidthDao;

    @Resource
    private ShutdownrecordDao shutdownrecordDao;

    @Resource
    private UtilizationrecordDao utilizationrecordDao;

    String gripperfilepath="/www/wwwroot/chajianji/gripper";
    String chipfilepath="/www/wwwroot/chajianji/chip";
    String gripperextractfilepath="/www/wwwroot/chajianji/gripper-extract";
    String chipextractfilepath="/www/wwwroot/chajianji/chip-extract";

    @GetMapping("/chiplist")
    public List<Chip> getChipList() {
        return  chipDao.selectAll();
    }

    @GetMapping("/gripperlist")
    public List<Gripper> getGripperList() {
        return  gripperDao.selectAll();
    }

    @GetMapping("/fixturelist")
    public List<Fixture> getFixtureList() {
        return fixtureDao.selectAll();
    }

    @GetMapping("/fixturewidthlist")
    public List<Fixturewidth> getFixtureWidthList() {
        return fixturewidthDao.selectAll();
    }

    @PostMapping("/query/chip")
    public String queryChip(@RequestParam("chipCode") String chipCode) {
        Chip chip =  chipDao.selectByPrimaryKey(chipCode);
        if(chip != null) {return "exist";}
        else {return "not exist";}
        }

    @PostMapping("/query/gripper")
    public String queryGripper(@RequestParam("gripperName") String gripperName) {
        Gripper gripper =  gripperDao.selectByPrimaryKey(gripperName);
        if(gripper != null) {return "exist";}
        else {return "not exist";}
    }

    @PostMapping("/query/gripper/componentdata")
    public String queryGripperComponentData(@RequestParam("gripperName") String gripperName) {
        Gripper gripper =  gripperDao.selectByPrimaryKey(gripperName);
        return gripper.getComponentdata();
    }

    @PostMapping("upload/chipfile")
    public String uploadChip(@RequestParam("file") MultipartFile file) {
        if(!file.isEmpty()) {
            try
            {
                // 指定元件库保存的路径
                Path destinationPath = Paths.get(chipextractfilepath).resolve(file.getOriginalFilename());
                // 将文件保存到临时路径
                Files.copy(file.getInputStream(), destinationPath, StandardCopyOption.REPLACE_EXISTING);
                //解压元件库
                ZipAndXmlParser zipAndXmlParser =new ZipAndXmlParser();
                zipAndXmlParser.unzip(destinationPath);
                //解析xml
                String filenameWithoutExtenion = zipAndXmlParser.GetFileNameWithoutExtension(destinationPath.getFileName().toString());
                String xmlfilepath=destinationPath.getParent().toString()+ File.separator+
                        filenameWithoutExtenion+File.separator+filenameWithoutExtenion+".xml";
                Chip chip =  new Chip();
                List<String>imagefilenamelist=zipAndXmlParser.parseChipXmlFile(xmlfilepath,chip);
                //计算hash
                List<String>filePaths=new ArrayList<>();
                filePaths.add(xmlfilepath);
                for(String filename:imagefilenamelist)
                {
                    String bmpfilepath=destinationPath.getParent().toString()+File.separator+
                            filenameWithoutExtenion+File.separator+filename+".bmp";
                    String templatepath=destinationPath.getParent().toString()+File.separator+
                            filenameWithoutExtenion+File.separator+filename+".template";
                    filePaths.add(bmpfilepath);
                    filePaths.add(templatepath);
                }
                chip.setMd5(zipAndXmlParser.mergeHashes(filePaths));
                //更新数据表
                if(chipDao.selectByPrimaryKey(chip.getChipcode())!=null)
                {
                    try {
                        chipDao.updateByPrimaryKey(chip);
                        //覆盖原文件
                        Path destinationPath1 = Paths.get(chipfilepath).resolve(file.getOriginalFilename());
                        Files.copy(file.getInputStream(), destinationPath1, StandardCopyOption.REPLACE_EXISTING);
                    }
                    catch (Exception e)
                    {
                        return "Error occured "+e.getMessage();
                    }
                    finally {
                        String extractpath=destinationPath.getParent().toString()+File.separator+filenameWithoutExtenion;
                        Files.delete(destinationPath);
                        try {
                            FileUtils.deleteDirectory(new File(extractpath));
                        } catch (IOException e) {
                            e.printStackTrace();
                            return "Error occured "+e.getMessage();
                        }
                    }
                }
                //插入数据表
                else
                {
                    try {
                        chipDao.insertByChip(chip);
                        //将文件保存到正式路径
                        Path destinationPath1 = Paths.get(chipfilepath).resolve(file.getOriginalFilename());
                        Files.copy(file.getInputStream(), destinationPath1, StandardCopyOption.REPLACE_EXISTING);
                    }
                    catch (Exception e)
                    {
                        return "Error occured "+e.getMessage();
                    }
                    finally {
                        String extractpath=destinationPath.getParent().toString()+File.separator+filenameWithoutExtenion;
                        Files.delete(destinationPath);
                        try {
                            FileUtils.deleteDirectory(new File(extractpath));
                        } catch (IOException e) {
                            e.printStackTrace();
                            return "Error occured "+e.getMessage();
                        }
                    }
                }
                return  "success";
            }
            catch (IOException | NoSuchAlgorithmException e)
            {
                return "Error occured "+e.getMessage();
            }
        }
        else
        {
            return "file is null";
        }
    }

    @PostMapping("upload/gripperfile")
    public String uploadGripper(@RequestParam("file") MultipartFile file) {
        if(!file.isEmpty()) {
            try
            {
                //指定夹头库临时路径
                Path destinationPath = Paths.get(gripperextractfilepath).resolve(file.getOriginalFilename());
                //保存文件
                Files.copy(file.getInputStream(), destinationPath, StandardCopyOption.REPLACE_EXISTING);
                //解压夹头库库
                ZipAndXmlParser zipAndXmlParser =new ZipAndXmlParser();
                zipAndXmlParser.unzip(destinationPath);
                //解析xml
                String filenameWithoutExtenion = zipAndXmlParser.GetFileNameWithoutExtension(destinationPath.getFileName().toString());
                String xmlfilepath=destinationPath.getParent().toString()+File.separator+
                        filenameWithoutExtenion+File.separator+filenameWithoutExtenion+".xml";
                Gripper gripper =  new Gripper();
                zipAndXmlParser.parseGripperXmlFile(xmlfilepath,gripper);
                //计算hash
                String md5=zipAndXmlParser.bytesToHex(ZipAndXmlParser.calculateFileHash(xmlfilepath));
                gripper.setMd5(md5);
                //更新数据表
                if(gripperDao.selectByPrimaryKey(gripper.getGrippername())!=null)
                {
                    try {
                        gripperDao.updateByPrimaryKey(gripper);
                        //覆盖原文件
                        Path destinationPath1 = Paths.get(gripperfilepath).resolve(file.getOriginalFilename());
                        Files.copy(file.getInputStream(), destinationPath1, StandardCopyOption.REPLACE_EXISTING);
                    }
                    catch (Exception e)  //插入数据表报错,直接返回错误，不会保存元件库
                    {
                        return "Error occured "+e.getMessage();
                    }
                    finally
                    {
                        //删除临时路径文件和临时文件
                        String extractpath=destinationPath.getParent().toString()+File.separator+filenameWithoutExtenion;
                        Files.delete(destinationPath);
                        try {
                            FileUtils.deleteDirectory(new File(extractpath));
                        } catch (IOException e) {
                            e.printStackTrace();
                            return "Error occured "+e.getMessage();
                        }
                    }
                }
                //插入数据表
                else
                {
                    try {
                        gripperDao.insertByGripper(gripper);
                        //将文件保存到正式路径
                        Path destinationPath1 = Paths.get(gripperfilepath).resolve(file.getOriginalFilename());
                        Files.copy(file.getInputStream(), destinationPath1, StandardCopyOption.REPLACE_EXISTING);
                    }
                    catch (Exception e)
                    {
                        return "Error occured "+e.getMessage();
                    }
                    finally
                    {   //删除临时路径和zip文件
                        String extractpath=destinationPath.getParent().toString()+File.separator+filenameWithoutExtenion;
                        Files.delete(destinationPath);
                        try {
                            FileUtils.deleteDirectory(new File(extractpath));
                        } catch (IOException e) {
                            e.printStackTrace();
                            return "Error occured "+e.getMessage();
                        }
                    }
                }
                return  "success";
            }
            catch (IOException | NoSuchAlgorithmException e)
            {
                return "Error occured "+e.getMessage();
            }
        }
        else
        {
            return "file is null";
        }
    }

    @PostMapping("/match/gripper/componentdata")
    public String matchGripperComponentData(@RequestParam("gripperName") String gripperName) {
        Gripper gripper =  gripperDao.selectByPrimaryKey(gripperName);
        ObjectMapper mapper = new ObjectMapper();
        try {
            List<String> chipcodelist = mapper.readValue(gripper.getComponentdata(), new TypeReference<List<String>>() {});
            if(!chipcodelist.isEmpty())
            {
                for(var chipcode : chipcodelist)
                {
                    if(chipDao.selectByPrimaryKey(chipcode)==null)
                    {
                        return "元件库缺失:"+chipcode;
                    }
                }
                for(var chipcode : chipcodelist)
                {
                    Chip chip =new Chip();
                    chip.setChipcode(chipcode);
                    chip.setGripperfile(gripperName);
                    chipDao.updategripperfilebychipcode(chip);
                }
                gripperDao.updatemathchbygrippername(gripperName);
                return "success";
            }
           else
            {
                return "夹头库信息缺失";
            }
        }
        catch (IOException e) {
            return e.getMessage();
        }
    }

    @PostMapping("/delete/chiplist")
    public String deletechiplist(@RequestParam("chipCode") String chipCode)
    {
        try
        {
            Path filePath = Paths.get(chipfilepath,"/"+chipCode+".zip");
            if(Files.exists(filePath))
            {
                try
                {
                    Files.delete(filePath);
                    chipDao.deleteByPrimaryKey(chipCode);
                    return "success";
                }
                catch (IOException e)
                {
                    return "Error occured "+e.getMessage();
                }
            }
            else
            {
                return "元件库文件不存在";
            }

        }
        catch (Exception e)
        {
            return "Error occured "+e.getMessage();
        }
    }
    @PostMapping("/delete/gripperlist")
    public String deletegripperlist(@RequestParam("gripperName") String gripperName)
    {
        try
        {
            Path filePath = Paths.get(gripperfilepath,"/"+gripperName+".zip");
            if(Files.exists(filePath))
            {
                try
                {
                    Files.delete(filePath);
                    gripperDao.deleteByPrimaryKey(gripperName);
                    return "success";
                }
                catch (IOException e)
                {
                    return "Error occured "+e.getMessage();
                }
            }
            else
            {
                return "夹头库文件不存在";
            }

        }
        catch (Exception e)
        {
            return "Error occured "+e.getMessage();
        }
    }

    @PostMapping("insert/fixture")
    public String insertFixture(@RequestBody Fixture fixture)
    {
        try {
            fixtureDao.insertByFixture(fixture);
            return "success";
        }
        catch (Exception e)
        {
            return "Error occured "+e.getMessage();
        }
    }

    @PostMapping("delete/fixture")
    public String deletefixture(@RequestBody Fixture fixture)
    {
        try
        {
            fixtureDao.deleteByPrimaryKey(fixture.getFixturename());
            return "success";
        }
        catch (Exception e)
        {
            return "Error occured "+e.getMessage();
        }
    }

    @PostMapping("update/fixture")
    public  String updatefixture(@RequestBody  Fixture fixture)
    {
        try
        {
            fixtureDao.updateByPrimaryKey(fixture);
            return "success";
        }
        catch (Exception e)
        {
            return "Error occured "+e.getMessage();
        }
    }

    @PostMapping("select/fixture")
    public List<Fixture> selectfixtureByType(@RequestBody Fixture fixture)
    {
        try
        {
            return fixtureDao.selectByType(fixture.getFixturetype());
        }
        catch (Exception e)
        {
            return null;
        }
    }

    @PostMapping("select/fixturewidthcode")
    public Fixturewidth selectfixturewidthcode(@RequestBody Fixturewidth fixturewidth)
    {
        try
        {
            return fixturewidthDao.selectByPrimaryKey(fixturewidth.getWidth());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    @PostMapping("update/chiplist")
    public  String updatechiplist(@RequestBody Chip chip)
    {
        try {
            chipDao.updatefixtureBychipcode(chip);
            return "success";
        }
        catch (Exception e)
        {
            return "Error occured "+e.getMessage();
        }
    }

    @PostMapping("insert/downtimerecord")
    public String insertdowntimerecord(@RequestBody Shutdownrecord shutdownrecord)
    {
        try{
            shutdownrecordDao.insert(shutdownrecord);
            return "success";
        }
        catch (Exception e)
        {
            return "Error occured "+e.getMessage();
        }
    }

    @PostMapping("insert/utilizationrecord")
    public String insertutilizationrecord(@RequestBody Utilizationrecord utilizationrecord)
    {
        try{
            utilizationrecordDao.insert(utilizationrecord);
            return "success";
        }
        catch (Exception e)
        {
            return "Error occured "+e.getMessage();
        }
    }

    @GetMapping("query/downtimerecord")
    public List<Shutdownrecord> queryshutdownrecord(@RequestParam String linenumber,
                                                    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
                                                    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime)
    {
        try{
            List<Shutdownrecord> shutdownrecordList = shutdownrecordDao.selectByCondition(linenumber, startTime, endTime);
            //System.out.println(shutdownrecordList);
            return shutdownrecordList;
        }
        catch (Exception e)
        {
            //System.out.println("error occured "+e.getMessage());
            return null;
        }
    }

}
