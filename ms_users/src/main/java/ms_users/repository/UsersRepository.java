package ms_users.repository;

import ms_common.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsersRepository {
    private final List<User> users = new ArrayList<>(List.of(
            new User(1, "Пономаренко Д.В.", "г. Ставрополь, ул. Ленина, 12", "89620009911", "ponom@mail.ru"),
            new User(2, "Иванов И.И.", "г. Москва, ул. Тверская, 15", "89161234567", "ivanov@mail.ru"),
            new User(3, "Сидоров А.П.", "г. Санкт-Петербург, ул. Невский проспект, 25", "89219876543", "sidorov@mail.ru")
    ));

    public User getUser(long userId) {
        for (User user : users) {
            if (userId == user.userId()) {
                return user;
            }
        }
        return null;
    }
}
