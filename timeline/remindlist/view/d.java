package com.xunmeng.pinduoduo.timeline.remindlist.view;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class d implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    private final JSONArray c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.a b(JSONArray jSONArray) {
        return new d(jSONArray);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        this.c.put((JSONObject) obj);
    }

    private d(JSONArray jSONArray) {
        this.c = jSONArray;
    }
}
