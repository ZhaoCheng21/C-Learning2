package com.xiaoxin.day4.repository;

import com.xiaoxin.day2.VisaApplication;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class InMemoryVisaRepository implements VisaRepository {
    private final List<VisaApplication> database = Collections.synchronizedList(new ArrayList<>());

    @Override
    public void save(VisaApplication application) {
        if (application == null) return;
        database.add(application);
    }

    @Override
    public int getCount() {
        return database.size(); // 返回当前存了多少条
    }
}