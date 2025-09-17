package com.itb.inf2em.pizzariae.model.repository;

import com.itb.inf2em.pizzariae.model.entity.ItemPedido;
import com.itb.inf2em.pizzariae.model.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
}
