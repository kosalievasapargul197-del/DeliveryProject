package dateBase;

public class GenerateID {
    static Long deliveryId = 0L;
    static Long courierId = 0L;
    static Long packageId = 0L;

    public static Long getDeliveryId(){
        return ++deliveryId;
    }

    public static Long getCourierId(){
        return  ++courierId;
    }

    public static Long getPackageId(){
        return ++packageId;
    }

}
