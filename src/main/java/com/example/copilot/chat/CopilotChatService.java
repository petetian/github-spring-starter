package com.example.copilot.chat;

import java.util.concurrent.CompletableFuture;

import com.example.copilot.config.CopilotProperties;
import com.microsoft.copilot.CopilotClient;
import com.microsoft.copilot.rpc.CreateSessionOptions;
import com.microsoft.copilot.rpc.MessageOptions;
import com.microsoft.copilot.rpc.PermissionRequestResult;
import com.microsoft.copilot.rpc.PermissionRequestResultKind;
import com.microsoft.copilot.rpc.SessionPermissionOptions;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class CopilotChatService {

	private final CopilotClient client;
	private final CopilotProperties properties;

	public CopilotChatService(CopilotClient client, CopilotProperties properties) {
		this.client = client;
		this.properties = properties;
	}

	public String chat(String prompt) throws Exception {
		client.start().get();

		var sessionConfig = new CreateSessionOptions().setPermissions(
				new SessionPermissionOptions().setOnRequest((request, invocation) ->
						CompletableFuture.completedFuture(new PermissionRequestResult()
								.setKind(PermissionRequestResultKind.REJECTED))));
		if (StringUtils.hasText(properties.getModel())) {
			sessionConfig.setModel(properties.getModel());
		}

		try (var session = client.createSession(sessionConfig).get()) {
			var event = session.sendAndWait(
					new MessageOptions().setPrompt(prompt), properties.getTimeout().toMillis()).get();
			if (event == null || event.getData() == null) {
				throw new IllegalStateException("Copilot completed without an assistant response");
			}
			return event.getData().content();
		}
	}

}