package banque.repository;

import banque.entities.User;

public interface UserRepository {
    User save(User u);
    User findByEmail(String email);

}
