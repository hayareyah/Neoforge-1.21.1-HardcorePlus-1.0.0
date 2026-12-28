
package com.hayareyah.hardcoreplus.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public class ModNetworking {

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(
                TotemRevivePayload.TYPE,
                TotemRevivePayload.STREAM_CODEC,
                TotemRevivePayload::handle
        );
    }
}