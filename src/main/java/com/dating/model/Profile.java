package com.dating.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // Відкрита інформація
    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    private Integer age;

    private String gender;

    private String city;

    @Column(length = 1000)
    private String bio;

    private String photoUrl;

    // Закрита інформація
    @Column(length = 500)
    private String phone;

    @Column(length = 500)
    private String socialMedia;

    @Column(length = 1000)
    private String privateNotes;

    // Ключові слова (зберігаємо як рядок через кому)
    @Column(length = 500)
    private String keywords;

    @Column(nullable = false)
    private boolean active = true;

    public List<String> getKeywordList() {
        if (keywords == null || keywords.isBlank()) return new ArrayList<>();
        List<String> list = new ArrayList<>();
        for (String kw : keywords.split(",")) {
            String trimmed = kw.trim();
            if (!trimmed.isEmpty()) list.add(trimmed);
        }
        return list;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
