package hdc.edu.cn.controller;

import hdc.edu.cn.service.UserAuthService;
import hdc.edu.cn.service.StoragesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/userAuth")
public class UserAuthController {
    @Autowired
    private UserAuthService userAuthService;
}
