package com.example.ManagerService.ManagerDTO;

public class ManagerDTO {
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

    public ManagerDTO(Long mid, String mname) {
        this.mid = mid;
        this.mname = mname;
    }

    public ManagerDTO() {
        super();
    }
}
