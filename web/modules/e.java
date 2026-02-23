package com.xunmeng.pinduoduo.web.modules;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.k;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    private static volatile e c;
    private List<String> d;

    public static e a() {
        if (c == null) {
            synchronized (e.class) {
                if (c == null) {
                    c = new e();
                }
            }
        }
        return c;
    }

    private e() {
        e();
    }

    private void e() {
        try {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("uno.manual_buried_point_report_config", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(y)) {
                this.d = new ArrayList();
                JSONArray c2 = k.c(y);
                if (c2 != null) {
                    for (int i = 0; i < c2.length(); i++) {
                        this.d.add(c2.optString(i));
                    }
                }
            }
        } catch (JSONException e) {
            PLog.e("Uno.MonicaKey", "exception:", e);
        }
    }

    public List<String> b() {
        return this.d;
    }
}
