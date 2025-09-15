package com.ey.dto;
 
import java.util.List;
 
public class QuestionRequest {
    private String text;
    private List<OptionRequest> options;
    private Integer correctOption;
   
    private String tags;
 
   
    public String getText() {
    	return text; 
    	}
    public void setText(String text) {
    	this.text = text;
    	}
 
    public List<OptionRequest> getOptions() {
    	return options;
    	}
    public void setOptions(List<OptionRequest> options) { 
    	this.options = options; 
    	}
 
    public Integer getCorrectOption() {
    	return correctOption;
    	}
    public void setCorrectOption(Integer correctOption) { 
    	this.correctOption = correctOption; 
    	}
 
  
 
    public String getTags() {
    	return tags;
    	}
    public void setTags(String tags) {
    	this.tags = tags; 
    	}
}
 