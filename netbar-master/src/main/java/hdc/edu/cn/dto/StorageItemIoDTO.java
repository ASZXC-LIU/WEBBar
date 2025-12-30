package hdc.edu.cn.dto;

import hdc.edu.cn.domain.entity.StockIoRecords;
import lombok.Data;

@Data
public class StorageItemIoDTO extends StockIoRecords {
    private String storageName;
    private String itemName;
    private Integer totalQuantity;
}
