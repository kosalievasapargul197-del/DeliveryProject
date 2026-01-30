package service;

import models.Package;

import java.util.List;

public interface PackageService {
    String createPackage(Package aPackage);
    List<Package> sortPackageByType();
    List<Package> sortPackageByWeight();
}
