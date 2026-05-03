package com.dating.repository;

import com.dating.model.Invitation;
import com.dating.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface InvitationRepository extends JpaRepository<Invitation, Long> {

    List<Invitation> findBySenderOrderByCreatedAtDesc(User sender);

    List<Invitation> findByReceiverOrderByCreatedAtDesc(User receiver);

    Optional<Invitation> findBySenderAndReceiver(User sender, User receiver);

    @Query("SELECT i FROM Invitation i WHERE i.receiver = :user AND i.status = 'PENDING'")
    List<Invitation> findPendingByReceiver(@Param("user") User user);

    @Query("SELECT COUNT(i) FROM Invitation i WHERE i.receiver = :user AND i.status = 'PENDING'")
    long countPendingByReceiver(@Param("user") User user);

    // Чи є між двома користувачами прийняте запрошення (в будь-якому напрямку)
    @Query("SELECT COUNT(i) > 0 FROM Invitation i WHERE " +
           "((i.sender = :u1 AND i.receiver = :u2) OR (i.sender = :u2 AND i.receiver = :u1)) " +
           "AND i.status = 'ACCEPTED'")
    boolean areMutuallyConnected(@Param("u1") User u1, @Param("u2") User u2);
}
