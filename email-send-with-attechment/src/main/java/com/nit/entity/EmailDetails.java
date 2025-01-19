package com.nit.entity;

public class EmailDetails {
	
	private String recipient;
	private String messagaeBody;
	private String subject;
	private String attachement;
	
	public EmailDetails() {
		super();
	}

	public String getRecipient() {
		return recipient;
	}

	public void setRecipient(String recipient) {
		this.recipient = recipient;
	}

	public String getMessagaeBody() {
		return messagaeBody;
	}

	public void setMessagaeBody(String messagaeBody) {
		this.messagaeBody = messagaeBody;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getAttachement() {
		return attachement;
	}

	public void setAttachement(String attachement) {
		this.attachement = attachement;
	}

	@Override
	public String toString() {
		return "EmailDetails [recipient=" + recipient + ", messagaeBody=" + messagaeBody + ", subject=" + subject
				+ ", attachement=" + attachement + "]";
	}
	
	

}
