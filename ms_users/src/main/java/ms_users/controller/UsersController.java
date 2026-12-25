package ms_users.controller;

import ms_users.dto.response.UsersResponse;
import ms_common.model.User;
import ms_users.service.UsersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsersController {
    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @GetMapping("/api/users/{userId}")
    public ResponseEntity<UsersResponse> getUser(@PathVariable("userId") long userId) {
        User user = usersService.getUser(userId);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new UsersResponse(
                user.userId(),
                user.fio(),
                user.address(),
                user.phone(),
                user.email()
        ));
    }
}
