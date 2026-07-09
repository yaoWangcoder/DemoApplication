package com.wanno.demoapplication;

import com.wanno.demoapplication.Jsoup.WordScraper;
import com.wanno.demoapplication.Utils.ExcelUtil;
import com.wanno.demoapplication.model.WordData;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.List;

@SpringBootTest
@Slf4j
class DemoApplicationTests {

    @Resource
    private WordScraper wordScraper;

    @Test
    public void write() {
        List<WordData> wordData = wordScraper.getWordList();
        log.info("!!!!!! {}",wordData.toString());
        ExcelUtil.write(wordData);
    }

}
