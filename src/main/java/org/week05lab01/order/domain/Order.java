package org.week05lab01.order.domain;

import org.week05lab01.client.domain.Client;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity(name = "sales_order")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	Client client;

	public Order() {
	}

	public Order(Long id, String client) {
		this.id = id;
		this.client = client;
	}
}
