package com.xunmeng.pinduoduo.arch.vita.client.pushpull;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PushResp implements Serializable {
    public static com.android.efix.a efixTag;
    @SerializedName("user_seq")
    private int userSeq = 0;
    @SerializedName("latest")
    private List<V3RemoteComponentInfo> latest = new ArrayList();
    @SerializedName("user_env")
    private String env = "PROD";

    public String getEnv() {
        return this.env;
    }

    public List<V3RemoteComponentInfo> getLatest() {
        return this.latest;
    }

    public int getUserSeq() {
        return this.userSeq;
    }
}
