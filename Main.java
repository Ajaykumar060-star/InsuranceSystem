package InsuranceSystem;
/*
1.the project is about Insurance system.
2.4 java files - Customer, HealthInsurance, VehicleInsurance and Main.
3.The Customer java file have four variable-(policyId, premium, insuranceType and coverageYears).also need setters and getters method.
4.in healthinsurance java file there are two variable(policyid and premium). include methods buyPolicy and claimPolicy and need to print dental cover added .
5.in Vehiclrinsurance java file have 2 variablr (policyid and premium).include methods buyPolicy and claimPolicy and need to print as Roadside Assistance Added.
6.create abstract classes like basefunctionality and insurance to attain redudancy
7.interfaces are created to attain security.
8.override is created on vehicleinsurance-(vehicle insurance claim needs rc,fir etc)
9.overloading is crteated on health insurance -(healthinsurance policy with extra ioverage amount)
 */
public class Main {

    public static void main(String[] args) {


        Customer customer1 = new Customer();
        HealthInsurance health = new HealthInsurance();
        Customer customer2 = new Customer();
        VehicleInsurance vehicle = new VehicleInsurance();

        System.out.println("CUSTOMER 1: HEALTH");


        customer1.setInsuranceType("HEALTH");
        customer1.setCoverageYears(2);

        if (customer1.getInsuranceType()==("HEALTH")) {
            health.buyPolicy(customer1.getCoverageYears(),2000);//overloading
            health.addDentalCover();
        }

        System.out.println("CUSTOMER 2: VEHICLE");
        customer2.setInsuranceType("VEHICLE");
        vehicle.claimPolicy();
        customer2.setCoverageYears(2);

        if (customer2.getInsuranceType()==("VEHICLE")) {
            vehicle.buyPolicy(customer2.getCoverageYears());
            vehicle.addRoadsideAssist();
        }
    }
}

