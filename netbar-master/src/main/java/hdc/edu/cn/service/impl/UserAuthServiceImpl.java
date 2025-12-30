package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hdc.edu.cn.domain.entity.StockIoRecords;
import hdc.edu.cn.domain.entity.UserAuth;
import hdc.edu.cn.mapper.StockIoRecordsMapper;
import hdc.edu.cn.mapper.UserAuthMapper;
import hdc.edu.cn.service.StockIoRecordsService;
import hdc.edu.cn.service.UserAuthService;
import org.springframework.stereotype.Service;

@Service
public class UserAuthServiceImpl extends ServiceImpl<UserAuthMapper, UserAuth> implements UserAuthService {

}

