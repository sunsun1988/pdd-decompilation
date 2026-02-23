package com.xunmeng.pinduoduo.web_url_handler;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {
    private ConcurrentLinkedQueue<String> d;
    private ConcurrentLinkedQueue<String> e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final f f26167a = new f();
    }

    private synchronized void f(String str) {
        try {
            this.d.clear();
            this.e.clear();
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("full_match");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    this.e.add(optJSONArray.optString(i));
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("suffix");
            if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    this.d.add(optJSONArray2.optString(i2));
                }
            }
        } catch (Throwable th) {
            Logger.e("Uno.WebValidHostHandler", "initConfig", th);
        }
    }

    private boolean g(String str) {
        return this.e.contains(str);
    }

    private boolean h(String str) {
        Iterator<String> it = this.d.iterator();
        while (it.hasNext()) {
            if (str.endsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, String str2, String str3) {
        if (TextUtils.equals(str, "web.valid_host_regex_list")) {
            f(str3);
        }
    }

    private f() {
        this.d = new ConcurrentLinkedQueue<>();
        this.e = new ConcurrentLinkedQueue<>();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000769W", "0");
        com.xunmeng.pinduoduo.apollo.a.l().w("web.valid_host_regex_list", new com.xunmeng.pinduoduo.apollo.g.f(this) { // from class: com.xunmeng.pinduoduo.web_url_handler.g

            /* renamed from: a  reason: collision with root package name */
            private final f f26168a;

            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                this.f26168a.c(str, str2, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26168a = this;
            }
        });
        f(com.xunmeng.pinduoduo.apollo.a.l().y("web.valid_host_regex_list", "{\n    \"suffix\": [\n        \".pinduoduo.net\",\n        \".pinduoduo.com\",\n        \".yangkeduo.com\"\n    ],\n    \"full_match\": [\n        \"m.pinduoduo.net\",\n        \"mobile.yangkeduo.com\",\n        \"yangkeduo.com\"\n    ]\n}"));
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (g(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076as\u0005\u0007%s", "0", str);
            return true;
        } else if (h(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076at\u0005\u0007%s", "0", str);
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076au\u0005\u0007%s", "0", str);
            return false;
        }
    }

    public static f a() {
        return a.f26167a;
    }
}
