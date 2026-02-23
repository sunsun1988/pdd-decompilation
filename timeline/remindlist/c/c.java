package com.xunmeng.pinduoduo.timeline.remindlist.c;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class c implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    private final JSONArray c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.a b(JSONArray jSONArray) {
        return new c(jSONArray);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        this.c.put((JSONObject) obj);
    }

    private c(JSONArray jSONArray) {
        this.c = jSONArray;
    }
}
