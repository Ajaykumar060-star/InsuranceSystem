package InsuranceSystem;

public abstract class Insurance extends BaseFunctionality implements InsuranceInterface{

    public void buyPolicy(int years) {

        System.out.println("Policy Purchased");
        int premium = years * 3000;
        System.out.println("Premium: " + premium);
    }
    public void buyPolicy(int years,int ExtraCoverageAmt) {

        System.out.println("Policy purchased with extra coverage amount");
        int premium = (years * 3000)+ExtraCoverageAmt;
        System.out.println("Premium: " + premium);

    }


    public void claimPolicy() {
        System.out.println("Claim Submitted");
    }
}
