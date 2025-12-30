package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hdc.edu.cn.domain.entity.ItemTypes;
import hdc.edu.cn.mapper.ItemTypesMapper;
import hdc.edu.cn.service.ItemTypesService;
import org.springframework.stereotype.Service;

@Service
public class ItemTypesServiceImpl extends ServiceImpl<ItemTypesMapper, ItemTypes> implements ItemTypesService {

}
