package cvut.reservation.system.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.Date;

@Entity
public class TimeSlot extends AbstractEntity {



    private Date dateFrom;
    private Date dateTo;
    private Integer price;



}
