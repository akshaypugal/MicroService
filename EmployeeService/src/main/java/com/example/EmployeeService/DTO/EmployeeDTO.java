package com.example.EmployeeService.DTO;

public class EmployeeDTO {
    private Long eid ;
    private String ename ;
    private Long mid ;

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }

    public String getEname() {
        return ename;
    }

    public EmployeeDTO(Long eid, String ename, Long mid) {
        this.eid = eid;
        this.ename = ename;
        this.mid = mid;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public Long getMid() {
        return mid;
    }

    public void setMid(Long mid) {
        this.mid = mid;
    }

    public EmployeeDTO() {
        super();
    }
}
