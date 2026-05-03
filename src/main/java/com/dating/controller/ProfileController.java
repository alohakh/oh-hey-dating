package com.dating.controller;

import com.dating.dto.ProfileDto;
import com.dating.model.Profile;
import com.dating.model.User;
import com.dating.service.InvitationService;
import com.dating.service.ProfileService;
import com.dating.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/profiles")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;
    private final UserService userService;
    private final InvitationService invitationService;

    // ========== Перегляд усіх анкет ==========
    @GetMapping
    public String listProfiles(@AuthenticationPrincipal UserDetails userDetails,
                               @RequestParam(required = false) String search,
                               Model model) {
        User currentUser = userService.findByUsername(userDetails.getUsername());
        List<Profile> profiles;

        if (search != null && !search.isBlank()) {
            profiles = profileService.searchByKeyword(search.trim(), currentUser);
            model.addAttribute("search", search);
        } else {
            profiles = profileService.getAllActiveExcept(currentUser);
        }

        model.addAttribute("profiles", profiles);
        model.addAttribute("pendingCount", invitationService.countPendingInvitations(currentUser));
        return "profile/list";
    }

    // ========== Перегляд конкретної анкети ==========
    @GetMapping("/{userId}")
    public String viewProfile(@PathVariable Long userId,
                              @AuthenticationPrincipal UserDetails userDetails,
                              Model model) {
        User currentUser = userService.findByUsername(userDetails.getUsername());
        User targetUser = userService.findById(userId);
        Profile profile = profileService.getByUser(targetUser);

        boolean canViewPrivate = invitationService.canViewPrivateInfo(currentUser, targetUser);
        boolean hasSentInvitation = invitationService.hasSentInvitation(currentUser, targetUser);
        var invStatus = invitationService.getInvitationStatus(currentUser, targetUser);

        model.addAttribute("profile", profile);
        model.addAttribute("targetUser", targetUser);
        model.addAttribute("canViewPrivate", canViewPrivate);
        model.addAttribute("hasSentInvitation", hasSentInvitation);
        model.addAttribute("invitationStatus", invStatus);
        model.addAttribute("pendingCount", invitationService.countPendingInvitations(currentUser));
        return "profile/view";
    }

    // ========== Редагування власної анкети ==========
    @GetMapping("/my/edit")
    public String editProfileForm(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User currentUser = userService.findByUsername(userDetails.getUsername());
        Profile profile = profileService.getByUser(currentUser);
        model.addAttribute("profileDto", profileService.toDto(profile));
        model.addAttribute("pendingCount", invitationService.countPendingInvitations(currentUser));
        return "profile/edit";
    }

    @PostMapping("/my/edit")
    public String editProfile(@AuthenticationPrincipal UserDetails userDetails,
                              @Valid @ModelAttribute("profileDto") ProfileDto dto,
                              BindingResult result,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (result.hasErrors()) {
            User currentUser = userService.findByUsername(userDetails.getUsername());
            model.addAttribute("pendingCount", invitationService.countPendingInvitations(currentUser));
            return "profile/edit";
        }
        User currentUser = userService.findByUsername(userDetails.getUsername());
        profileService.updateProfile(currentUser, dto);
        redirectAttributes.addFlashAttribute("success", "Анкету успішно оновлено!");
        return "redirect:/profiles/my/edit";
    }

    // ========== Моя анкета ==========
    @GetMapping("/my")
    public String myProfile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User currentUser = userService.findByUsername(userDetails.getUsername());
        Profile profile = profileService.getByUser(currentUser);
        model.addAttribute("profile", profile);
        model.addAttribute("pendingCount", invitationService.countPendingInvitations(currentUser));
        return "profile/my";
    }
}
