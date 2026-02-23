package com.xunmeng.pinduoduo.social.common.taskschedule;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public enum TaskStatus {
    NOT_START,
    SUCCESS,
    FAILURE,
    RUNNING,
    RETRY,
    FORBID,
    CANCEL;

    public boolean isCanCancelStatus() {
        if (this != RUNNING && this != RETRY) {
            return false;
        }
        return true;
    }

    public boolean isStartStatus() {
        if (this != NOT_START && this != FAILURE && this != CANCEL) {
            return false;
        }
        return true;
    }
}
