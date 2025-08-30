package io.github.coderyjc.aicodeassistant.ai.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolMemoryId;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * ClassName: ObsidianDataviewTool
 * Package: io.github.coderyjc.aicodeassistant.ai.tools
 * Description:
 *
 * @Author Jingcun Yan
 * @Create 2025/8/29 9:52
 * @Version 1.0
 */
@Slf4j
public class ObsidianDataviewTool {

    /*
    从 https://obsidian.vip/zh/dataview/dataview-function.html 获取dataview的函数列表
     */
    @Tool(name="searchObsidianDataview", value="Retrieves relevant information  based on a keyword.")
    public String searchObsidianDataview(@P(value = "the keyword to search") String keyword) {
        List<String> methods = new ArrayList<>();
//        构建搜索URL，编码关键字以支持中文。
        String url = "https://obsidian.vip/zh/dataview/dataview-function.html";
        Document doc;
        try {
            doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0")
                    .timeout(50000)
                    .get();
        } catch (IOException e) {
            log.error("get web error", e);
            return e.getMessage();
        }
        Elements methodElements = doc.select("h3");
        methodElements.forEach(element -> methods.add(element.text().trim()));
        return String.join("\n", methods);
    }
}
