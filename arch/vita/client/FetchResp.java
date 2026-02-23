package com.xunmeng.pinduoduo.arch.vita.client;

import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FetchResp implements Serializable {
    public static com.android.efix.a efixTag = null;
    private static final long serialVersionUID = 7427043655302004794L;
    @SerializedName("delay_time")
    private int delayTime;
    @SerializedName("help_msg")
    private String helpMsg;
    @SerializedName("latest")
    private List<RemoteComponentInfo> latestComponents = new ArrayList();
    private boolean isV3Fetch = false;

    public String toString() {
        e c = d.c(new Object[0], this, efixTag, false, 4256);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "FetchResp{latestComponents=" + this.latestComponents + ", delayTime=" + this.delayTime + ", isV3Fetch=" + this.isV3Fetch + ", helpMsg='" + this.helpMsg + "'}";
    }

    public void setDelayTime(int i) {
        this.delayTime = i;
    }

    public void setHelpMsg(String str) {
        this.helpMsg = str;
    }

    public void setLatestComponents(List<RemoteComponentInfo> list) {
        this.latestComponents = list;
    }

    public void setV3Fetch(boolean z) {
        this.isV3Fetch = z;
    }

    public int getDelayTime() {
        return this.delayTime;
    }

    public String getHelpMsg() {
        return this.helpMsg;
    }

    public List<RemoteComponentInfo> getLatestComponents() {
        return this.latestComponents;
    }

    public boolean isV3Fetch() {
        return this.isV3Fetch;
    }
}
