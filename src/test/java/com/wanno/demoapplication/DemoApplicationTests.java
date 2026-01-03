package com.wanno.demoapplication;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.read.listener.PageReadListener;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.util.ListUtils;
import com.alibaba.fastjson2.JSON;
import com.wanno.demoapplication.Utils.TestFileUtil;
import com.wanno.demoapplication.excel.ExcelManager;
import com.wanno.demoapplication.excel.read.ConverterDataListener;
import com.wanno.demoapplication.excel.read.DemoDataListener;
import com.wanno.demoapplication.excel.read.DemoHeadDataListener;
import com.wanno.demoapplication.excel.read.IndexOrNameDataListener;
import com.wanno.demoapplication.model.excel.ConverterData;
import com.wanno.demoapplication.model.excel.Demo;
import com.wanno.demoapplication.model.excel.DemoData;
import com.wanno.demoapplication.model.excel.IndexOrNameData;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.ResourceUtils;

import javax.annotation.Resource;
import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.List;

@SpringBootTest
@Slf4j
class DemoApplicationTests {

    @Resource
    private ExcelManager excelManager;

    /**
     * 每隔5条存储数据库，实际使用中可以100条，然后清理list ，方便内存回收
     */
    private static final int BATCH_COUNT = 100;
    /**
     * 缓存的数据
     */
    private final List<Demo> cachedDataList = ListUtils.newArrayListWithExpectedSize(BATCH_COUNT);
    /**
     * 假设这个是一个DAO，当然有业务逻辑这个也可以是一个service。当然如果不用存储这个对象没用。
     * private DemoDAO demoDAO;
     */

    File file = ResourceUtils.getFile("classpath:demo/DemoData.xlsx");
//    private final String fileName = file.getAbsolutePath();
    private final String fileName = "C:\\Users\\huawei\\Desktop\\DemoData.xlsx";

    DemoApplicationTests() throws FileNotFoundException {
    }

    @Test
    void contextLoads() throws FileNotFoundException {
        // 写法1：JDK8+ ,不用额外写一个DemoDataListener
        // since: 3.0.0-beta1
        String fileName = TestFileUtil.getPath() + "demo" + "/" + "DemoData.xlsx";
       // fileName = "D:/_CODE/Java/DemoApplication/src/main/resources/demo/DemoData.xlsx";
        log.info("fileName: "+fileName);
        log.info(" TestFileUtil.getPath(): "+TestFileUtil.getPath());
        // 这样会自动处理 file: 前缀和路径转义

        // 这里默认每次会读取100条数据 然后返回过来 直接调用使用数据就行
        // 具体需要返回多少行可以在`PageReadListener`的构造函数设置
        EasyExcel.read(fileName, Demo.class, new PageReadListener<Demo>(dataList -> {
            for (Demo demoData : dataList) {
                log.info("读取到一条数据{}", JSON.toJSONString(demoData));
            }
        })).excelType(ExcelTypeEnum.XLSX).sheet().doRead();
    }

    @Test
    void getPath() {
        URL resource = TestFileUtil.class.getResource("/");
        log.info("resource: "+resource);
    }

    @Test
    void byListener() {
        // 有个很重要的点 DemoDataListener 不能被spring管理，要每次读取excel都要new,然后里面用到spring可以构造方法传进去
        // 写法3：

//        fileName = TestFileUtil.getPath() + "demo" + File.separator + "demo.xlsx";
        // 这里 需要指定读用哪个class去读，然后读取第一个sheet 文件流会自动关闭
        EasyExcel.read(fileName, Demo.class, new DemoDataListener(excelManager)).sheet().doRead();
    }

    /**
     * 指定下标或列名
     */
    @Test
    void IndexOrNameRead() {
        //String fileName = TestFileUtil.getPath() + "demo" + File.separator + "demo.xlsx";
        // 这里默认读取第一个sheet
        EasyExcel.read(fileName, IndexOrNameData.class, new IndexOrNameDataListener(excelManager)).sheet().doRead();
    }

    /**
     * 日期、数字或者自定义格式转换
     * <p>
     * 默认读的转换器{@link DefaultConverterLoader#loadDefaultReadConverter()}
     * <p>1. 创建excel对应的实体对象 参照{@link ConverterData}.里面可以使用注解{@link DateTimeFormat}、{@link NumberFormat}或者自定义注解
     * <p>2. 由于默认一行行的读取excel，所以需要创建excel一行一行的回调监听器，参照{@link ConverterDataListener}
     * <p>3. 直接读即可
     */
    @Test
    public void converterRead() {
        // String fileName = TestFileUtil.getPath() + "demo" + File.separator + "demo.xlsx";
        // 这里 需要指定读用哪个class去读，然后读取第一个sheet
        EasyExcel.read(fileName, ConverterData.class, new ConverterDataListener())
                // 这里注意 我们也可以registerConverter来指定自定义转换器， 但是这个转换变成全局了， 所有java为string,excel为string的都会用这个转换器。
                // 如果就想单个字段使用请使用@ExcelProperty 指定converter
//                 .registerConverter(new CustomStringStringConverter())
                // 读取sheet
                .sheet().doRead();
    }

    /**
     * 多行头
     *
     * <p>1. 创建excel对应的实体对象 参照{@link DemoData}
     * <p>2. 由于默认一行行的读取excel，所以需要创建excel一行一行的回调监听器，参照{@link DemoDataListener}
     * <p>3. 设置headRowNumber参数，然后读。 这里要注意headRowNumber如果不指定， 会根据你传入的class的{@link ExcelProperty#value()}里面的表头的数量来决定行数，
     * 如果不传入class则默认为1.当然你指定了headRowNumber不管是否传入class都是以你传入的为准。
     */
    @Test
    public void complexHeaderRead() {
//        String fileName = TestFileUtil.getPath() + "demo" + File.separator + "demo.xlsx";
        // 这里 需要指定读用哪个class去读，然后读取第一个sheet
        EasyExcel.read(fileName, Demo.class, new DemoDataListener(excelManager)).sheet()
                // 这里可以设置1，因为头就是一行。如果多行头，可以设置其他值。不传入也可以，因为默认会根据DemoData 来解析，他没有指定头，也就是默认1行
                .headRowNumber(2).doRead();
    }

    /**
     * 读取表头数据
     *
     * <p>
     * 1. 创建excel对应的实体对象 参照{@link DemoData}
     * <p>
     * 2. 由于默认一行行的读取excel，所以需要创建excel一行一行的回调监听器，参照{@link DemoHeadDataListener}
     * <p>
     * 3. 直接读即可
     */
    @Test
    public void headerRead() {
        //String fileName = TestFileUtil.getPath() + "demo" + File.separator + "demo.xlsx";
        // 这里 需要指定读用哪个class去读，然后读取第一个sheet
        EasyExcel.read(fileName, Demo.class, new DemoHeadDataListener()).sheet().doRead();
    }



}
