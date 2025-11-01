package com.example.demo.entities;


import java.sql.Timestamp;
import java.util.Set;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Order {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="order_id")
	long order_id;
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	@JsonIgnoreProperties("order")
	Customer customer ;
	
	@Column(name="total_amount")
	long total_amount;
	
	@Column(name="order_date")
     Timestamp order_date = new Timestamp(System.currentTimeMillis()) ;
	
	
	   @Enumerated(EnumType.STRING)// Saves enum name (e.g. "PENDING") instead of number in DB
	    @Column(name = "status")
	  OrderStatus status = OrderStatus.PENDING;
	   
	   
	@OneToMany(mappedBy ="order" , cascade = CascadeType.ALL , orphanRemoval = true)
	@JsonIgnoreProperties("order")
	Set<OrderItem> item;
}
