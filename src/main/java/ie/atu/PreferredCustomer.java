package ie.atu;

public class PreferredCustomer extends Customer {
  private int loyaltyPoints;
  private double discountLevel; // 0.05 for 5%, etc.

  public PreferredCustomer() {
    super();
  }

  public PreferredCustomer(String name, String address, String phoneNumber, int customerNumber, boolean mailingList, int loyaltyPoints) {
    super(name, address, phoneNumber, customerNumber, mailingList);
    this.loyaltyPoints = loyaltyPoints;
  }

  public int getLoyaltyPoints() {
    return loyaltyPoints;
  }

  public void setLoyaltyPoints(int loyaltyPoints) {
    this.loyaltyPoints = loyaltyPoints;
    updateDiscountLevel();
  }

  public double getDiscountLevel() {
    return discountLevel;
  }

  public void setDiscountLevel(double discountLevel) {
    this.discountLevel = discountLevel;
  }

  @Override
  public String toString() {
    return "PreferredCustomer{" +
            "customer=" + super.toString() +
            "loyaltyPoints=" + loyaltyPoints +
            ", discountLevel=" + discountLevel +
            '}';
  }

  private void updateDiscountLevel() {
    // set discountLevel based on loyaltyPoints
    if (this.loyaltyPoints >= 2000) {
      this.discountLevel = 0.1;
    } else if (this.loyaltyPoints >= 1500) {
      this.discountLevel = 0.07;
    } else if (this.loyaltyPoints >= 1000) {
      this.discountLevel = 0.06;
    } else if (this.loyaltyPoints >= 500) {
      this.discountLevel = 0.05;
    } else {
      this.discountLevel = 0.00;
    }
  }

  public void addLoyaltyPoints(int points) {
    this.loyaltyPoints += points;
    updateDiscountLevel();
  }


}
