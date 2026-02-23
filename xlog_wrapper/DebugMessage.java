package com.xunmeng.pinduoduo.xlog_wrapper;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DebugMessage {
    private String date;
    private boolean ignoreUploadLimit;
    @SerializedName("log_level")
    private String logLevel;
    private boolean needWifi;
    private String pddid;
    private String[] type;
    private String uid;
    private String uuid;

    public String toString() {
        return "DebugMessage{uid='" + this.uid + "', type=" + Arrays.toString(this.type) + ", date='" + this.date + "', needWifi=" + this.needWifi + ", uuid='" + this.uuid + "', pddid='" + this.pddid + "', logLevel='" + this.logLevel + "', ignoreUploadLimit=" + this.ignoreUploadLimit + '}';
    }

    public void setIgnoreUploadLimit(boolean z) {
        this.ignoreUploadLimit = z;
    }

    public void setLogLevel(String str) {
        this.logLevel = str;
    }

    public void setNeedWifi(boolean z) {
        this.needWifi = z;
    }

    public void setPddid(String str) {
        this.pddid = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String getDate() {
        return this.date;
    }

    public String getLogLevel() {
        return this.logLevel;
    }

    public String getPddid() {
        return this.pddid;
    }

    public String[] getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isIgnoreUploadLimit() {
        return this.ignoreUploadLimit;
    }

    public boolean isNeedWifi() {
        return this.needWifi;
    }
}
