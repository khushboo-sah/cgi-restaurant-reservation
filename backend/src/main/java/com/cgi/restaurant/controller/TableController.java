package com.cgi.restaurant.controller;

import com.cgi.restaurant.model.Table;
import com.cgi.restaurant.model.ReservationRequest;
import com.cgi.restaurant.service.TableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TableController {
    @Autowired
    private TableService tableService;

    @GetMapping("/tables")
    public List<Table> getTables() {
        return tableService.getTables();
    }

    @PostMapping("/recommend")
    public ResponseEntity<Table> recommend(@RequestBody ReservationRequest req) {
        Table t = tableService.recommend(req);
        if (t == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(t);
    }
}