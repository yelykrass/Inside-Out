package dev.yely.db;

import java.time.LocalDateTime;
import java.util.List;

import dev.yely.contacts.InterfaceDatabase;
import dev.yely.models.Moment;

public class MomentDatabase implements InterfaceDatabase {

    private List<Moment> moments;

    @Override
    public void store(Moment moment) {
        moment.setRecordDate(LocalDateTime.now());
        moments.add(moment);
    }
}
