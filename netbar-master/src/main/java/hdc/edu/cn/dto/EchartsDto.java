package hdc.edu.cn.dto;

import lombok.Data;

@Data
public class EchartsDto {
    private Long id;
    private String name;
    private String category;
    private Integer stock;
    private Integer year;
    private Integer month;  // 1 ~ 12
    private Integer in;  // 对应月的数量（可能为 0）
    private Integer out;  // 对应月的数量（可能为 0）
}
