package hdc.edu.cn.controller;

import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.dto.EchartsDto;
import hdc.edu.cn.mapper.EchartsMapper;
import hdc.edu.cn.mapper.StockIoRecordsMapper;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
@RestController
@RequestMapping("/common")
public class CommonController {
    @Value("${net.path}")
    private String basePath;

    @Autowired
    private EchartsMapper echartsMapper;
    /**
     * 文件下载
     */
    @GetMapping("/download")
    public void download(String name, HttpServletResponse response){
        try {
            //输入流，通过输入流读取文件内容
            FileInputStream fileInputStream = new FileInputStream(new File(basePath + name));
            //输出流，通过输出流将文件写回浏览器
            ServletOutputStream outputStream = response.getOutputStream();
            response.setContentType("image/jpeg");
            int len = 0;
            byte[] bytes = new byte[1024];
            while ((len = fileInputStream.read(bytes)) != -1){
                outputStream.write(bytes,0,len);
                outputStream.flush();
            }
            //关闭资源
            outputStream.close();
            fileInputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * 图片上传
     */
    @PostMapping("/upload")
    public AjaxResult upload(MultipartFile file){
        //获取上传的原始图片名
        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        //使用UUID重新生成图片的名称，防止文件名称重复造成图片覆盖
        String fileName = UUID.randomUUID().toString() + suffix;
        //创建一个目录对象
        File dir = new File(basePath);
        //判断当前目录是否存在
        if(!dir.exists()){
            //目录不存在，则创建
            dir.mkdirs();
        }
        try {
            //将上传的图片转存到指定位置
            File targetFile = new File(dir, fileName);
            file.transferTo(targetFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return AjaxResult.success(fileName);
    }

    @PostMapping("/trend")
    public AjaxResult trend(@RequestBody EchartsDto dto){
        Integer year = dto.getYear();
        List<EchartsDto> data = echartsMapper.getMonthlyQuantity(year);
        return AjaxResult.success(data);
    }

    @PostMapping("/typePie")
    public AjaxResult typePie() {

        List<Map<String, Object>> data = echartsMapper.getItemTypePie();
        return AjaxResult.success(data);
    }

    @GetMapping("/stockAlerts")
    public AjaxResult stockAlerts() {
        List<EchartsDto> list = echartsMapper.getStockAlerts();
        return AjaxResult.success(list);
    }

    @GetMapping("/summary")
    public AjaxResult getSummary() {
        Integer totalToday = echartsMapper.getTotalToday();
        Integer availableComputerCount = echartsMapper.getAvailableComputerCount();
        Map<String, Integer> monthInOut = echartsMapper.getMonthInOut();
        Map<String, Integer> dayInOut = echartsMapper.getDayInOut();

        Map<String, Object> result = new HashMap<>();
        result.put("totalToday", totalToday);
        result.put("availableComputerCount", availableComputerCount);
        result.put("monthIn", monthInOut.getOrDefault("monthIn", 0));
        result.put("monthOut", monthInOut.getOrDefault("monthOut", 0));
        result.put("dayIn", dayInOut.getOrDefault("dayIn", 0));
        result.put("dayOut", dayInOut.getOrDefault("dayOut", 0));

        return AjaxResult.success(result);
    }

}
