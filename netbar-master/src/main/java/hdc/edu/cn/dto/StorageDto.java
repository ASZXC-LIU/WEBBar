package hdc.edu.cn.dto;
import hdc.edu.cn.domain.entity.Storages;
import lombok.Data;


@Data
public class StorageDto extends Storages {

    private int total;
    private int page;
    private int pageSize;
}
