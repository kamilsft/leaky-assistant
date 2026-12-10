package main.java.dev.leaky.assistant.order;

import java.time.Instant;

import javax.annotation.processing.Generated;

import main.java.dev.leaky.assistant.catalog.Product;
import main.java.dev.leaky.assistant.user.User;

@Entity
@Table(name = "orders")
public class Order {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optinal = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false, length = 50)
    private String status;

    @Column(name = "total_cents", nullable = false)
    private Long totalCents; 

    @Column(name = "shipping_address", nullable = false, columnDefinition = "TEXT")
    private String shippingAddress;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected Order() {
    }

    public Order(User user, Product product, String status,
                 Long totalCents, String shippingAddress) {

        this.user = user;
        this.product = product;
        this.status = status;
        this.totalCents = totalCents;
        this.shippingAddress = shippingAddress;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Product getProduct() {
        return product;
    }

    public String getStatus() {
        return status;
    }

    public Long getTotalCents() {
        return totalCents;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
