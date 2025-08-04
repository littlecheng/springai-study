package com.nsy.springaistudy.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/31 14:28
 */
@Entity
@Table(name = "t_common_config")
public class CommonConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id")
    private Long id;

    private String comkey;

    private String comValue;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getComkey() {
        return comkey;
    }

    public void setComkey(String comkey) {
        this.comkey = comkey;
    }

    public String getComValue() {
        return comValue;
    }

    public void setComValue(String comValue) {
        this.comValue = comValue;
    }
}
