package cvut.reservation.system.enviroment;



import cvut.reservation.system.model.Customer;

import java.util.Random;

public class Generator {

    private static final Random RAND = new Random();

    public static int randomInt() {
        return RAND.nextInt();
    }

    public static boolean randomBoolean() {
        return RAND.nextBoolean();
    }


    public static Customer generateUser() {
        final Customer customer = new Customer();
        customer.setFirstName("FirstName" + randomInt());
        customer.setLastName("LastName" + randomInt());
        customer.setUsername("username" + randomInt() + "@kbss.felk.cvut.cz");
        customer.setPassword(Integer.toString(randomInt()));
        return customer;
    }

    /*
    public static Product generateProduct() {
        final Product p = new Product();
        p.setName("Product" + randomInt());
        p.setAmount(1);
        p.setPrice(1.0);
        return p;
    }
    */



}
