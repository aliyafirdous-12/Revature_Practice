package com.springboot_demo;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class SessionBean {

	private final String sessionId;
	
	public SessionBean() {
		this.sessionId = UUID.randomUUID().toString();
		System.out.println("SessionBean created " + sessionId);
	}
	
	public String getSessionId() {
		return sessionId;
	}
	
}