package dev.voicetab;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;

/** Holds per-player voice chat state. Deliberately free of voicechat API types. */
public class VoiceState {

    public enum State { SPEAKING, CONNECTED, MUTED, NONE }

    private final Map<UUID, BooleanSupplier> connected = new ConcurrentHashMap<>();
    private final Map<UUID, Long> lastSpoke = new ConcurrentHashMap<>();

    public void connect(UUID id, BooleanSupplier isMuted) {
        connected.put(id, isMuted);
    }

    public void disconnect(UUID id) {
        connected.remove(id);
        lastSpoke.remove(id);
    }

    public void markSpeaking(UUID id) {
        lastSpoke.put(id, System.currentTimeMillis());
    }

    public State get(UUID id, long speakingTimeoutMs) {
        BooleanSupplier muted = connected.get(id);
        if (muted == null) return State.NONE;
        boolean isMuted;
        try {
            isMuted = muted.getAsBoolean();
        } catch (Throwable t) {
            isMuted = false;
        }
        if (isMuted) return State.MUTED;
        Long last = lastSpoke.get(id);
        if (last != null && System.currentTimeMillis() - last <= speakingTimeoutMs) {
            return State.SPEAKING;
        }
        return State.CONNECTED;
    }
}
