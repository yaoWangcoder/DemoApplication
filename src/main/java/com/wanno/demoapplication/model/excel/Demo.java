package com.wanno.demoapplication.model.excel;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@EqualsAndHashCode
public class Demo {
    private String string;
    private Date date;
    private Double doubleData;
}
