package cvut.reservation.system.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@NamedQueries(
        {@NamedQuery(name = "Order.findAll", query = "SELECT c FROM Order c")}
)
@Table(name = "ORDER_RESERVATION")
public class Order extends AbstractEntity{

    @Column(columnDefinition = "TIMESTAMP")
    private LocalDateTime created;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Customer customer;

    @OneToMany(cascade = CascadeType.PERSIST, orphanRemoval = true)
    @JoinColumn(name = "order_id")
    @OrderBy("cost")
    private List<OrderItem> items;

    public Order() {
    }

    public Order(Reservation reservation) {
        this.customer = reservation.getOwner();
        assert reservation.getReservationItems() != null;
        this.items = reservation.getReservationItems().stream().map(OrderItem::new).collect(Collectors.toList());
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer user) {
        this.customer = user;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}
