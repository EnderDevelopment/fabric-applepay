package com.donutsmp.payy;

import net.fabricmc.api.ClientModInitializer;

public class DonutsmpPayyClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        PayyCommand.init();
    }
}
