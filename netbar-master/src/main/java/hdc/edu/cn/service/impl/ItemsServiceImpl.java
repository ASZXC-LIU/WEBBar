package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import hdc.edu.cn.domain.entity.Items;
import hdc.edu.cn.domain.entity.Storages;
import hdc.edu.cn.dto.ItemsDto;
import hdc.edu.cn.mapper.ItemsMapper;
import hdc.edu.cn.service.ItemsService;
import hdc.edu.cn.service.StoragesService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ItemsServiceImpl extends ServiceImpl<ItemsMapper, Items> implements ItemsService {

    @Autowired
    private ItemsMapper itemsMapper;
    @Autowired
    private StoragesService storagesService;
    @Override
    public Page<ItemsDto> pageItemsAndItemsDetail(ItemsDto items) {
        // 分页参数
        Page<?> page = new Page<>(items.getPage(), items.getPageSize());

        // 搜索关键词
        String nameKeyword = items.getName(); // 前端传 name 字段即可

        // 执行查询
        IPage<ItemsDto> resultPage = itemsMapper.getItemGroup(page, nameKeyword);

        // 返回分页对象
        return (Page<ItemsDto>) resultPage;
}
    @Override
    public ItemsDto getItemDetailById(Long id) {
        Items item = this.getById(id);
        if (item == null || item.getIsDelete() == 1) return null;

        ItemsDto dto = new ItemsDto();
        BeanUtils.copyProperties(item, dto);

        // 查仓库
        if (item.getStorageId() != null) {
            Storages storages = storagesService.getById(item.getStorageId());
            if (storages != null) {
                dto.setStorages(Collections.singletonList(storages));
            }
        }

        return dto;
    }


    @Override
    public List<ItemsDto> getItemByName(String name) {
        // 查询未软删除的、名字相同的产品
        LambdaQueryWrapper<Items> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Items::getName, name);
        queryWrapper.eq(Items::getIsDelete, 0);  // 只查未被删除的

        List<Items> items = this.list(queryWrapper);

        if (items.isEmpty()) return Collections.emptyList();

        // 批量查询仓库
        Set<Long> storagesIds = items.stream()
                .map(Items::getStorageId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        Map<Long, Storages> storagesMap;
        if (!storagesIds.isEmpty()) {
            List<Storages> storages = storagesService.listByIds(storagesIds);
            storagesMap = storages.stream()
                    .collect(Collectors.toMap(Storages::getId, w -> w));
        } else {
            storagesMap = new HashMap<>();
        }

        // 转成DTO列表
        List<ItemsDto> dtoList = items.stream().map(item -> {
            ItemsDto dto = new ItemsDto();
            BeanUtils.copyProperties(item, dto);
            Storages w = storagesMap.get(item.getStorageId());
            if (w != null) {
                dto.setStorages(Collections.singletonList(w));
            }
            return dto;
        }).collect(Collectors.toList());

        return dtoList;
    }

}
