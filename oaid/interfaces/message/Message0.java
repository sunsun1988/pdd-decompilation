package com.xunmeng.pinduoduo.oaid.interfaces.message;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Message0 {
    public String name;
    public final JSONObject payload = new JSONObject();

    public void put(String str, Object obj) {
        try {
            this.payload.put(str, obj);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public Message0() {
    }

    public Message0(String str) {
        this.name = str;
    }
}
