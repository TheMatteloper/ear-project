package cvut.reservation.system.model;


import cvut.reservation.system.enums.*;
import javax.persistence.*;

@Entity
@NamedQueries({
        @NamedQuery(name = "ConferenceRoom.findByCategory", query = "SELECT c from ConferenceRoom c WHERE :category = c.building")
})
public class ConferenceRoom extends AbstractEntity{

    private String name;
    private String designation;
    private Integer numberOfSeats;
    private Integer costPerHour;
    private String size;
    private State state;
    private SpecialEquipment specialEquipment;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Building building;


    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    public Integer getNumberOfSeats() {
        return numberOfSeats;
    }

    public Integer getCostPerHour() {
        return costPerHour;
    }

    public String getSize() {
        return size;
    }

    public State getState() {
        return state;
    }

    public SpecialEquipment getSpecialEquipment() {
        return specialEquipment;
    }

    public Building getBuilding() {
        return building;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setNumberOfSeats(Integer numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public void setCostPerHour(Integer costPerHour) {
        this.costPerHour = costPerHour;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setState(State state) {
        this.state = state;
    }

    public void setSpecialEquipment(SpecialEquipment specialEquipment) {
        this.specialEquipment = specialEquipment;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }
}