package com.nsy.springaistudy.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/31 14:03
 */
@Entity
@Table(name = "t_dict")
public class Dict implements Serializable {

    private static final long serialVersionUID = 1L;


    @Id
    private Long id;

    private String dictKey;

    private String dictValue;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDictKey() {
        return dictKey;
    }

    public void setDictKey(String dictKey) {
        this.dictKey = dictKey;
    }

    public String getDictValue() {
        return dictValue;
    }

    public void setDictValue(String dictValue) {
        this.dictValue = dictValue;
    }
}
