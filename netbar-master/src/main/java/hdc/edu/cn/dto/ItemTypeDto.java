package hdc.edu.cn.dto;

import hdc.edu.cn.domain.entity.ItemTypes;
import lombok.Data;

@Data
public class ItemTypeDto extends ItemTypes {

    private int total;
    private int page;
    private int pageSize;
}

