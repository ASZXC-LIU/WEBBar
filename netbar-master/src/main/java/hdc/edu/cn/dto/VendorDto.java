package hdc.edu.cn.dto;

import hdc.edu.cn.domain.entity.Vendors;
import lombok.Data;

@Data
public class VendorDto extends Vendors {

    private int total;
    private int page;
    private int pageSize;
}
