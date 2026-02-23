package com.xunmeng.pinduoduo.adapter_sdk.message;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotMessage0 {
    private Message0 message0;

    public String getName() {
        return this.message0.name;
    }

    public JSONObject getPayload() {
        return this.message0.payload;
    }

    public void put(String str, Object obj) {
        try {
            this.message0.payload.put(str, obj);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void setName(String str) {
        this.message0.name = str;
    }

    public void setPayload(JSONObject jSONObject) {
        this.message0.payload = jSONObject;
    }

    public BotMessage0() {
        this.message0 = new Message0();
    }

    public BotMessage0(String str) {
        Message0 message0 = new Message0();
        this.message0 = message0;
        message0.name = str;
    }

    public BotMessage0(String str, JSONObject jSONObject) {
        Message0 message0 = new Message0();
        this.message0 = message0;
        message0.name = str;
        this.message0.payload = jSONObject;
    }

    public Message0 getOriginMessage0() {
        return this.message0;
    }
}
