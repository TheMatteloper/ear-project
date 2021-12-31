package cvut.reservation.system.dao;

import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;
import org.springframework.stereotype.Repository;

import javax.persistence.NoResultException;

@Repository
public class PersonDao extends BaseDao<Person>{

    protected PersonDao() {
        super(Person.class);
    }

    public Person findByUsername(String username) {
        try {
            return em.createNamedQuery("Person.findByUsername", Person.class).setParameter("username", username).getSingleResult();
        } catch (NoResultException e){
            return null;
        }
    }
}
