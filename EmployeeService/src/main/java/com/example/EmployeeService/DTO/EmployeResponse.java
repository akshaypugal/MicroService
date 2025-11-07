package com.example.EmployeeService.DTO;

public class EmployeResponse {
    private Long eid ;
    private String ename ;
    private Long mid ;
    private String mname ;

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

    public EmployeResponse(Long eid, String ename, Long mid, String mname) {
        this.eid = eid;
        this.ename = ename;
        this.mid = mid;
        this.mname = mname;
    }

    public EmployeResponse() {
        super();
    }
}
