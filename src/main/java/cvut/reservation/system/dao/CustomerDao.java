package cvut.reservation.system.dao;

import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;

public class CustomerDao extends BaseDao<Customer>{

    protected CustomerDao(Class<Customer> type) {
        super(Customer.class);
    }

    /*public Customer findByUsername(String username) {
        try {
            return em.createNamedQuery("Customer.findByUsername", Customer.class).setParameter("username", username).getSingleResult();
        }
    }*/
}
