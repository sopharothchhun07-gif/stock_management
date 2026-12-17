package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table

public class Inventory {
    @Id
    @GeneratedValue( strategy = GenerationType.UUID)
    @ManyToOne
    private Product product;
    @ManyToOne
    private Warehouse warehouse;
    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private Instant createAt;
    private Instant updateAt;

}
