package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hdc.edu.cn.domain.entity.Record;
import hdc.edu.cn.mapper.RecordMapper;
import hdc.edu.cn.service.RecordService;
import org.springframework.stereotype.Service;

@Service
public class RecordServiceImpl extends ServiceImpl<RecordMapper, Record> implements RecordService {

}
