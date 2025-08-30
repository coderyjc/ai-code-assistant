package io.github.coderyjc.aicodeassistant.ai.mcp;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.http.HttpMcpTransport;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * ClassName: MCPConfig
 * Package: io.github.coderyjc.aicodeassistant.ai.mcp
 * Description:
 *
 * @Author Jingcun Yan
 * @Create 2025/8/29 21:04
 * @Version 1.0
 */
@Configuration
public class MCPConfig {

    @Value("${bigmodel.api-key}")
    private String apiKey;

    @Bean
    public McpToolProvider mcpToolProvider() {
//        和MCP服务器通讯
        McpTransport transport = new HttpMcpTransport.Builder()
                .sseUrl("https://open.bigmodel.cn/api/mcp/web_search/sse?Authorization=" + apiKey)
                .logRequests(true)
                .logResponses(true)
                .timeout(Duration.ofSeconds(500))
                .build();
//        创建MCP客户端
        McpClient mcpClient = new DefaultMcpClient.Builder()
                .key("coderyjcMCPClient")
                .transport(transport)
                .build();
//        从MCP客户端获取工具
        McpToolProvider toolProvider = McpToolProvider.builder()
                .mcpClients(mcpClient)
                .build();
        return toolProvider;
    }

}
