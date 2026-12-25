package ms_users.service;

import ms_common.model.User;
import org.springframework.stereotype.Service;
import ms_users.repository.UsersRepository;

@Service
public class UsersService {
    private final UsersRepository usersRepository;

    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public User getUser(long userId) {
        return usersRepository.getUser(userId);
    }
}
