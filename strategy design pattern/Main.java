
// Step 1: Strategy Interface
// Ye ek contract hai - har payment class ko pay() method implement karna padega

interface PaymentStrategy{
    void pay(int amount);
}
// Step 2: Concrete Strategy - Credit Card
// Ye ek specific payment method ka implementation hai
class CreditCard implements PaymentStrategy{
    @Override
    public void pay(int amt){
        // Credit card se payment ka logic (yaha sirf print kar rahe hain)
        System.out.println("pay using Credit card and the ammount is: " + amt);

    }

}
// Step 3: Concrete Strategy - UPI
// Dusra payment method
class UpiPayment implements PaymentStrategy{
    @Override 
    public void pay(int amt){
         // UPI payment logic
        System.out.println("pay using UPI and the ammount is: " + amt);
    }
}


// Step 4: Context Class
// Ye class khud payment nahi karti, balki strategy ko use karti hai

class ShoppingCart{

    // Reference of strategy (koi bhi PaymentStrategy ho sakta hai)
    private PaymentStrategy strategyObj;

    // Runtime pe strategy set/change karne ke liye method
    public void setStrategy(PaymentStrategy strategyObj){
        this.strategyObj = strategyObj;
    }

    // Checkout method - yaha actual call hota hai
    public void checkout(int amt){
        // Safety check (good practice)
        if(strategyObj == null){
            System.out.println("Please select a payment method");
            return;
        }

        // Delegation: kaam strategy ko de diya
        strategyObj.pay(amt);
    } 
}

// Step 5: Main Class (Entry Point)
// Sirf ye class public hogi
public class Main{
    public static void main(String[] args){

        // Shopping cart object create kiya
        ShoppingCart obj = new ShoppingCart();
          // 👉 Credit Card Strategy use kar rahe hain
        obj.setStrategy(new CreditCard());
        obj.checkout(1000);
        // 👉 Runtime pe strategy change ki
        obj.setStrategy(new UpiPayment());
        obj.checkout(500);
    }
}