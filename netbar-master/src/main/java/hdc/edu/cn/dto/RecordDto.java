package hdc.edu.cn.dto;

import hdc.edu.cn.domain.entity.Record;
import lombok.Data;

@Data
public class RecordDto extends Record {

    private int total;
    private int page;
    private int pageSize;

}

