package ms_users.dto.response;

public record UsersResponse(
        long userId,
        String fio,
        String address,
        String phone,
        String email
) {
}