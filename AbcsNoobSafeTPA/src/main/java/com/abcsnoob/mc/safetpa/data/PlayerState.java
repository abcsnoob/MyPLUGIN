package com.abcsnoob.mc.safetpa.data;

import java.util.UUID;

/*
 * PlayerState
 * - Lưu trạng thái tạm thời cho player (e.g., miễn sát thương sau TP)
 */
public class PlayerState {
    private UUID uuid;
    private long protectUntil;

    public PlayerState(UUID uuid, long protectUntil) {
        this.uuid = uuid;
        this.protectUntil = protectUntil;
    }

    public boolean isProtected() {
        return System.currentTimeMillis() < protectUntil;
    }
}
