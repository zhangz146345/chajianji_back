package com.example.controller;

import com.example.entity.Chip;
import com.example.entity.Gripper;
import com.example.mapper.ChipDao;
import com.example.mapper.GripperDao;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

@RestController
@RequestMapping("/api")

public class lixianbianchenggongju {

    String gripperfilepath="/www/wwwroot/chajianji/gripper";
    String chipfilepath="/www/wwwroot/chajianji/chip";

    @Resource
    private ChipDao chipDao;

    @Resource
    private GripperDao gripperDao;

    @PostMapping("/query/chip")
    public List<Chip> queryChip(@RequestBody List<String> chipcodeList) {
        List<Chip> chipList = new LinkedList<>();
        try{
            for (String chipcode : chipcodeList)
            {
                Chip chip = chipDao.selectByPrimaryKey(chipcode);
                if (chip != null)
                {
                    chipList.add(chipDao.selectByPrimaryKey(chipcode));
                }
            }
            return chipList;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    @PostMapping("query/gripper")
    public List<Gripper> queryGripper(@RequestBody List<String> grippercodeList) {
        List<Gripper> gripperList = new LinkedList<>();
        try{
            for(String grippercode : grippercodeList)
            {
                Gripper gripper = gripperDao.selectByPrimaryKey(grippercode);
                if (gripper != null)
                {
                    gripperList.add(gripperDao.selectByPrimaryKey(grippercode));
                }
            }
            return gripperList;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }
    @PostMapping("/download/chip")
    public ResponseEntity<FileSystemResource> downloadChip(@RequestParam("chipCode") String chipCode) throws IOException {
        String filePath=chipfilepath+"/"+chipCode+".zip";
        FileSystemResource resource= new FileSystemResource(filePath);
        HttpHeaders headers=new HttpHeaders();
        String contentDisposition = "attachment; filename=\"" + resource.getFilename() + "\"";
        headers.add("Content-Disposition",contentDisposition);
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(resource.contentLength())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }

    @PostMapping("/download/gripper")
    public ResponseEntity<FileSystemResource> downloadGripper(@RequestParam("gripperName") String grippername) throws IOException {
        String filePath=gripperfilepath+"/"+grippername+".zip";
        FileSystemResource resource= new FileSystemResource(filePath);
        HttpHeaders headers=new HttpHeaders();
        String contentDisposition = "attachment; filename=\"" + resource.getFilename() + "\"";
        headers.add("Content-Disposition",contentDisposition);
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(resource.contentLength())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }

}
