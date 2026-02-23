package com.xunmeng.pinduoduo.m;

import com.xunmeng.core.log.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private JSONObject g = new JSONObject();

    public a a(String str, String str2) {
        try {
            this.g.put(str, str2);
        } catch (JSONException e) {
            Logger.e("JSONObjectBuilder", e);
        }
        return this;
    }

    public a b(String str, boolean z) {
        try {
            this.g.put(str, z);
        } catch (JSONException e) {
            Logger.e("JSONObjectBuilder", e);
        }
        return this;
    }

    public a c(String str, int i) {
        try {
            this.g.put(str, i);
        } catch (JSONException e) {
            Logger.e("JSONObjectBuilder", e);
        }
        return this;
    }

    public a d(String str, long j) {
        try {
            this.g.put(str, j);
        } catch (JSONException e) {
            Logger.e("JSONObjectBuilder", e);
        }
        return this;
    }

    public a e(String str, Object obj) {
        try {
            this.g.put(str, obj);
        } catch (JSONException e) {
            Logger.e("JSONObjectBuilder", e);
        }
        return this;
    }

    public JSONObject f() {
        return this.g;
    }
}
