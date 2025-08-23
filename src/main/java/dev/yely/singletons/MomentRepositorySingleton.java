package dev.yely.singletons;

import dev.yely.repositories.MomentRepository;

public class MomentRepositorySingleton {

    private static MomentRepository INSTANCE;

    private MomentRepositorySingleton() {
    }

    public static MomentRepository getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new MomentRepository();
        }
        return INSTANCE;
    }
}
