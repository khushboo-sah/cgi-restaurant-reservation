package com.cgi.restaurant.service;

import com.cgi.restaurant.model.Table;
import com.cgi.restaurant.model.ReservationRequest;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class TableService {
    private List<Table> tables = new ArrayList<>();
    private Random random = new Random();

    @PostConstruct
    public void init() {
        // initialize some tables
        tables.add(new Table(1, 2, "window", false));
        tables.add(new Table(2, 4, "center", false));
        tables.add(new Table(3, 6, "quiet", false));
        tables.add(new Table(4, 8, "terrace", false));
            // All tables start as not reserved
    }

    public List<Table> getTables() {
        return tables;
    }

    public Table recommend(ReservationRequest req) {
        Table best = null;
        int bestScore = -1;
        for (Table t : tables) {
            if (t.isReserved()) continue;
            if (!t.getZone().equalsIgnoreCase(req.getZone())) continue;
            if (t.getSeats() < req.getPeople()) continue;
            int score = scoreTable(t, req);
            if (score > bestScore) {
                bestScore = score;
                best = t;
            }
        }
        return best;
    }

    private int scoreTable(Table t, ReservationRequest req) {
        int score = 0;
        // seats scoring: closer to people better
        int diff = t.getSeats() - req.getPeople();
        if (diff == 0) score += 10;
        else if (diff <= 2) score += 7;
        else score += 3;
        // preference match
        if (req.getPreference() != null && !req.getPreference().isEmpty()) {
            if (t.getZone().equalsIgnoreCase(req.getPreference())
                    || t.getZone().contains(req.getPreference())) {
                score += 5;
            }
        }
        return score;
    }
}