package dao;

import config.AppConfig;
import model.AbstractEntity;
import model.Building;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ContextConfiguration;
import service.BaseService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@Disabled
@DataJpaTest
@ComponentScan(basePackageClasses = {AppConfig.class, BaseDao.class, AbstractEntity.class, BaseService.class,BaseDaoTest.class})
public class BaseDaoTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private  BuildingDao sut;


    @Test
    public void persistSavesSpecifiedInstance() {
        final Building b = new Building();
        b.setName("bla");
        sut.persist(b);
        assertNotNull(b.getId());

        final Building result = em.find(Building.class, b.getId());
        assertNotNull(result);
        assertEquals(b.getId(), result.getId());
        assertEquals(b.getName(), result.getName());
    }


}
