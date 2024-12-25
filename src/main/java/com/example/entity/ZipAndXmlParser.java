package com.example.entity;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


public class ZipAndXmlParser {

    public static void unzip(Path zipFilePath)throws IOException
    {
        String extractPath = zipFilePath.getParent().toString();
        try(ZipArchiveInputStream zipIn = new ZipArchiveInputStream(Files.newInputStream(zipFilePath)))
        {
            ZipArchiveEntry entry;
            while((entry = zipIn.getNextZipEntry()) != null)
            {
                String filepath = extractPath+File.separator+entry.getName();
                if(entry.isDirectory())
                {
                    Files.createDirectories(Paths.get(filepath));
                }
                else
                {
                    extractFile(zipIn,filepath);
                }

            }

        }
    }

    public static void extractFile(ZipArchiveInputStream zipIn, String filepath)throws IOException
    {
        try(BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filepath)))
        {
            byte[] bytesIn = new byte[4096];
            int read=0;
            while((read=zipIn.read(bytesIn))!=-1)
            {
                bos.write(bytesIn,0,read);
            }
        }
    }
    public String GetFileNameWithoutExtension(String fileName)
    {
        String fileNameWithoutExtension=new String();
        int i = fileName.lastIndexOf('.');
        if(i!=-1)
        {
            fileNameWithoutExtension = fileName.substring(0,i);
        }
        return  fileNameWithoutExtension;
    }
    public static List<String> parseChipXmlFile(String filepath,Chip chip) throws IOException
    {
        List<String> list=new ArrayList<String>();
        try
        {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(filepath);
            // 标准化XML结构
            document.getDocumentElement().normalize();
            // 获取根元素
            Element root =document.getDocumentElement();
            NodeList nodes = root.getChildNodes();
            for(int i=0;i<nodes.getLength();i++)
            {
                Node node = nodes.item(i);
                if(node.getNodeName().equals("Name"))
                {
                    chip.setChipcode(node.getTextContent());
                }
                else if(node.getNodeName().equals("ChipNotes"))
                {
                    chip.setChipnote(node.getTextContent());
                }
                else if(node.getNodeName().equals("ChipCube"))
                {
                    NodeList nodes1 = node.getChildNodes();
                    for(int j=0;j<nodes1.getLength();j++)
                    {
                        Node node1 = nodes1.item(j);
                        if(node1.getNodeName().equals("Length"))
                        {
                            chip.setChiplength(node1.getTextContent());
                        }
                        else if(node1.getNodeName().equals("Width"))
                        {
                            chip.setChipwidth(node1.getTextContent());
                        }
                        else if(node1.getNodeName().equals("Height"))
                        {
                            chip.setChipheight(node1.getTextContent());
                        }
                        else if(node1.getNodeName().equals("PinHeight"))
                        {
                            chip.setChippinheight(node1.getTextContent());
                        }
                    }
                }
                else if(node.getNodeName().equals("ChipTemplates"))
                {
                   NodeList nodes1 = node.getChildNodes();
                   StringBuilder imagefile= new StringBuilder();
                    for(int j=0;j<nodes1.getLength();j++)
                    {
                        Node node1 = nodes1.item(j);
                        if(node1.getNodeName().equals("ChipTemplate"))
                        {
                            NodeList nodes2 = node1.getChildNodes();
                            for(int k=0;k<nodes2.getLength();k++)
                            {
                                Node node2 = nodes2.item(k);
                                if(node2.getNodeName().equals("TemplateName"))
                                {
                                    imagefile.append(node2.getTextContent()).append(" ");
                                    list.add(node2.getTextContent());
                                }
                            }
                        }
                    }
                    chip.setImagefile(imagefile.toString());
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return list;
    }
    public static void parseGripperXmlFile(String filepath,Gripper gripper) throws IOException
    {
        List<String> chiplist=new LinkedList<String>();
        ObjectMapper mapper = new ObjectMapper();
        try
        {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(filepath);
            // 标准化XML结构
            document.getDocumentElement().normalize();
            // 获取根元素
            Element root =document.getDocumentElement();
            NodeList nodes = root.getChildNodes();
            for(int i=0;i<nodes.getLength();i++)
            {
                Node node = nodes.item(i);
                if(node.getNodeName().equals("GripperStyleName"))
                {
                    gripper.setGrippername(node.getTextContent());
                }
                else if(node.getNodeName().equals("StyleHeight"))
                {
                    gripper.setGripperheight(node.getTextContent());
                }
                else if(node.getNodeName().equals("ChipNames"))
                {
                    NodeList nodes1 = node.getChildNodes();
                    for (int j=0;j<nodes1.getLength();j++)
                    {
                        Node node1 = nodes1.item(j);
                        if(node1.getNodeName().equals("string"))
                        {
                            chiplist.add(node1.getTextContent());
                        }
                    }
                }
            }
            String json=mapper.writeValueAsString(chiplist);
            gripper.setComponentdata(json);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public  static byte[] calculateFileHash(String filePath) throws IOException, NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("MD5");
        try (FileInputStream fis = new FileInputStream(filePath)) {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = fis.read(buffer)) != -1) {
                digest.update(buffer, 0, read);
            }
        }
        return digest.digest();
    }

    public static String mergeHashes(List<String>filePaths) throws IOException, NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("MD5");
        for (String filePath : filePaths) {
            byte[] fileHash = calculateFileHash(filePath);
            digest.update(fileHash);
        }
        return bytesToHex(digest.digest());
    }

    public  static String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            hexString.append(String.format("%02x", b));
        }
        return hexString.toString();
    }
}
