package com.xunmeng.pinduoduo.web.base;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PointRecord implements Serializable {
    private String message;
    private String point;
    private long time;
    private boolean warning;

    public PointRecord(String str, String str2) {
        this(str, str2, false, System.currentTimeMillis());
    }

    public PointRecord(String str, String str2, boolean z) {
        this(str, str2, z, System.currentTimeMillis());
    }

    public PointRecord(String str, String str2, boolean z, long j) {
        this.time = j;
        this.point = str;
        this.message = str2;
        this.warning = z;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setPoint(String str) {
        this.point = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setWarning(boolean z) {
        this.warning = z;
    }

    public String getMessage() {
        return this.message;
    }

    public String getPoint() {
        return this.point;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isWarning() {
        return this.warning;
    }
}
