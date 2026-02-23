package com.xunmeng.pinduoduo.app_push_empower.stark_notification.main;

import android.app.PendingIntent;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class StarkOption {
    public PendingIntent deleteIntent;
    public PendingIntent forwardIntent;
    private String id;
    public boolean isSystemUi;
    public int notificationId;
    public boolean vivoUnfoldLimit;
    public boolean xiaomiBadge;
    public boolean lockShow = true;
    public boolean isResident = false;
    public boolean isOnTop = false;
    public int residentDurationSeconds = 0;
    public int onTopDurationSeconds = 0;
    public int onTopPriority = 0;
    public boolean vivoUnfold = false;
    public int vivoUnfoldPriority = 0;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class Builder {
        StarkOption option = new StarkOption();

        public Builder setLockShow(boolean z) {
            this.option.lockShow = z;
            return this;
        }

        public Builder setNotificationId(int i) {
            this.option.notificationId = i;
            return this;
        }

        public Builder setOnTop(boolean z, int i, int i2) {
            this.option.isOnTop = z;
            this.option.onTopDurationSeconds = i;
            this.option.onTopPriority = i2;
            return this;
        }

        public Builder setPendingIntent(PendingIntent pendingIntent, PendingIntent pendingIntent2) {
            this.option.deleteIntent = pendingIntent;
            this.option.forwardIntent = pendingIntent2;
            return this;
        }

        public Builder setResident(boolean z, int i) {
            this.option.isResident = z;
            this.option.residentDurationSeconds = i;
            return this;
        }

        public Builder setSystemUi(boolean z) {
            this.option.isSystemUi = z;
            return this;
        }

        public Builder setVivoUnfold(boolean z, int i, boolean z2) {
            this.option.vivoUnfold = z;
            this.option.vivoUnfoldPriority = i;
            this.option.vivoUnfoldLimit = z2;
            return this;
        }

        public Builder setXiaomiBadge(boolean z) {
            this.option.xiaomiBadge = z;
            return this;
        }

        public StarkOption build() {
            return this.option;
        }
    }

    public String toString() {
        return "StarkOption{ontop:[isOnTop=" + this.isOnTop + ", onTopDurationSeconds=" + this.onTopDurationSeconds + ", onTopPriority=" + this.onTopPriority + "], resident:[isResident=" + this.isResident + ", residentDurationSeconds=" + this.residentDurationSeconds + "], vivoUnfold=" + this.vivoUnfold + ", isSystemUi=" + this.isSystemUi + ", deleteIntent=" + this.deleteIntent + ", forwardIntent=" + this.forwardIntent + ", lockShow=" + this.lockShow + '}';
    }

    public PendingIntent getDeleteIntent() {
        return this.deleteIntent;
    }

    public PendingIntent getForwardIntent() {
        return this.forwardIntent;
    }

    public String getId() {
        return this.id;
    }

    public int getNotificationId() {
        return this.notificationId;
    }

    public int getOnTopDurationSeconds() {
        return this.onTopDurationSeconds;
    }

    public int getOnTopPriority() {
        return this.onTopPriority;
    }

    public int getResidentDurationSeconds() {
        return this.residentDurationSeconds;
    }

    public int getVivoUnfoldPriority() {
        return this.vivoUnfoldPriority;
    }

    public boolean isLockShow() {
        return this.lockShow;
    }

    public boolean isOnTop() {
        return this.isOnTop;
    }

    public boolean isResident() {
        return this.isResident;
    }

    public boolean isSystemUi() {
        return this.isSystemUi;
    }

    public boolean isVivoUnfold() {
        return this.vivoUnfold;
    }

    public boolean isVivoUnfoldLimit() {
        return this.vivoUnfoldLimit;
    }

    public boolean isXiaomiBadge() {
        return this.xiaomiBadge;
    }
}
