package dev.yely.repositories;

import dev.yely.contacts.InterfaceDatabase;
import dev.yely.db.MomentDatabase;
import dev.yely.models.Moment;

public class MomentRepository {
    private InterfaceDatabase db;

    public MomentRepository() {
        this.db = new MomentDatabase();
    }

    public void StoreMoment(Moment moment) {
        db.store(moment);
    }
}
