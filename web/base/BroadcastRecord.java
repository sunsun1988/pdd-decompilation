package com.xunmeng.pinduoduo.web.base;

import com.xunmeng.pinduoduo.meepo.core.g.e;
import java.io.Serializable;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BroadcastRecord implements Serializable {
    private String action;
    private JSONObject payload;
    private long time;
    private String type;

    public BroadcastRecord(String str, String str2) {
        this(str, null, str2);
    }

    public String getFormatTime() {
        return e.a(this.time);
    }

    public BroadcastRecord(String str, JSONObject jSONObject, String str2) {
        this.action = str;
        this.payload = jSONObject;
        this.type = str2;
        this.time = System.currentTimeMillis();
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setPayload(JSONObject jSONObject) {
        this.payload = jSONObject;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getAction() {
        return this.action;
    }

    public JSONObject getPayload() {
        return this.payload;
    }

    public long getTime() {
        return this.time;
    }

    public String getType() {
        return this.type;
    }
}
