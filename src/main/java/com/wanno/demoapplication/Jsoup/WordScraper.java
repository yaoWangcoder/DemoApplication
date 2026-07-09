package com.wanno.demoapplication.Jsoup;

import com.wanno.demoapplication.model.WordData;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Component
public class WordScraper {

    public List<WordData> getWordList() {
      List<WordData> wordDataList= new ArrayList<>();
      AtomicInteger counter = new AtomicInteger();
      for (int next_index = 0; next_index < 8; next_index++){
          String url = "https://www.koolearn.com/dict/tag_1233_" + next_index + ".html";
          try {
              String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
              Document document = Jsoup.connect(url)
                      .userAgent(userAgent)
                      .timeout(5000)
                      .get();
              // 抓取单词
              Elements extract_WordList = document.select(".left-content .word-box .word");
              extract_WordList.stream().map(word -> word.text().trim()) // Object 转成 String
                      .filter(word -> word.matches("^[a-zA-Z\\s\\-]+$")) // 保留纯英文
                      .forEach(word -> {
                          WordData wordData = new WordData();
                          wordData.setSN(counter.incrementAndGet());
                          wordData.setWord(word);
                          wordDataList.add(wordData);
                      });
              if (wordDataList.isEmpty()) {
                  log.info("未能解析出单词，请检查网页 CSS 选择器是否需要更新。");
              }
          } catch (Exception e) {
              log.error("网页抓取失败，报错info：{}",e.getMessage());
          }
      }
      return wordDataList;
    }




}