package cvut.reservation.system.dao;

import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;
import org.springframework.stereotype.Repository;

import javax.persistence.NoResultException;

@Repository
public class CustomerDao extends BaseDao<Customer>{

    protected CustomerDao() {
        super(Customer.class);
    }

    public Customer findByUsername(String username) {
        try {
            return em.createNamedQuery("Customer.findByUsername", Customer.class).setParameter("username", username).getSingleResult();
        } catch (NoResultException e){
            return null;
        }
    }
}
