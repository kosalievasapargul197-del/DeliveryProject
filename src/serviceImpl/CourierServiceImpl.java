package serviceImpl;

import dateBase.DateBase;
import models.Courier;
import service.CourierService;

import java.util.ArrayList;
import java.util.List;

public class CourierServiceImpl implements CourierService {
    @Override
    public String addCourier(Courier courier) {
        DateBase.couriers.add(courier);
        return "Courier added!";
    }

    @Override
    public Courier getAvailableCourier(boolean isTrue) {
        for (Courier c : DateBase.couriers){
            if(c.getAvailable().equals(isTrue)){
                return c;
            }
        }
        return null;
    }

    @Override
    public List<Courier> getAvailableCouriers() {
        List<Courier> isAvailableCouriers = new ArrayList<>();
        for (Courier c : DateBase.couriers){
            if(c.getAvailable()){
                isAvailableCouriers.add(c);
            }
        }
        return isAvailableCouriers;
    }

    @Override
    public List<Courier> getAllCouriers() {
        return DateBase.couriers;
    }

    @Override
    public List<Courier> getCouriersByRating(double minRating) {
        List<Courier> courierList = new ArrayList<>();
        for(Courier c : DateBase.couriers){
            if(c.getRating()==minRating){
                courierList.add(c);
            }
        }
        return courierList;
    }

    @Override
    public String upDateCourierStatus(Long id, boolean isAvailable) {
        for (Courier c : DateBase.couriers){
            if(c.getId().equals(id)){
                c.setAvailable(isAvailable);
                return "Courier status updated!";
            }

        }
        return "Courier status not found!";
    }

    @Override
    public void setCourierRating(Long id, double newRating) {
        for (Courier c : DateBase.couriers){
            if(c.getId().equals(id)){
                c.setRating(newRating);
            }
        }
    }
}
