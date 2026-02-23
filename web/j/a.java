package com.xunmeng.pinduoduo.web.j;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f25981a = new a();
    private List<String> e = new ArrayList();

    public void d(JSONObject jSONObject, Page page) {
        if (jSONObject == null) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00075Sv", "0");
        } else if (!com.xunmeng.pinduoduo.apollo.a.l().s("sampling_uno_h5_tracker_intercept_report_4720", true)) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00075Sw", "0");
        } else {
            String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL, null);
            if (TextUtils.isEmpty(optString)) {
                PLog.logD(com.pushsdk.a.d, "\u0005\u00075Sl", "0");
            } else if (jSONObject.optBoolean("reported", false)) {
                PLog.logD(com.pushsdk.a.d, "\u0005\u00075SY", "0");
            } else {
                String optString2 = jSONObject.optString("form", "1");
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "track_url", optString);
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "form", optString2);
                if (page != null) {
                    com.xunmeng.pinduoduo.common.track.a.a().e(30503).d(1).c(page.m()).i(page.o()).g(hashMap).f("h5 tracker mode is error!").l();
                } else {
                    com.xunmeng.pinduoduo.common.track.a.a().e(30503).d(1).g(hashMap).f("h5 tracker mode is error!").l();
                }
            }
        }
    }

    private a() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.uno_h5_log_urls", null);
        if (!TextUtils.isEmpty(y)) {
            for (String str : com.xunmeng.pinduoduo.aop_defensor.l.k(y, ",")) {
                this.e.add(com.xunmeng.pinduoduo.aop_defensor.l.l(str));
            }
            return;
        }
        this.e.add("th.yangkeduo.com/t.gif");
        this.e.add("tp.yangkeduo.com/p.gif");
        this.e.add("ta.yangkeduo.com/t.gif");
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00075Sl", "0");
            return false;
        }
        Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(str);
        return this.e.contains(a2.getHost() + a2.getPath());
    }

    public boolean c() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_uno_h5_network_intercept_tracker_4720", false);
    }
}
