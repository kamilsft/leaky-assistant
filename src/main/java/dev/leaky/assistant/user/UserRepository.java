


package main.java.dev.leaky.assistant.user;

public interface UserRepository extends JpaRepository<User, Long>{
    Optional<User> findByUsername(String username);
}