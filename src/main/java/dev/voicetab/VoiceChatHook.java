package dev.voicetab;

import de.maxhenkel.voicechat.api.VoicechatConnection;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;
import de.maxhenkel.voicechat.api.events.PlayerConnectedEvent;
import de.maxhenkel.voicechat.api.events.PlayerDisconnectedEvent;

/** Simple Voice Chat plugin entry. Only loaded when voicechat is installed. */
public class VoiceChatHook implements VoicechatPlugin {

    private final VoiceState state;

    public VoiceChatHook(VoiceState state) {
        this.state = state;
    }

    @Override
    public String getPluginId() {
        return "voicetab";
    }

    @Override
    public void registerEvents(EventRegistration registration) {
        registration.registerEvent(PlayerConnectedEvent.class, this::onConnect);
        registration.registerEvent(PlayerDisconnectedEvent.class, e -> state.disconnect(e.getPlayerUuid()));
        registration.registerEvent(MicrophonePacketEvent.class, this::onMic);
    }

    private void onConnect(PlayerConnectedEvent event) {
        VoicechatConnection c = event.getConnection();
        if (c == null) return;
        state.connect(c.getPlayer().getUuid(), c::isDisabled);
    }

    private void onMic(MicrophonePacketEvent event) {
        VoicechatConnection c = event.getSenderConnection();
        if (c == null) return;
        state.markSpeaking(c.getPlayer().getUuid());
    }
}
