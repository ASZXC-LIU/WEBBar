package hdc.edu.cn.dto;

import hdc.edu.cn.domain.entity.Computer;
import lombok.Data;

@Data
public class ComputerDto extends Computer {

    private int total;
    private int page;
    private int pageSize;

}
