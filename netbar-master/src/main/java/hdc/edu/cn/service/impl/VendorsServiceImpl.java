package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hdc.edu.cn.domain.entity.Vendors;
import hdc.edu.cn.mapper.VendorsMapper;
import hdc.edu.cn.service.VendorsService;
import org.springframework.stereotype.Service;

@Service
public class VendorsServiceImpl extends ServiceImpl<VendorsMapper, Vendors> implements VendorsService {
}



