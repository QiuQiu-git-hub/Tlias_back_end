package org.example.student_demo.pojo;

import java.util.List;

public class page_result {
    private long total;
    private List rows;


    public page_result() {
    }

    public page_result(long total, List rows) {
        this.total = total;
        this.rows = rows;
    }

    /**
     * 获取
     * @return total
     */
    public long getTotal() {
        return total;
    }

    /**
     * 设置
     * @param total
     */
    public void setTotal(long total) {
        this.total = total;
    }

    /**
     * 获取
     * @return rows
     */
    public List getRows() {
        return rows;
    }

    /**
     * 设置
     * @param rows
     */
    public void setRows(List rows) {
        this.rows = rows;
    }

    public String toString() {
        return "page_result{total = " + total + ", rows = " + rows + "}";
    }
}
