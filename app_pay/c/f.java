package com.xunmeng.pinduoduo.app_pay.c;

import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static volatile f d;
    private List<String> e = new LinkedList();

    public static f a() {
        if (d == null) {
            synchronized (f.class) {
                if (d == null) {
                    d = new f();
                }
            }
        }
        return d;
    }

    private void f(String str) {
        this.e.clear();
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("activityList");
            if (optJSONArray == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072dh", "0");
                return;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                String optString = optJSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    this.e.add(optString);
                }
            }
        } catch (Throwable th) {
            Logger.w("PaySdkConfig", th);
        }
    }

    public boolean c(String str) {
        return this.e.contains(str);
    }

    private f() {
        b();
        Configuration.getInstance().registerListener("pay.pay1StubClass", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.app_pay.c.f.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                f.this.b();
            }
        });
    }

    public void b() {
        f(Configuration.getInstance().getConfiguration("pay.pay1StubClass", "{\n\t\"activityList\": [\"com.alipay.android.msp.ui.views.MspContainerActivity\"]\n}"));
    }
}
