package main.java.dev.leaky.assistant.catalog;
import javax.annotation.processing.Generated;

@Entity
@Table(name="products")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GeneratedType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "price_cents", nullable = false)
    private Long priceCents;

    protected Product() {
    }

    public Product(String name, Long priceCents) {
        this.name = name;
        this.priceCents = priceCents;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Long getPriceCents() {
        return priceCents;
    } 
}
