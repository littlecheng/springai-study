

package com.nsy.springaistudy.entity;


import com.nsy.springaistudy.entity.api.OrderItem;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_order_item")
public final class OrderItemEntity extends OrderItem {

    private static final long serialVersionUID = 5685474394188443341L;

    @Id
    @Column(name = "order_item_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Override
    public long getOrderItemId() {
        return super.getOrderItemId();
    }

    @Column(name = "order_id")
    @Override
    public long getOrderId() {
        return super.getOrderId();
    }

    @Column(name = "user_id")
    @Override
    public int getUserId() {
        return super.getUserId();
    }

    @Column(name = "status")
    @Override
    public String getStatus() {
        return super.getStatus();
    }
}
