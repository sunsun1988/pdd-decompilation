package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n {
    private int d;
    private String e;

    public Map<String, Integer> c() {
        String f = f(this.e);
        Map<String, Integer> hashMap = new HashMap<>(1);
        if (!TextUtils.isEmpty(f)) {
            hashMap = (Map) com.xunmeng.pinduoduo.chat.api.foundation.f.b(f, new TypeToken<Map<String, Integer>>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.RemoteRetryLocalNode$1
            }.getType());
        }
        if (hashMap == null) {
            return new HashMap(1);
        }
        return hashMap;
    }

    public n(int i, String str) {
        this.d = i;
        this.e = str;
    }

    private String f(String str) {
        return com.xunmeng.pinduoduo.chat.sync.b.b.y().b(str);
    }

    private void g(String str, String str2) {
        com.xunmeng.pinduoduo.chat.sync.b.b.y().putString(str, str2);
    }

    public void a(String str) {
        Map<String, Integer> c = c();
        if (!c.containsKey(str)) {
            return;
        }
        c.remove(str);
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("RemoteRetryLocalNode", "removeFromLocal  str %s ", str);
        g(this.e, com.xunmeng.pinduoduo.chat.api.foundation.f.e(c));
    }

    public void b(String str) {
        Map<String, Integer> c = c();
        if (c.containsKey(str)) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(c, str));
            int i = this.d;
            if (b == i) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("RemoteRetryLocalNode", " saveToLocal mRetryCount %s hit  str %s ", Integer.valueOf(i), str);
                c.remove(str);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.I(c, str, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(c, str)) + 1));
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(c, str, 1);
        }
        g(this.e, com.xunmeng.pinduoduo.chat.api.foundation.f.e(c));
    }
}
