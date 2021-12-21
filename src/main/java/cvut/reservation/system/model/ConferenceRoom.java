package cvut.reservation.system.model;


import cvut.reservation.system.enums.*;
import javax.persistence.*;
import java.util.List;

@Entity
@NamedQueries({
        @NamedQuery(name = "ConferenceRoom.findByCategory", query = "SELECT c from ConferenceRoom c WHERE :category = c.building"),
        @NamedQuery(name = "ConferenceRoom.getAll", query = "SELECT c from ConferenceRoom c")
})
public class ConferenceRoom extends AbstractEntity{

    @Basic(optional = false)
    @Column(nullable = false)
    private String name;

    @Basic(optional = false)
    @Column(nullable = false)
    private String designation;

    @Basic(optional = false)
    @Column(nullable = false)
    private Integer numberOfSeats;

    @Basic(optional = false)
    @Column(nullable = false)
    private Integer costPerHour;

    @Basic(optional = false)
    @Column(nullable = false)
    private String size;

    @Basic(optional = false)
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private State state;


    @Basic(optional = false)
    @Column(nullable = false)
    private Boolean prioritization;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<SpecialEquipment> specialEquipments;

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

    public void setBuilding(Building building) {
        this.building = building;
    }
}