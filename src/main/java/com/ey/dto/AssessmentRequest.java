package com.ey.dto;
 
import java.util.List;
 
public class AssessmentRequest {
    private String title;
    private String description;
    private String category;
    private Integer durationMinutes;
    private List<Long> questionIds;       
    private List<Long> assignedUserIds;
	public String getTitle() {
		return title;
	}
	public String getDescription() {
		return description;
	}
	public String getCategory() {
		return category;
	}
	public Integer getDurationMinutes() {
		return durationMinutes;
	}
	public List<Long> getQuestionIds() {
		return questionIds;
	}
	public List<Long> getAssignedUserIds() {
		return assignedUserIds;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public void setDurationMinutes(Integer durationMinutes) {
		this.durationMinutes = durationMinutes;
	}
	public void setQuestionIds(List<Long> questionIds) {
		this.questionIds = questionIds;
	}
	public void setAssignedUserIds(List<Long> assignedUserIds) {
		this.assignedUserIds = assignedUserIds;
	}   
 
   
    
}
 