package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hdc.edu.cn.domain.entity.Computer;
import hdc.edu.cn.mapper.ComputerMapper;
import hdc.edu.cn.service.ComputerService;
import org.springframework.stereotype.Service;

@Service
public class ComputerServiceImpl extends ServiceImpl<ComputerMapper, Computer> implements ComputerService {

}
