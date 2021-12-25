package cvut.reservation.system.model;

import javax.persistence.*;

@Entity
@NamedQueries({
        @NamedQuery(name = "Building.findBuilding", query = "SELECT c from Building  c WHERE :address = c.address and :name = c.name")
})
public class Building extends AbstractEntity {

    @Basic(optional = false)
    @Column(nullable = false)
    private String address;

    @Basic(optional = false)
    @Column(nullable = false)
    private String name;

    public String getAddress() {
        return address;
    }

    public String getName() {
        return name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }
}
