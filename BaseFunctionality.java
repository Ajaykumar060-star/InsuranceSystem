package InsuranceSystem;

public abstract class BaseFunctionality implements BaseFunctionalityInterface{
    private int policyId;
    private int premium;

    public int getPolicyId() {
        return policyId;
    }

    public void setPolicyId(int policyId) {
        this.policyId = policyId;
    }

    public int getPremium() {
        return premium;
    }

    public void setPremium(int premium) {
        this.premium = premium;
    }
}
