package com.xunmeng.pinduoduo.arch.vita.client;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.h;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class OfflineIndexComponentInfo implements Serializable {
    @SerializedName("cpnt_id")
    private String uniqueName = com.pushsdk.a.d;
    @SerializedName("version")
    private String version = com.pushsdk.a.d;
    @SerializedName("build_no")
    private String buildNumber = com.pushsdk.a.d;
    @SerializedName("index_url")
    private String indexUrl = com.pushsdk.a.d;
    @SerializedName("index_signkey")
    private String indexSignKey = com.pushsdk.a.d;

    public static OfflineIndexComponentInfo fromV3RemoteComp(RemoteComponentInfo remoteComponentInfo) {
        String str;
        OfflineIndexComponentInfo offlineIndexComponentInfo = new OfflineIndexComponentInfo();
        String str2 = remoteComponentInfo.buildNumber;
        String str3 = com.pushsdk.a.d;
        if (str2 == null) {
            str = com.pushsdk.a.d;
        } else {
            str = remoteComponentInfo.buildNumber;
        }
        offlineIndexComponentInfo.buildNumber = str;
        offlineIndexComponentInfo.uniqueName = remoteComponentInfo.uniqueName;
        if (remoteComponentInfo.version != null) {
            str3 = remoteComponentInfo.version;
        }
        offlineIndexComponentInfo.version = str3;
        offlineIndexComponentInfo.indexUrl = h.h(com.xunmeng.pinduoduo.arch.vita.b.a.b().q() + "/volantis3-open/component/index/%s/%s.zip", offlineIndexComponentInfo.buildNumber, offlineIndexComponentInfo.uniqueName);
        return offlineIndexComponentInfo;
    }

    public void setIndexSignKey(String str) {
        this.indexSignKey = str;
    }

    public String getBuildNumber() {
        return this.buildNumber;
    }

    public String getIndexSignKey() {
        return this.indexSignKey;
    }

    public String getIndexUrl() {
        return this.indexUrl;
    }

    public String getUniqueName() {
        return this.uniqueName;
    }

    public String getVersion() {
        return this.version;
    }
}
