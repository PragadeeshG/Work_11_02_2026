package com.test1;

public class DigitalDocumentAccessAudit {
	private long auditId;
	private String documentId;
	private String accessedByUserId;
	private String accessType;
	private String accessChannel;
	private String clientIp;
	private String deviceInfo;
	private String accessResult;
	private String failureReason;
	private String accessedTimestamp;
	private String accessCode;
	private String auditCode;
	private String teamEmail;

	public DigitalDocumentAccessAudit() {

	}

	public DigitalDocumentAccessAudit(long auditId, String documentId, String accessedByUserId, String accessType,
			String accessChannel, String clientIp, String deviceInfo, String accessResult, String failureReason,
			String accessedTimestamp, String accessCode, String auditCode, String teamEmail) {
		super();
		this.auditId = auditId;
		this.documentId = documentId;
		this.accessedByUserId = accessedByUserId;
		this.accessType = accessType;
		this.accessChannel = accessChannel;
		this.clientIp = clientIp;
		this.deviceInfo = deviceInfo;
		this.accessResult = accessResult;
		this.failureReason = failureReason;
		this.accessedTimestamp = accessedTimestamp;
		this.accessCode = accessCode;
		this.auditCode = auditCode;
		this.teamEmail = teamEmail;
	}

	public long getAuditId() {
		return auditId;
	}

	public void setAuditId(long auditId) {
		this.auditId = auditId;
	}

	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getAccessedByUserId() {
		return accessedByUserId;
	}

	public void setAccessedByUserId(String accessedByUserId) {
		this.accessedByUserId = accessedByUserId;
	}

	public String getAccessType() {
		return accessType;
	}

	public void setAccessType(String accessType) {
		this.accessType = accessType;
	}

	public String getAccessChannel() {
		return accessChannel;
	}

	public void setAccessChannel(String accessChannel) {
		this.accessChannel = accessChannel;
	}

	public String getClientIp() {
		return clientIp;
	}

	public void setClientIp(String clientIp) {
		this.clientIp = clientIp;
	}

	public String getDeviceInfo() {
		return deviceInfo;
	}

	public void setDeviceInfo(String deviceInfo) {
		this.deviceInfo = deviceInfo;
	}

	public String getAccessResult() {
		return accessResult;
	}

	public void setAccessResult(String accessResult) {
		this.accessResult = accessResult;
	}

	public String getFailureReason() {
		return failureReason;
	}

	public void setFailureReason(String failureReason) {
		this.failureReason = failureReason;
	}

	public String getAccessedTimestamp() {
		return accessedTimestamp;
	}

	public void setAccessedTimestamp(String accessedTimestamp) {
		this.accessedTimestamp = accessedTimestamp;
	}

	public String getAccessCode() {
		return accessCode;
	}

	public void setAccessCode(String accessCode) {
		this.accessCode = accessCode;
	}

	public String getAuditCode() {
		return auditCode;
	}

	public void setAuditCode(String auditCode) {
		this.auditCode = auditCode;
	}

	public String getTeamEmail() {
		return teamEmail;
	}

	public void setTeamEmail(String teamEmail) {
		this.teamEmail = teamEmail;
	}

}
