package cvut.reservation.system.service;

import java.util.Collection;

public interface BaseService<T> {

    Collection<T> findAll();

    T find(Integer id);

    void persist(T instance);

    void persist(Collection<T> instances);

    void update(T instance);

    void remove(T instance);

    void remove(Collection<T> instances);

    /**
     * Checks whether instance with the specified id exists.
     *
     * @param id Instance identifier
     * @return Whether a matching instance exists
     */
    boolean exists(Integer id);

}
