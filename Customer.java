package InsuranceSystem;

public class Customer implements CustomerInterface {

    private String insuranceType;
    private int coverageYears;

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public int getCoverageYears() {
        return coverageYears;
    }

    public void setCoverageYears(int coverageYears) {
        this.coverageYears = coverageYears;
    }

}
