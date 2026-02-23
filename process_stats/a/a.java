package com.xunmeng.pinduoduo.process_stats.a;

import com.xunmeng.core.log.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f19576a;
    public final long b;

    public static a c(JSONObject jSONObject) {
        try {
            return new a(jSONObject.getString("name"), jSONObject.getLong("count"));
        } catch (JSONException unused) {
            Logger.logE("PowerIpc.Counter", "wrong json: " + jSONObject, "0");
            return null;
        }
    }

    public String toString() {
        return "{name='" + this.f19576a + "', count=" + this.b + '}';
    }

    public a(String str, long j) {
        this.f19576a = str;
        this.b = j;
    }
}
