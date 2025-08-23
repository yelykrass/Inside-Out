package dev.yely.singletons;

import dev.yely.controllers.MomentController;

public class MomentControllerSingleton {

    private static final MomentController INSTANCE = new MomentController();

    public static MomentController getInstance() {
        return INSTANCE;
    }

}
