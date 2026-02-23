package com.xunmeng.pinduoduo.chat.daren.userinfo.model;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class UserStatus implements Serializable {
    private boolean blacklist_status;
    private boolean silent_status;

    public void setBlacklist_status(boolean z) {
        this.blacklist_status = z;
    }

    public void setSilent_status(boolean z) {
        this.silent_status = z;
    }

    public boolean isBlacklist_status() {
        return this.blacklist_status;
    }

    public boolean isSilent_status() {
        return this.silent_status;
    }
}
