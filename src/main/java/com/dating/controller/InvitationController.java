package com.dating.controller;

import com.dating.model.User;
import com.dating.service.InvitationService;
import com.dating.service.ProfileService;
import com.dating.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/invitations")
@RequiredArgsConstructor
public class InvitationController {

    private final InvitationService invitationService;
    private final UserService userService;
    private final ProfileService profileService;

    // ========== Надіслати запрошення ==========
    @PostMapping("/send/{receiverId}")
    public String sendInvitation(@PathVariable Long receiverId,
                                 @RequestParam(required = false) String message,
                                 @AuthenticationPrincipal UserDetails userDetails,
                                 RedirectAttributes redirectAttributes) {
        try {
            User sender = userService.findByUsername(userDetails.getUsername());
            User receiver = userService.findById(receiverId);
            invitationService.sendInvitation(sender, receiver, message);
            redirectAttributes.addFlashAttribute("success", "Запрошення надіслано!");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/profiles/" + receiverId;
    }

    // ========== Список запрошень ==========
    @GetMapping
    public String invitationsPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User currentUser = userService.findByUsername(userDetails.getUsername());

        model.addAttribute("sentInvitations", invitationService.getSentInvitations(currentUser));
        model.addAttribute("receivedInvitations", invitationService.getReceivedInvitations(currentUser));
        model.addAttribute("pendingCount", invitationService.countPendingInvitations(currentUser));
        return "invitation/list";
    }

    // ========== Відповісти на запрошення ==========
    @PostMapping("/{id}/accept")
    public String acceptInvitation(@PathVariable Long id,
                                   @AuthenticationPrincipal UserDetails userDetails,
                                   RedirectAttributes redirectAttributes) {
        User currentUser = userService.findByUsername(userDetails.getUsername());
        invitationService.respondToInvitation(id, currentUser, true);
        redirectAttributes.addFlashAttribute("success", "Запрошення прийнято! Тепер вам доступна закрита інформація.");
        return "redirect:/invitations";
    }

    @PostMapping("/{id}/reject")
    public String rejectInvitation(@PathVariable Long id,
                                   @AuthenticationPrincipal UserDetails userDetails,
                                   RedirectAttributes redirectAttributes) {
        User currentUser = userService.findByUsername(userDetails.getUsername());
        invitationService.respondToInvitation(id, currentUser, false);
        redirectAttributes.addFlashAttribute("info", "Запрошення відхилено.");
        return "redirect:/invitations";
    }
}
