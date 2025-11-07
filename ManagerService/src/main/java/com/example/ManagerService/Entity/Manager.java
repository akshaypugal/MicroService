package com.example.ManagerService.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Manager {
      @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long mid ;
      private String mname ;

    public Long getMid() {
        return mid;
    }

    public void setMid(Long mid) {
        this.mid = mid;
    }

    public String getMname() {

        return mname;
    }

    public void setMname(String mname) {
        this.mname = mname;
    }

    public Manager() {
        super();
    }

    public Manager(Long mid, String mname) {
        this.mid = mid;
        this.mname = mname;
    }
}
