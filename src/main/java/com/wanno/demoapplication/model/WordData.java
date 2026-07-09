package com.wanno.demoapplication.model;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode
public class WordData {

    @ExcelProperty("SN")
    private  Integer SN ;
    @ExcelProperty("单词")
    private  String word;
}
