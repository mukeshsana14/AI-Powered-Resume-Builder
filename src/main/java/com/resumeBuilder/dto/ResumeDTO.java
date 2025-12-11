package com.resumeBuilder.dto;

import lombok.*;
import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor
public class ResumeDTO {
    private String fullName;
    private String email;
    private String phone;
    private String summary;
    private List<String> skills;
    private List<String> experience;
    private List<CustomSectionDTO> customSections;
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public List<String> getSkills() {
		return skills;
	}
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	public List<String> getExperience() {
		return experience;
	}
	public void setExperience(List<String> experience) {
		this.experience = experience;
	}
	public List<CustomSectionDTO> getCustomSections() {
		return customSections;
	}
	public void setCustomSections(List<CustomSectionDTO> customSections) {
		this.customSections = customSections;
	}
    
    
}
