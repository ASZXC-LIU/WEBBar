package hdc.edu.cn.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import hdc.edu.cn.domain.entity.Items;
import hdc.edu.cn.dto.ItemsDto;

import java.util.List;

public interface ItemsService  extends IService<Items> {
    public Page<ItemsDto> pageItemsAndItemsDetail(ItemsDto items);
    public ItemsDto getItemDetailById(Long id);
    public List<ItemsDto> getItemByName(String name);

}
