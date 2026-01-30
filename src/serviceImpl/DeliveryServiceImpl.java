package serviceImpl;

import dateBase.DateBase;
import enums.DeliveryStatus;
import models.Delivery;
import service.DeliveryService;

import java.util.ArrayList;
import java.util.List;

public class DeliveryServiceImpl implements DeliveryService {

    @Override
    public String addDelivery(Delivery delivery) {
        DateBase.deliveries.add(delivery);
        return "Delivery added!";
    }

    @Override
    public List<Delivery> getDeliveryByStatus(DeliveryStatus deliveryStatus) {
        List<Delivery> deliveryList = new ArrayList<>();
        for (Delivery d : DateBase.deliveries){
            if(d.getDeliveryStatus().equals(deliveryStatus)){
                deliveryList.add(d);
            }
        }
        return deliveryList;
    }


    @Override
    public Delivery getDeliveryByCourier(Long courierId) {
        for (Delivery d : DateBase.deliveries){
            if(d.getCourier().equals(courierId)){
                return d;
            }
        }
        return null;
    }

    @Override
    public String updateDeliveryStatus(Long deliveryId, DeliveryStatus newStatus) {
        for (Delivery d : DateBase.deliveries){
            if(d.getId().equals(deliveryId)){
                d.setDeliveryStatus(newStatus);
                return "Delivery status updated!";
            }
        }
        return "";
    }

    @Override
    public String deleteDelivery(Long id) {
        for (Delivery d : DateBase.deliveries){
            if(d.getId().equals(id)){
                DateBase.deliveries.remove(d);
                return "Delivery deleted!";
            }
        }
        return "Delivery not found!";
    }
}
