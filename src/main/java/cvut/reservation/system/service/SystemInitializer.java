package cvut.reservation.system.service;


import cvut.reservation.system.enums.Position;
import cvut.reservation.system.enums.Salutation;
import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;
import cvut.reservation.system.model.RoomManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import javax.annotation.PostConstruct;

@Component
public class SystemInitializer {

    private static final Logger LOG = LoggerFactory.getLogger(SystemInitializer.class);

    /**
     * Default admin username
     */
    private static final String ADMIN_USERNAME = "ear-admin@fel.cz";

    private final PersonnelService userService;

    private final PlatformTransactionManager txManager;

    @Autowired
    public SystemInitializer(PersonnelService userService,
                             PlatformTransactionManager txManager) {
        this.userService = userService;
        this.txManager = txManager;
    }

    @PostConstruct
    private void initSystem() {
        TransactionTemplate txTemplate = new TransactionTemplate(txManager);
        txTemplate.execute((status) -> {
            generateAdmin();
            return null;
        });
    }

    /**
     * Generates an admin account if it does not already exist.
     */
    private void generateAdmin() {
        if (userService.exists(ADMIN_USERNAME)) {
            return;
        }
        final RoomManager admin = new RoomManager();
        admin.setUsername(ADMIN_USERNAME);
        admin.setFirstName("System");
        admin.setLastName("Administrator");
        admin.setPassword("adm1n");
        admin.setPosition(Position.ADMIN);
        admin.setAddress("FEL");
        admin.setEmail("email@com.cz");
        admin.setSalutation(Salutation.MR);
        admin.setTelephoneNumber(123);
        LOG.info("Generated admin user with credentials " + admin.getUsername() + "/" + admin.getPassword());
        userService.persist(admin);
    }
}
