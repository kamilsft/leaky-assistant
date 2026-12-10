package main.java.dev.leaky.assistant.order;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser_Username(String username);
    List<Order> findByUser_Id(String userId);
}
