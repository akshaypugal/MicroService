package com.example.EmployeeService.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Value;

@Entity
public class employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eid ;
    private String ename ;
    private Long mid ;

    public Long getMid() {
        return mid;
    }

    public void setMid(Long mid) {
        this.mid = mid;
    }

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public employee(Long eid , String ename , Long mid) {
        this.eid = eid;
        this.ename= ename ;
        this.mid = mid ;
    }

    public employee() {
        super();
    }
}
