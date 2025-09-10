package com.example.Binding;

public class DashboardResponseDto {

    private int totalEnqCnt;
    private int openEnqCnt;
    private int enrolledEnqCnt;
    private int lostEnqCnt;

    public int getTotalEnqCnt() {
        return totalEnqCnt;
    }

    public void setTotalEnqCnt(int totalEnqCnt) {
        this.totalEnqCnt = totalEnqCnt;
    }

    public int getOpenEnqCnt() {
        return openEnqCnt;
    }

    public void setOpenEnqCnt(int openEnqCnt) {
        this.openEnqCnt = openEnqCnt;
    }

    public int getEnrolledEnqCnt() {
        return enrolledEnqCnt;
    }

    public void setEnrolledEnqCnt(int enrolledEnqCnt) {
        this.enrolledEnqCnt = enrolledEnqCnt;
    }

    public int getLostEnqCnt() {
        return lostEnqCnt;
    }

    public void setLostEnqCnt(int lostEnqCnt) {
        this.lostEnqCnt = lostEnqCnt;
    }
}
