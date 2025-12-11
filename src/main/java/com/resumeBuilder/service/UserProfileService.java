package com.resumeBuilder.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.resumeBuilder.dto.ResumeDTO;
import com.resumeBuilder.entity.CustomSection;
import com.resumeBuilder.entity.UserProfile;
import com.resumeBuilder.repository.UserProfileRepository;

@Service
public class UserProfileService {

    private final UserProfileRepository repo;

    public UserProfileService(UserProfileRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public UserProfile saveFromDto(ResumeDTO dto) {
        UserProfile p = Optional.ofNullable(repo.findByEmail(dto.getEmail())).orElse(new UserProfile());
        p.setFullName(dto.getFullName());
        p.setEmail(dto.getEmail());
        p.setPhone(dto.getPhone());
        p.setSummary(dto.getSummary());
        p.setSkills(dto.getSkills());
        p.setExperience(dto.getExperience());

        // handle custom sections
        List<CustomSection> sections = Optional.ofNullable(dto.getCustomSections()).orElse(Collections.emptyList())
            .stream().map(sdto -> {
                CustomSection s = new CustomSection();
                s.setSectionName(sdto.getSectionName());
                s.setItems(sdto.getItems());
                s.setUserProfile(p);
                return s;
            }).collect(Collectors.toList());

        p.setCustomSections(sections);
        return repo.save(p);
    }

    public UserProfile getByEmail(String email) {
        return repo.findByEmail(email);
    }

    public List<UserProfile> getAll() {
        return repo.findAll();
    }
}
