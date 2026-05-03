package com.dating.service;

import com.dating.dto.ProfileDto;
import com.dating.model.Profile;
import com.dating.model.User;
import com.dating.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;

    public Profile getByUser(User user) {
        return profileRepository.findByUser(user)
            .orElseThrow(() -> new RuntimeException("Профіль не знайдено"));
    }

    public Profile getByUserId(Long userId) {
        return profileRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Профіль не знайдено"));
    }

    public Profile getById(Long id) {
        return profileRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Профіль не знайдено"));
    }

    public List<Profile> getAllActiveExcept(User user) {
        return profileRepository.findAllActiveExcept(user.getId());
    }

    public List<Profile> searchByKeyword(String keyword, User currentUser) {
        return profileRepository.searchByKeyword(keyword, currentUser.getId());
    }

    @Transactional
    public Profile updateProfile(User user, ProfileDto dto) {
        Profile profile = getByUser(user);

        profile.setFirstName(dto.getFirstName());
        profile.setLastName(dto.getLastName());
        profile.setAge(dto.getAge());
        profile.setGender(dto.getGender());
        profile.setCity(dto.getCity());
        profile.setBio(dto.getBio());
        profile.setPhone(dto.getPhone());
        profile.setSocialMedia(dto.getSocialMedia());
        profile.setPrivateNotes(dto.getPrivateNotes());
        profile.setKeywords(dto.getKeywords());

        if (dto.getPhotoUrl() != null && !dto.getPhotoUrl().isBlank()) {
            profile.setPhotoUrl(dto.getPhotoUrl());
        }

        return profileRepository.save(profile);
    }

    public ProfileDto toDto(Profile profile) {
        ProfileDto dto = new ProfileDto();
        dto.setFirstName(profile.getFirstName());
        dto.setLastName(profile.getLastName());
        dto.setAge(profile.getAge());
        dto.setGender(profile.getGender());
        dto.setCity(profile.getCity());
        dto.setBio(profile.getBio());
        dto.setPhone(profile.getPhone());
        dto.setSocialMedia(profile.getSocialMedia());
        dto.setPrivateNotes(profile.getPrivateNotes());
        dto.setKeywords(profile.getKeywords());
        dto.setPhotoUrl(profile.getPhotoUrl());
        return dto;
    }
}
