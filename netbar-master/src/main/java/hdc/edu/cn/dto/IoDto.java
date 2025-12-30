package hdc.edu.cn.dto;
import hdc.edu.cn.domain.entity.StockIoRecords;
import lombok.Data;

@Data
public class IoDto extends StockIoRecords {

    private int total;
    private int page;
    private int pageSize;
}

