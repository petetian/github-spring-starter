package com.example.copilot.config;

import com.microsoft.copilot.CopilotClient;
import com.microsoft.copilot.rpc.CopilotClientMode;
import com.microsoft.copilot.rpc.CopilotClientOptions;
import com.microsoft.copilot.rpc.RuntimeConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

@Configuration(proxyBeanMethods = false)
public class CopilotConfiguration {

	@Bean(destroyMethod = "close")
	CopilotClient copilotClient(CopilotProperties properties) {
		var options = new CopilotClientOptions()
				.setMode(CopilotClientMode.CODING_AGENT)
				.setRuntime(RuntimeConnection.forSpawnedStdio("copilot"));
		if (StringUtils.hasText(properties.getCliPath())) {
			options.setRuntime(RuntimeConnection.forSpawnedStdio(properties.getCliPath()));
		}
		return new CopilotClient(options);
	}

}