package com.xunmeng.pinduoduo.user_agent;

import android.os.Build;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private CopyOnWriteArrayList<a> i;
    private CopyOnWriteArrayList<a> j;
    private CopyOnWriteArrayList<a> k;
    private CopyOnWriteArrayList<b> l;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        @SerializedName(com.pushsdk.a.c)

        /* renamed from: a  reason: collision with root package name */
        String f25163a;
        @SerializedName("model")
        String b;
        @SerializedName("id")
        String c;
        @SerializedName("display")
        String d;
        @SerializedName("fingerprint")
        String e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {
        @SerializedName(com.pushsdk.a.c)

        /* renamed from: a  reason: collision with root package name */
        String f25164a;
        @SerializedName("model")
        String b;
        @SerializedName("id")
        String c;
        @SerializedName("display")
        String d;
        @SerializedName("fingerprint")
        String e;
        @SerializedName("special_webview_ua")
        String f;
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final d f25165a = new d();
    }

    public boolean e() {
        CopyOnWriteArrayList<a> copyOnWriteArrayList;
        try {
            copyOnWriteArrayList = this.i;
        } catch (Exception e) {
            PLog.e("PDDUserAgentConfig", "fakeWebViewUaNeedWithWv e:%s", e);
            com.xunmeng.core.track.api.b d = ITracker.error().e(30530).d(110);
            d.f("fakeWebViewUaNeedWithWv exeption:" + e).l();
        }
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<a> it = this.i.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (m(next.f25163a, next.b, next.c, next.d, next.e)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075x5\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Build.VERSION.RELEASE, Build.MODEL, Build.ID);
                    return false;
                }
            }
            return true;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00075wD\u0005\u0007%s", "0", this.i);
        return true;
    }

    public boolean f() {
        CopyOnWriteArrayList<a> copyOnWriteArrayList;
        try {
            copyOnWriteArrayList = this.j;
        } catch (Exception e) {
            PLog.e("PDDUserAgentConfig", "hitUseCustomUaDeviceBlackList e:%s", e);
            com.xunmeng.core.track.api.b d = ITracker.error().e(30530).d(111);
            d.f("hitUseCustomUaDeviceBlackList exeption:" + e).l();
        }
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<a> it = this.j.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (m(next.f25163a, next.b, next.c, next.d, next.e)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075xf\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Build.VERSION.RELEASE, Build.MODEL, Build.ID);
                    return true;
                }
            }
            return false;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00075xe\u0005\u0007%s", "0", this.j);
        return false;
    }

    public String g() {
        CopyOnWriteArrayList<b> copyOnWriteArrayList;
        try {
            copyOnWriteArrayList = this.l;
        } catch (Exception e) {
            PLog.e("PDDUserAgentConfig", "getSpecialFakeWebViewUaFromConfig e:%s", e);
            com.xunmeng.core.track.api.b d = ITracker.error().e(30530).d(115);
            d.f("getSpecialFakeWebViewUaFromConfig exeption:" + e).l();
        }
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<b> it = this.l.iterator();
            while (it.hasNext()) {
                b next = it.next();
                if (m(next.f25164a, next.b, next.c, next.d, next.e)) {
                    return next.f;
                }
            }
            return null;
        }
        return null;
    }

    public boolean h() {
        CopyOnWriteArrayList<a> copyOnWriteArrayList;
        try {
            copyOnWriteArrayList = this.k;
        } catch (Exception e) {
            PLog.e("PDDUserAgentConfig", "hitSkipUnknownModelDeviceWhiteList e:%s", e);
            com.xunmeng.core.track.api.b d = ITracker.error().e(30530).d(111);
            d.f("hitSkipUnknownModelDeviceWhiteList exeption:" + e).l();
        }
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<a> it = this.k.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (m(next.f25163a, next.b, next.c, next.d, next.e)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075xE\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Build.VERSION.RELEASE, Build.MODEL, Build.ID);
                    return true;
                }
            }
            return false;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00075xD\u0005\u0007%s", "0", this.k);
        return false;
    }

    public void a(String str) {
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075uJ\u0005\u0007%s", "0", str);
            if (!TextUtils.isEmpty(str)) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) new Gson().fromJson(str, new TypeToken<CopyOnWriteArrayList<a>>() { // from class: com.xunmeng.pinduoduo.user_agent.PDDUserAgentConfig$5
                }.getType());
                if (copyOnWriteArrayList != null) {
                    this.i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
                } else {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075uS", "0");
                }
            }
        } catch (Exception e) {
            PLog.e("PDDUserAgentConfig", "updateWithWvDeviceBlackList e:%s", e);
            com.xunmeng.core.track.api.b d = ITracker.error().e(30530).d(112);
            d.f("updateWithWvDeviceBlackList exeption:" + e).l();
        }
    }

    public void b(String str) {
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075vj\u0005\u0007%s", "0", str);
            if (!TextUtils.isEmpty(str)) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) new Gson().fromJson(str, new TypeToken<CopyOnWriteArrayList<a>>() { // from class: com.xunmeng.pinduoduo.user_agent.PDDUserAgentConfig$6
                }.getType());
                if (copyOnWriteArrayList != null) {
                    this.j = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
                } else {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075vu", "0");
                }
            }
        } catch (Exception e) {
            PLog.e("PDDUserAgentConfig", "updateUseCustomUaDeviceBlackList e:%s", e);
            com.xunmeng.core.track.api.b d = ITracker.error().e(30530).d(113);
            d.f("updateUseCustomUaDeviceBlackList exeption:" + e).l();
        }
    }

    public void c(String str) {
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075vS\u0005\u0007%s", "0", str);
            if (!TextUtils.isEmpty(str)) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) new Gson().fromJson(str, new TypeToken<CopyOnWriteArrayList<b>>() { // from class: com.xunmeng.pinduoduo.user_agent.PDDUserAgentConfig$7
                }.getType());
                if (copyOnWriteArrayList != null) {
                    this.l = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
                } else {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075vT", "0");
                }
            }
        } catch (Exception e) {
            PLog.e("PDDUserAgentConfig", "updateSpecialFakeWebViewUaList e:%s", e);
            com.xunmeng.core.track.api.b d = ITracker.error().e(30530).d(Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS);
            d.f("updateSpecialFakeWebViewUaList exeption:" + e).l();
        }
    }

    public void d(String str) {
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075w0\u0005\u0007%s", "0", str);
            if (!TextUtils.isEmpty(str)) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) new Gson().fromJson(str, new TypeToken<CopyOnWriteArrayList<a>>() { // from class: com.xunmeng.pinduoduo.user_agent.PDDUserAgentConfig$8
                }.getType());
                if (copyOnWriteArrayList != null) {
                    this.k = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
                } else {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075wu", "0");
                }
            }
        } catch (Exception e) {
            PLog.e("PDDUserAgentConfig", "updateSkipUnknownModelDeviceWhiteList e:%s", e);
            com.xunmeng.core.track.api.b d = ITracker.error().e(30530).d(118);
            d.f("updateSkipUnknownModelDeviceWhiteList exeption:" + e).l();
        }
    }

    private d() {
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("Network.wv_device_black_list", "[]");
        String y2 = com.xunmeng.pinduoduo.apollo.a.l().y("Network.use_custom_ua_device_black_list", "[]");
        String y3 = com.xunmeng.pinduoduo.apollo.a.l().y("Network.special_webview_ua_list", "[]");
        String y4 = com.xunmeng.pinduoduo.apollo.a.l().y("Network.skip_unknown_model_device_white_list", "[]");
        a(y);
        b(y2);
        c(y3);
        d(y4);
        com.xunmeng.pinduoduo.apollo.a.l().w("Network.wv_device_black_list", new com.xunmeng.pinduoduo.apollo.g.f() { // from class: com.xunmeng.pinduoduo.user_agent.d.1
            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "Network.wv_device_black_list")) {
                    d.this.a(str3);
                }
            }
        });
        com.xunmeng.pinduoduo.apollo.a.l().w("Network.use_custom_ua_device_black_list", new com.xunmeng.pinduoduo.apollo.g.f() { // from class: com.xunmeng.pinduoduo.user_agent.d.2
            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "Network.use_custom_ua_device_black_list")) {
                    d.this.b(str3);
                }
            }
        });
        com.xunmeng.pinduoduo.apollo.a.l().w("Network.special_webview_ua_list", new com.xunmeng.pinduoduo.apollo.g.f() { // from class: com.xunmeng.pinduoduo.user_agent.d.3
            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "Network.special_webview_ua_list")) {
                    d.this.c(str3);
                }
            }
        });
        com.xunmeng.pinduoduo.apollo.a.l().w("Network.skip_unknown_model_device_white_list", new com.xunmeng.pinduoduo.apollo.g.f() { // from class: com.xunmeng.pinduoduo.user_agent.d.4
            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "Network.skip_unknown_model_device_white_list")) {
                    d.this.d(str3);
                }
            }
        });
    }

    private boolean m(String str, String str2, String str3, String str4, String str5) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
            if (!TextUtils.equals(Build.VERSION.RELEASE, str) && !TextUtils.equals("*", str)) {
                return false;
            }
            if (!TextUtils.equals(Build.MODEL, str2) && !TextUtils.equals("*", str2)) {
                return false;
            }
            if (!TextUtils.equals(Build.ID, str3) && !TextUtils.equals("*", str3)) {
                return false;
            }
            if (!TextUtils.equals(Build.DISPLAY, str4) && !TextUtils.equals("*", str4)) {
                return false;
            }
            if (TextUtils.equals(Build.FINGERPRINT, str5) || TextUtils.equals("*", str5)) {
                return true;
            }
            return false;
        }
        PLog.logW(com.pushsdk.a.d, "\u0005\u00075xP\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3, str4, str5);
        return false;
    }
}
