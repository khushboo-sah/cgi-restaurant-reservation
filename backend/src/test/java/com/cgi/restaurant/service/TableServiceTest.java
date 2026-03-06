package com.cgi.restaurant.service;

import com.cgi.restaurant.model.Table;
import com.cgi.restaurant.model.ReservationRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TableServiceTest {
    private TableService service;

    @BeforeEach
    public void setup() {
        service = new TableService();
        service.init();
        // make sure at least one table unreserved for tests
        service.getTables().forEach(t -> t.setReserved(false));
    }

    @Test
    public void testRecommendExactMatch() {
        ReservationRequest req = new ReservationRequest();
        req.setPeople(2);
        req.setZone("window");
        Table t = service.recommend(req);
        assertNotNull(t);
        assertEquals(2, t.getSeats());
    }

    @Test
    public void testRecommendNoZoneMatch() {
        ReservationRequest req = new ReservationRequest();
        req.setPeople(2);
        req.setZone("nonexistent");
        Table t = service.recommend(req);
        assertNull(t);
    }
}