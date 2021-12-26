package cvut.reservation.system.model;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.Date;

@Entity
//TODO namedQuery
public class TimeSlot extends AbstractEntity {

    //vytvoří se předem třeba na rok

    @Basic(optional = false)
    @Column(nullable = false)
    private Date dateFrom;

    @Basic(optional = false)
    @Column(nullable = false)
    private Date dateTo;

    @Basic(optional = false)
    @Column(nullable = false)
    private Integer price;



}
