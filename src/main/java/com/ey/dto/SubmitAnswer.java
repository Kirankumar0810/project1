package com.ey.dto;

public class SubmitAnswer {

	private Long questionId;
	private int selectOptionIndex;
	public Long getQuestionId() {
		return questionId;
	}
	
	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}
	public void setSelectOptionIndex(Integer selectOptionIndex) {
		this.selectOptionIndex = selectOptionIndex;
	}
	public Object getSelectOptionIndex() {
		
		return selectOptionIndex;
	}
	
}
