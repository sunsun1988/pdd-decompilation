package com.xunmeng.pinduoduo.timeline.remindlist.presenter;

import org.json.JSONArray;

/* loaded from: classes6.dex */
public final /* synthetic */ class a implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    private final JSONArray c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.a b(JSONArray jSONArray) {
        return new a(jSONArray);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        this.c.put((String) obj);
    }

    private a(JSONArray jSONArray) {
        this.c = jSONArray;
    }
}
