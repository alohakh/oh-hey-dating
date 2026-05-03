package com.dating.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProfileDto {

    @NotBlank(message = "Ім'я обов'язкове")
    private String firstName;

    @NotBlank(message = "Прізвище обов'язкове")
    private String lastName;

    @Min(value = 18, message = "Вік мінімум 18 років")
    @Max(value = 100, message = "Вік максимум 100 років")
    private Integer age;

    private String gender;

    private String city;

    @Size(max = 1000, message = "Опис не більше 1000 символів")
    private String bio;

    private String photoUrl;

    // Закрита інформація
    private String phone;
    private String socialMedia;

    @Size(max = 1000)
    private String privateNotes;

    // Ключові слова через кому
    private String keywords;
}
