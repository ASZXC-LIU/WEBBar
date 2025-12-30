package hdc.edu.cn.controller;

import com.aliyun.oss.OSS;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.utils.OssClientUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/file")
public class FileController {
    @PostMapping("/upload")
    public AjaxResult uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        OSS ossClient = OssClientUtil.getClient();
        try {
            ossClient.putObject("aszxc1", fileName, file.getInputStream());
        } finally {
            ossClient.shutdown();
        }

        // 返回文件访问地址
        String url = "https://" + "aszxc1" + ".oss-cn-beijing.aliyuncs.com/" + fileName;
        return AjaxResult.success("上传成功", url);
    }
}
