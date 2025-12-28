package InsuranceSystem;

public class HealthInsurance extends Insurance
{
    @Override
    public void claimPolicy() {
        System.out.println("Health claim requires medical documents");
    }
    public void addDentalCover() {
        System.out.println("Dental Cover Added");
    }
}
