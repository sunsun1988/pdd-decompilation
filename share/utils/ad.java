package com.xunmeng.pinduoduo.share.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ad {
    private static final String e = com.xunmeng.pinduoduo.aj.a.a().c();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        private Uri f;

        String a() {
            return e(this.f.getHost());
        }

        boolean b(String str) {
            return !TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.q.a(this.f, e(str)));
        }

        String c(String str) {
            return e(com.xunmeng.pinduoduo.aop_defensor.q.a(this.f, e(str)));
        }

        public String toString() {
            return e(this.f.toString());
        }

        b(String str) {
            this.f = com.xunmeng.pinduoduo.aop_defensor.r.a(str);
        }

        b d(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(this.f.toString());
                this.f = this.f.buildUpon().clearQuery().build();
                for (String str3 : a2.getQueryParameterNames()) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2.getQueryParameters(str3));
                    while (V.hasNext()) {
                        String str4 = (String) V.next();
                        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str3, str)) {
                            this.f = this.f.buildUpon().appendQueryParameter(str3, str4).build();
                        }
                    }
                }
                this.f = this.f.buildUpon().appendQueryParameter(str, str2).build();
            }
            return this;
        }

        String e(String str) {
            if (TextUtils.isEmpty(str)) {
                return com.pushsdk.a.d;
            }
            return str;
        }
    }

    public static String d(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074T6\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        try {
            String f = f(str, str2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074TE\u0005\u0007%s", "0", f);
            return f;
        } catch (Exception e2) {
            Logger.e("AppShare.ShareUrlUtils", e2);
            return str2;
        }
    }

    public static String b(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Sv\u0005\u0007%s", "0", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(Uri.parse(str).getHost())) {
                return str;
            }
            if (str.startsWith("/")) {
                return a() + str;
            }
            return a() + "/" + str;
        } catch (Exception e2) {
            Logger.e("AppShare.ShareUrlUtils", e2);
            return str;
        }
    }

    public static String c(String str, String str2, String str3, String str4) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074SY\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3, str4);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            str = new b(str).d("refer_share_id", str2).d("refer_share_uin", com.aimi.android.common.auth.b.N()).d("refer_share_channel", str3).d("refer_share_form", str4).toString();
        } catch (Exception e2) {
            Logger.e("AppShare.ShareUrlUtils", e2);
        }
        Logger.logI("AppShare.ShareUrlUtils", "newUrl=%s", "0", str);
        return str;
    }

    private static String f(String str, String str2) {
        b bVar = new b(str2);
        b bVar2 = new b(bVar.c("target_page"));
        a h = h(str);
        if (!bVar2.b("specialUrl") && !bVar2.b("src")) {
            if (!bVar2.b("jump_url") && !bVar2.b("launch_url")) {
                if (TextUtils.isEmpty(bVar.a()) && TextUtils.isEmpty(bVar2.a()) && bVar.b("target_page")) {
                    return bVar.d("target_page", bVar2.d("refer_share_id", h.f20775a).d("refer_share_uin", h.b).d("refer_share_channel", h.c).toString()).toString();
                }
                return bVar.d("refer_share_id", h.f20775a).d("refer_share_uin", h.b).d("refer_share_channel", h.c).toString();
            }
            if (bVar2.b("jump_url")) {
                b bVar3 = new b(bVar2.c("jump_url"));
                if (TextUtils.isEmpty(bVar3.a()) && bVar3.b("specialUrl")) {
                    if (bVar3.b("src")) {
                        bVar3.d("src", new b(bVar3.c("src")).d("refer_share_id", h.f20775a).d("refer_share_uin", h.b).d("refer_share_channel", h.c).toString());
                    } else {
                        bVar3.d("src", g(str));
                    }
                    bVar2.d("jump_url", bVar3.toString());
                }
            }
            if (!bVar2.b("launch_url")) {
                bVar2.d("launch_url", str);
            } else {
                bVar2.d("launch_url", new b(bVar2.c("launch_url")).d("refer_share_id", h.f20775a).d("refer_share_uin", h.b).d("refer_share_channel", h.c).toString());
            }
            return bVar.d("target_page", bVar2.toString()).toString();
        }
        if (bVar2.b("src")) {
            bVar2.d("src", new b(bVar2.c("src")).d("refer_share_id", h.f20775a).d("refer_share_uin", h.b).d("refer_share_channel", h.c).toString());
        } else {
            bVar2.d("src", g(str));
        }
        return bVar.d("target_page", bVar2.toString()).toString();
    }

    private static a h(String str) {
        b bVar = new b(str);
        a aVar = new a();
        aVar.f20775a = bVar.c("refer_share_id");
        aVar.b = bVar.c("refer_share_uin");
        aVar.c = bVar.c("refer_share_channel");
        return aVar;
    }

    public static String a() {
        String y;
        if (NewAppConfig.c()) {
            y = com.xunmeng.pinduoduo.apollo.a.l().y("test.https_host_htj", com.pushsdk.a.d);
        } else if (NewAppConfig.d()) {
            y = com.xunmeng.pinduoduo.apollo.a.l().y("test.https_host_staging", "https://mobile.yangkeduo.com");
        } else {
            y = com.xunmeng.pinduoduo.apollo.a.l().y("test.https_host", "https://mobile.yangkeduo.com");
        }
        if (TextUtils.isEmpty(y)) {
            y = e;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Su\u0005\u0007%s", "0", y);
        return y;
    }

    private static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str.replace("http://", "https://");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f20775a;
        String b;
        String c;

        private a() {
        }
    }
}
