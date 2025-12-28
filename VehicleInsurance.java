package InsuranceSystem;

public class VehicleInsurance extends Insurance {

    @Override
    public void claimPolicy() {
        System.out.println("Vehicle claim requires RC, FIR, and accident photos");
    }

    public void addRoadsideAssist() {
        System.out.println("Roadside Assistance Added");
    }
}
