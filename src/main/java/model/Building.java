package model;

import javax.persistence.Entity;

@Entity
public class Building extends AbstractEntity {

    private String address;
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
