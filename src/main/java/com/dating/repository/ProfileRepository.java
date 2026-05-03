package com.dating.repository;

import com.dating.model.Profile;
import com.dating.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {

    Optional<Profile> findByUser(User user);

    Optional<Profile> findByUserId(Long userId);

    List<Profile> findByActiveTrue();

    @Query("SELECT p FROM Profile p WHERE p.active = true AND p.user.id != :userId")
    List<Profile> findAllActiveExcept(@Param("userId") Long userId);

    @Query("SELECT p FROM Profile p WHERE p.active = true AND p.user.id != :userId " +
           "AND (LOWER(p.keywords) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(p.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(p.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(p.city) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(p.bio) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Profile> searchByKeyword(@Param("keyword") String keyword, @Param("userId") Long userId);
}
