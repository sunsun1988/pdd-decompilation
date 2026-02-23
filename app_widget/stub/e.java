package com.xunmeng.pinduoduo.app_widget.stub;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_widget.BaseWidgetProvider;
import com.xunmeng.pinduoduo.app_widget.stub.WidgetStubs;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class e {
    private static final Map<String, StubInfo> h;

    static {
        Class<?> cls;
        HashMap hashMap = new HashMap();
        h = hashMap;
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.1_1_1", new StubInfo(1, 1, WidgetStubs.StubWidgetOneXOne1.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.1_1_2", new StubInfo(1, 1, WidgetStubs.StubWidgetOneXOne2.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.1_1_3", new StubInfo(1, 1, WidgetStubs.StubWidgetOneXOne3.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.4_1_1", new StubInfo(4, 1, WidgetStubs.StubWidgetFourXOne1.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.4_1_2", new StubInfo(4, 1, WidgetStubs.StubWidgetFourXOne2.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.4_1_3", new StubInfo(4, 1, WidgetStubs.StubWidgetFourXOne3.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.4_1_special", new StubInfo(4, 1, WidgetStubs.StubWidgetFourXOneSpecial.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.4_1_4", new StubInfo(4, 1, WidgetStubs.StubWidgetFourXOne4.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.4_1_5", new StubInfo(4, 1, WidgetStubs.StubWidgetFourXOne5.class));
        l.I(hashMap, "com.xunmeng.pinduoduo.stub.2_1_1", new StubInfo(2, 1, WidgetStubs.StubWidgetTwoXOne1.class));
        Class<?> cls2 = null;
        try {
            cls = Class.forName("com.xunmeng.pinduoduo.market_widget.express.ExpressNewsWidgetProvider");
        } catch (Throwable th) {
            Logger.w("StubWidgetMap", th);
            cls = null;
        }
        l.I(h, "com.xunmeng.pinduoduo.dd_express_news", new StubInfo(4, 1, cls));
        try {
            cls2 = Class.forName("com.xunmeng.pinduoduo.market_widget.universal.UniversalMiniScrollProvider");
        } catch (Throwable th2) {
            Logger.w("StubWidgetMap", th2);
        }
        l.I(h, "com.xunmeng.pinduoduo.dd_universal_mini", new StubInfo(1, 1, cls2));
    }

    public static Set<String> b() {
        return h.keySet();
    }

    public static Collection<StubInfo> c() {
        return h.values();
    }

    public static boolean d(String str) {
        return h.containsKey(str);
    }

    public static boolean e(BaseWidgetProvider baseWidgetProvider) {
        if (baseWidgetProvider == null) {
            return false;
        }
        return !TextUtils.isEmpty(f(baseWidgetProvider.getClass()));
    }

    public static String f(Class cls) {
        if (cls == null) {
            return com.pushsdk.a.d;
        }
        for (Map.Entry<String, StubInfo> entry : h.entrySet()) {
            if (cls == entry.getValue().getClz()) {
                return entry.getKey();
            }
        }
        return com.pushsdk.a.d;
    }

    public static Class a(String str) {
        StubInfo g = g(str);
        if (g == null) {
            return null;
        }
        return g.getClz();
    }

    public static StubInfo g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (StubInfo) l.h(h, str);
    }
}
