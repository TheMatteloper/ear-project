package dao;

import model.Person;
import org.springframework.stereotype.Repository;

import javax.persistence.NoResultException;



@Repository
public class PersonDao extends BaseDao<Person> {

    public PersonDao() {
        super(Person.class);
    }

    public Person findByUsername(String username) {
        try {
            return em.createNamedQuery("Person.findByUsername", Person.class).setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
