package com.dating.service;

import com.dating.model.Invitation;
import com.dating.model.User;
import com.dating.repository.InvitationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InvitationService {

    private final InvitationRepository invitationRepository;

    @Transactional
    public Invitation sendInvitation(User sender, User receiver, String message) {
        // Перевірка чи вже є запрошення
        invitationRepository.findBySenderAndReceiver(sender, receiver).ifPresent(inv -> {
            throw new IllegalStateException("Ви вже надіслали запрошення цьому користувачу");
        });

        Invitation invitation = new Invitation();
        invitation.setSender(sender);
        invitation.setReceiver(receiver);
        invitation.setMessage(message);
        invitation.setStatus(Invitation.InvitationStatus.PENDING);
        return invitationRepository.save(invitation);
    }

    @Transactional
    public void respondToInvitation(Long invitationId, User currentUser, boolean accept) {
        Invitation invitation = invitationRepository.findById(invitationId)
            .orElseThrow(() -> new RuntimeException("Запрошення не знайдено"));

        if (!invitation.getReceiver().getId().equals(currentUser.getId())) {
            throw new SecurityException("Немає доступу");
        }

        invitation.setStatus(accept ? Invitation.InvitationStatus.ACCEPTED : Invitation.InvitationStatus.REJECTED);
        invitation.setRespondedAt(LocalDateTime.now());
        invitationRepository.save(invitation);
    }

    public List<Invitation> getSentInvitations(User user) {
        return invitationRepository.findBySenderOrderByCreatedAtDesc(user);
    }

    public List<Invitation> getReceivedInvitations(User user) {
        return invitationRepository.findByReceiverOrderByCreatedAtDesc(user);
    }

    public List<Invitation> getPendingInvitations(User user) {
        return invitationRepository.findPendingByReceiver(user);
    }

    public long countPendingInvitations(User user) {
        return invitationRepository.countPendingByReceiver(user);
    }

    public boolean canViewPrivateInfo(User viewer, User target) {
        return invitationRepository.areMutuallyConnected(viewer, target);
    }

    public boolean hasSentInvitation(User sender, User receiver) {
        return invitationRepository.findBySenderAndReceiver(sender, receiver).isPresent();
    }

    public Invitation.InvitationStatus getInvitationStatus(User sender, User receiver) {
        return invitationRepository.findBySenderAndReceiver(sender, receiver)
            .map(Invitation::getStatus)
            .orElse(null);
    }
}
