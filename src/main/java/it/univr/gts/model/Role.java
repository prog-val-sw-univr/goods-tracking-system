package it.univr.gts.model;

public enum Role {
    SHIPMENT_MANAGER("/ShipmentManager/Dashboard"),
    GOODS_GUARDIAN("/GoodsGuardian/Dashboard"),
    CONSUMER("/Consumer/Dashboard"),
    CERTIFICATION_AUTHORITY("/CertificationAuthority/Dashboard"),
    IOT_OFFICER("/IoTOfficer/Dashboard");


    private final String homeUrl;
    Role(String homeUrl) {
        this.homeUrl = homeUrl;
    }
    public String getHomeUrl() {
        return homeUrl;
    }
}