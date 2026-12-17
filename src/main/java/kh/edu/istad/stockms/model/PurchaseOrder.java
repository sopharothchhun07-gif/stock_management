package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.UUID;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="")

public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String poNumber;

    @Column(nullable = false)
    private Integer orderDate;

    private LocalDate exceptedDate;

    @Column(nullable = false)
    private String status;

    @Column (nullable = false)
    private BigDecimal totalAmount;

    @ManyToOne
    @JoinColumn(name ="supplier", nullable = false)
    private Supplier supplier;


    @OneToMany(mappedBy = "purchaseOrder",
            cascade = CascadeType.ALL)
    private List<PurchaseOrderDetail> purchaseOrderDetails;




}
