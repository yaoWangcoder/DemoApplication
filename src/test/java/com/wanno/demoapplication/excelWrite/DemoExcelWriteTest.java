package com.wanno.demoapplication.excelWrite;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.util.ListUtils;
import com.wanno.demoapplication.model.excel.DemoDataWrite;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.FileNotFoundException;
import java.util.Date;
import java.util.List;

@SpringBootTest
public class DemoExcelWriteTest {

    /**
     * 最简单的写
     * <p>
     * 1. 创建excel对应的实体对象 参照{@link DemoData}
     * <p>
     * 2. 直接写即可
     */
    private final String fileName = "C:\\Users\\huawei\\Desktop\\DemoWrite.xlsx";

    public DemoExcelWriteTest() throws FileNotFoundException {
    }

    private List<DemoDataWrite> data() {
        List<DemoDataWrite> list = ListUtils.newArrayList();
        for (int i = 0; i < 10; i++) {
            DemoDataWrite data = new DemoDataWrite();
            data.setString("字符串" + i);
            data.setDate(new Date());
            data.setDoubleData(0.56);
            list.add(data);
        }
        return list;
    }

    @Test
    public void simpleWrite() {
        // 注意 simpleWrite在数据量不大的情况下可以使用（5000以内，具体也要看实际情况），数据量大参照 重复多次写入

        // 写法1 JDK8+
        // since: 3.0.0-beta1
//        String fileName = TestFileUtil.getPath() + "simpleWrite" + System.currentTimeMillis() + ".xlsx";
        // 这里 需要指定写用哪个class去写，然后写到第一个sheet，名字为模板 然后文件流会自动关闭
        // 如果这里想使用03 则 传入excelType参数即可
        // 分页查询数据
        EasyExcel.write(fileName, DemoDataWrite.class)
                .sheet("模板")
                .doWrite(this::data);
    }
}
