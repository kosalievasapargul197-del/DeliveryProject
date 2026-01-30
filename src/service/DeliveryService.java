package service;

import enums.DeliveryStatus;
import models.Delivery;

import java.util.List;

public interface DeliveryService {
    String addDelivery(Delivery delivery);
    List<Delivery> getDeliveryByStatus(DeliveryStatus deliveryStatus);
    Delivery getDeliveryByCourier(Long courierId);
    String updateDeliveryStatus(Long deliveryId, DeliveryStatus newStatus);
    String deleteDelivery(Long id);
}
