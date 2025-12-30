package hdc.edu.cn.domain.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class Vendors implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String name;
    private String phone;
    private String address;
    private String notes;
}
