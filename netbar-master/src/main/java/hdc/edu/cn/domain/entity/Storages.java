package hdc.edu.cn.domain.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class Storages implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String name;
    private String address;
    private Long managerId;
}
