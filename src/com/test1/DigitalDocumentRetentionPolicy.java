package com.test1;

public class DigitalDocumentRetentionPolicy {
	private long policyId;
	private String policyName;
	private String businessDomain;
	private String documentCategory;
	private long retentionPeriodMonths;
	private String retentionStartEvent;
	private String legalHoldApplicable;
	private String disposalAction;
	private String approvalAuthority;
	private String policyVersion;
	private String effectiveFromDate;
	private String effectiveToDate;
	private String planStructure;
	private String status;

	public DigitalDocumentRetentionPolicy() {

	}

	public DigitalDocumentRetentionPolicy(long policyId, String policyName, String businessDomain,
			String documentCategory, long retentionPeriodMonths, String retentionStartEvent, String legalHoldApplicable,
			String disposalAction, String approvalAuthority, String policyVersion, String effectiveFromDate,
			String effectiveToDate, String planStructure, String status) {
		super();
		this.policyId = policyId;
		this.policyName = policyName;
		this.businessDomain = businessDomain;
		this.documentCategory = documentCategory;
		this.retentionPeriodMonths = retentionPeriodMonths;
		this.retentionStartEvent = retentionStartEvent;
		this.legalHoldApplicable = legalHoldApplicable;
		this.disposalAction = disposalAction;
		this.approvalAuthority = approvalAuthority;
		this.policyVersion = policyVersion;
		this.effectiveFromDate = effectiveFromDate;
		this.effectiveToDate = effectiveToDate;
		this.planStructure = planStructure;
		this.status = status;
	}

	public long getPolicyId() {
		return policyId;
	}

	public void setPolicyId(long policyId) {
		this.policyId = policyId;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public String getBusinessDomain() {
		return businessDomain;
	}

	public void setBusinessDomain(String businessDomain) {
		this.businessDomain = businessDomain;
	}

	public String getDocumentCategory() {
		return documentCategory;
	}

	public void setDocumentCategory(String documentCategory) {
		this.documentCategory = documentCategory;
	}

	public long getRetentionPeriodMonths() {
		return retentionPeriodMonths;
	}

	public void setRetentionPeriodMonths(long retentionPeriodMonths) {
		this.retentionPeriodMonths = retentionPeriodMonths;
	}

	public String getRetentionStartEvent() {
		return retentionStartEvent;
	}

	public void setRetentionStartEvent(String retentionStartEvent) {
		this.retentionStartEvent = retentionStartEvent;
	}

	public String getLegalHoldApplicable() {
		return legalHoldApplicable;
	}

	public void setLegalHoldApplicable(String legalHoldApplicable) {
		this.legalHoldApplicable = legalHoldApplicable;
	}

	public String getDisposalAction() {
		return disposalAction;
	}

	public void setDisposalAction(String disposalAction) {
		this.disposalAction = disposalAction;
	}

	public String getApprovalAuthority() {
		return approvalAuthority;
	}

	public void setApprovalAuthority(String approvalAuthority) {
		this.approvalAuthority = approvalAuthority;
	}

	public String getPolicyVersion() {
		return policyVersion;
	}

	public void setPolicyVersion(String policyVersion) {
		this.policyVersion = policyVersion;
	}

	public String getEffectiveFromDate() {
		return effectiveFromDate;
	}

	public void setEffectiveFromDate(String effectiveFromDate) {
		this.effectiveFromDate = effectiveFromDate;
	}

	public String getEffectiveToDate() {
		return effectiveToDate;
	}

	public void setEffectiveToDate(String effectiveToDate) {
		this.effectiveToDate = effectiveToDate;
	}

	public String getPlanStructure() {
		return planStructure;
	}

	public void setPlanStructure(String planStructure) {
		this.planStructure = planStructure;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
