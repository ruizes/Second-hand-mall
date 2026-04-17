package com.xianyu.common;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class ResultPage<T> implements Serializable {

    private List<T> records;
    private Long total;
    private Long size;
    private Long current;
    private Long pages;

    public ResultPage() {
    }

    public ResultPage(List<T> records, Long total, Long size, Long current, Long pages) {
        this.records = records;
        this.total = total;
        this.size = size;
        this.current = current;
        this.pages = pages;
    }
}
