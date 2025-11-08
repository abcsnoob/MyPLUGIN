package com.abcsnoob.mc.safetpa.data;

import org.bukkit.Location;
import java.util.UUID;

/*
 * TpaRequest
 * - Lưu thông tin 1 request đang chờ
 */
public class TpaRequest {
    private UUID requester;
    private UUID target;
    private Location savedTargetLocation;
    private long createdAt;

    public TpaRequest(UUID requester, UUID target, Location targetLocation) {
        this.requester = requester;
        this.target = target;
        this.savedTargetLocation = targetLocation;
        this.createdAt = System.currentTimeMillis();
    }

    public UUID getRequester() { return requester; }
    public UUID getTarget() { return target; }
    public Location getSavedTargetLocation() { return savedTargetLocation; }
    public long getCreatedAt() { return createdAt; }
}
