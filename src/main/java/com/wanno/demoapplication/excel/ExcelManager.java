package com.wanno.demoapplication.excel;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wanno.demoapplication.mapper.DemoExcelMapper;
import com.wanno.demoapplication.model.excel.DemoData;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;


/**
 *  excel 功能实现
 */
@Service
public class ExcelManager extends ServiceImpl<DemoExcelMapper, DemoData> implements IService<DemoData> {


    @Transactional
    public boolean saveData(List<DemoData> dataList){
       return  this.saveBatch(dataList);
    }
}
