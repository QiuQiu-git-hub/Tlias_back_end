package org.example.student_demo.pojo;

import java.util.List;

public class job_option {
    private List jobList;
    private List dataList;

    public job_option() {
    }

    public job_option(List jobList, List dataList) {
        this.jobList = jobList;
        this.dataList = dataList;
    }

    /**
     * 获取
     * @return jobList
     */
    public List getJobList() {
        return jobList;
    }

    /**
     * 设置
     * @param jobList
     */
    public void setJobList(List jobList) {
        this.jobList = jobList;
    }

    /**
     * 获取
     * @return dataList
     */
    public List getDataList() {
        return dataList;
    }

    /**
     * 设置
     * @param dataList
     */
    public void setDataList(List dataList) {
        this.dataList = dataList;
    }

    public String toString() {
        return "job_option{jobList = " + jobList + ", dataList = " + dataList + "}";
    }
}
