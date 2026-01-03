package com.wanno.demoapplication.model.excel;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;


import java.util.Date;

@Data
@EqualsAndHashCode
@TableName("DemoData")
public class DemoData {
    private String string;
    private Date date;
    private Double doubleData;
}