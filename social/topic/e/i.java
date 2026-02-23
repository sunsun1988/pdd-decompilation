package com.xunmeng.pinduoduo.social.topic.e;

import org.json.JSONArray;

/* loaded from: classes6.dex */
public final /* synthetic */ class i implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    private final JSONArray c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.a b(JSONArray jSONArray) {
        return new i(jSONArray);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        this.c.put((String) obj);
    }

    private i(JSONArray jSONArray) {
        this.c = jSONArray;
    }
}
