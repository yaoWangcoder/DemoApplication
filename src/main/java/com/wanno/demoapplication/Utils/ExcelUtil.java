package com.wanno.demoapplication.Utils;

import com.alibaba.excel.EasyExcel;
import com.wanno.demoapplication.model.WordData;

import java.util.List;

public  class  ExcelUtil {



    public static void write(List<WordData> wordData) {
        String filePath = "C:/Users/huawei/Desktop/wrodData.xlsx";
        EasyExcel.write(filePath, WordData.class)
                .sheet("单词")
                .doWrite(() -> wordData);
    }
}
