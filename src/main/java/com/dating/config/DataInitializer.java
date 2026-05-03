package com.dating.config;

import com.dating.model.Invitation;
import com.dating.model.Profile;
import com.dating.model.User;
import com.dating.repository.InvitationRepository;
import com.dating.repository.ProfileRepository;
import com.dating.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final InvitationRepository invitationRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        // Совунья
        User u1 = createUser("sovunya", "sovunya@smeshariki.ua", "password");
        createProfile(u1, "Совунья", "Смішарик", 28, "Жінка", "Ромашкова галявина",
            " Люблю астрономію, медицину та читати книги вночі під зірками. ",
            "+380991112233", "smeshariki.ua/sovunya",
            "Люблю бокс",
            "медицина, астрономія, книги",
            "https://i.pinimg.com/736x/09/0f/5e/090f5e95b115be8c806257e946a73e25.jpg");

        // Їжачок
        User u2 = createUser("yizhachok", "yizhachok@smeshariki.ua", "password");
        createProfile(u2, "Їжачок", "Смішарик", 22, "Чоловік", "Лісова хатинка",
            "Люблю яблука",
            "+380672223344", "smeshariki.ua/yizhachok",
            "Природа харашо",
            "живопис, природа, мрії, тиша, мистецтво",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSbDuby4xlmwtcD1iPGp_-wOsfqw-85YsL35w&s");

        // Нюша
        User u3 = createUser("nyusha", "nyusha@smeshariki.ua", "password");
        createProfile(u3, "Нюша", "Гаврюша", 20, "Жінка", "Рожевий будиночок",
            "Ботокс і косметика це про мене",
            "+380503334455", "smeshariki.ua/nyusha",
            "Моя космеетика",
            "мода, танці, спів, краса, принцеси",
            "https://static.wikia.nocookie.net/smesharikiarhives/images/b/ba/%D0%9D%D1%8E%D1%88%D0%B0_%D0%A2%D0%97.png/revision/latest/thumbnail/width/360/height/450?cb=20260328043509&path-prefix=ru");

        // Кар-Карич
        User u4 = createUser("karkanych", "karkanych@smeshariki.ua", "password");
        createProfile(u4, "Кар-Карич", "Смішарик", 45, "Чоловік", "Стара вежа",
            "Мадрівник ще який ",
            "+380634445566", "smeshariki.ua/karkanych",
            "Мій щоденник мандрів та колекція артефактів.",
            "подорожі, мудрість, історії, пригоди, знання",
            "https://relaza.com/sites/default/files/styles/medium/public/pictures/picture-58758-1683734719.jpg?itok=mRxSw189");

        // Крош
        User u5 = createUser("krosh", "krosh@smeshariki.ua", "password");
        createProfile(u5, "Крош", "Пригун", 19, "Чоловік", "Синя хатинка",
            "Люблю адреналін",
            "+380505556677", "smeshariki.ua/krosh",
            "Мій спортивний інвентар.",
            "спорт, пригоди, енергія, друзі, веселощі",
            "https://static.wikia.nocookie.net/shararam-smeshi/images/3/3f/Icon_Magic_KungFuKrosh.png/revision/latest?cb=20150805085353&path-prefix=ru");

        // Копатич
        User u6 = createUser("kopatych", "kopatych@smeshariki.ua", "password");
        createProfile(u6, "Копатич", "Копатель", 35, "Чоловік", "Городець",
            "Копаю картошку",
            "+380676667788", "smeshariki.ua/kopatych",
            "Мій городець і таємні рецепти варення.",
            "городництво, природа, варення, спокій, їжа",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR6fAXL-suwEoOyf1u3nnPxE4kRrYXNJv2P5g&s");

        // Тестове запрошення від Совуньї до Їжачка
        Invitation inv = new Invitation();
        inv.setSender(u1);
        inv.setReceiver(u2);
        inv.setMessage("Сподобався твій профіль:)");
        inv.setStatus(Invitation.InvitationStatus.PENDING);
        invitationRepository.save(inv);

        // Прийняте запрошення від Нюші до Кар-Карича
        Invitation inv2 = new Invitation();
        inv2.setSender(u3);
        inv2.setReceiver(u4);
        inv2.setMessage("Привіт");
        inv2.setStatus(Invitation.InvitationStatus.ACCEPTED);
        invitationRepository.save(inv2);
    }

    private User createUser(String username, String email, String password) {
        User u = new User();
        u.setUsername(username);
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(password));
        u.setRole("ROLE_USER");
        return userRepository.save(u);
    }

    private void createProfile(User user, String firstName, String lastName,
                                int age, String gender, String city,
                                String bio, String phone, String socialMedia,
                                String privateNotes, String keywords, String photoUrl) {
        Profile p = new Profile();
        p.setUser(user);
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setAge(age);
        p.setGender(gender);
        p.setCity(city);
        p.setBio(bio);
        p.setPhone(phone);
        p.setSocialMedia(socialMedia);
        p.setPrivateNotes(privateNotes);
        p.setKeywords(keywords);
        p.setPhotoUrl(photoUrl);
        p.setActive(true);
        profileRepository.save(p);
    }
}
