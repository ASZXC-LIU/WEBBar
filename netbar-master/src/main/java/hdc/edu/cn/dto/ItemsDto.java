package hdc.edu.cn.dto;

import hdc.edu.cn.domain.entity.Items;
import hdc.edu.cn.domain.entity.Storages;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ItemsDto extends Items {

    private List<Storages> storages = new ArrayList<>();
    private String typeName;
    private int total;
    private int page;
    private int pageSize;
}

