package com.ey.entity;
 
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
 
@Entity


public class Questions {

	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

    @NotBlank(message = "Question text is required")
    @Column(columnDefinition = "TEXT")
    private String text;

    @NotEmpty(message = "Options list cannot be empty")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Options> options;

    @NotNull(message = "Correct option index is required")
    @Column(name="correct_option_index",nullable=false)
    private Integer correctOption;

    @Size(max = 100, message = "Tags must be less than 100 characters")
    private String tags;
    public Questions()
    {
    	
    }

    public Questions(Long id, String text, List<Options> options, Integer correctOption, String tags) {
		super();
		this.id = id;
		this.text = text;
		this.options = options;
		this.correctOption = correctOption;
		this.tags = tags;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public List<Options> getOptions() {
		return options;
	}
	public void setOptions(List<Options> options) {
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
 