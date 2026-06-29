package first.first.repository;

import org.springframework.stereotype.Repository;

import first.first.entity.User;

@Repository
public class UserRepository {

    public User getUser() {

        return new User(
                1L,
                "nirvikar",
                "12345",
                "ADMIN"
        );
    }

}