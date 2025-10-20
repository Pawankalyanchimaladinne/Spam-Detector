package com.spamdetector.model;

public class Email {
	private String sender;
	private String subject;
	private String content;
	public Email(String sender,String subject,String content) {
		this.sender=sender;
		this.subject=subject;
		this.content=content;
	}
	public String getsender() {
		return sender;
	}
//	public void setsender(String sender) {
//		this.sender=sender;
//	}
	public String getsubject() {
		return subject;
	}
//	public void setsubject(String subject) {
//		this.subject=subject;
//	}
	public String getcontent() {
		return content;
	}
//	public void setcontent(String content) {
//		this.content=content;
//	}

}
