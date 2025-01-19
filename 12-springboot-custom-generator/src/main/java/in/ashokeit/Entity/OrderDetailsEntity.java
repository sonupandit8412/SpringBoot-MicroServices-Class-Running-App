package in.ashokeit.Entity;

import java.util.Date;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="ORDER_DETAILS")
@Data
@Setter
@Getter
@NoArgsConstructor
@ToString
public class OrderDetailsEntity {
	
	@Id
	@Column(name="ORDER_ID")
	@GenericGenerator(name = "order_id_gen",strategy = "in.ashokeit.generator.OrderIdGenerator")
	@GeneratedValue(generator = "order_id_gen")
	private String orderId;
	
	@Column(name="ORDER_BY")
	private String orderBy;
	
	@Column(name="ORDER_PLACE_DT")
	@Temporal(TemporalType.DATE)
	private Date orderPalceDate;

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getOrderBy() {
		return orderBy;
	}

	public void setOrderBy(String orderBy) {
		this.orderBy = orderBy;
	}

	public Date getOrderPalceDate() {
		return orderPalceDate;
	}

	public void setOrderPalceDate(Date orderPalceDate) {
		this.orderPalceDate = orderPalceDate;
	}

	@Override
	public String toString() {
		return "OrderDetailsEntity [orderId=" + orderId + ", orderBy=" + orderBy + ", orderPalceDate=" + orderPalceDate
				+ "]";
	}
	
	
}
