package serviceImpl;

import dateBase.DateBase;
import models.Package;
import service.PackageService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PackageServiceImpl implements PackageService {
    @Override
    public String createPackage(Package aPackage) {
        DateBase.packages.add(aPackage);
        return "Package added!";
    }

    @Override
    public List<Package> sortPackageByType() {
        List<Package> packageList = new ArrayList<>(DateBase.packages);
        Collections.sort(packageList, new Comparator<Package>() {
            @Override
            public int compare(Package o1, Package o2) {
                return o1.getPackageType().compareTo(o2.getPackageType());
            }
        });
        return packageList;
    }

    @Override
    public List<Package> sortPackageByWeight() {
        List<Package> sortByWeight = new ArrayList<>(DateBase.packages);
        Collections.sort(sortByWeight, Comparator.comparing(Package::getWeight));
        return sortByWeight;
    }
}
