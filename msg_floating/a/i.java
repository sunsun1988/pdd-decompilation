package com.xunmeng.pinduoduo.msg_floating.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.market_ad_forward.UnifiedJumpTrackData;
import com.xunmeng.pinduoduo.msg_floating.data.TransferData;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    private static final List<String> k = Arrays.asList("pdd_transfer_red_packet_receive");

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f18186a = Arrays.asList("com.xunmeng.pinduoduo.ACTION_CS_DISPATCH_ACTIVITY", "com.xunmeng.pinduoduo.ACTION_CS_DISPATCH_TITAN_ACTIVITY");

    public static void e(final String str) {
        com.xunmeng.pinduoduo.msg_base_resource.util.g.d("LFS#trackJump", new Runnable(str) { // from class: com.xunmeng.pinduoduo.msg_floating.a.k

            /* renamed from: a  reason: collision with root package name */
            private final String f18188a;

            @Override // java.lang.Runnable
            public void run() {
                i.f(this.f18188a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18188a = str;
            }
        });
    }

    public static void g(final String str, final UnifiedJumpTrackData unifiedJumpTrackData) {
        com.xunmeng.pinduoduo.msg_base_resource.util.g.d("LFS#CSUnifiedJumpTrack", new Runnable(str, unifiedJumpTrackData) { // from class: com.xunmeng.pinduoduo.msg_floating.a.l

            /* renamed from: a  reason: collision with root package name */
            private final String f18189a;
            private final UnifiedJumpTrackData b;

            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.market_ad_forward.e.c(this.f18189a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18189a = str;
                this.b = unifiedJumpTrackData;
            }
        });
    }

    private static TransferData m(String str) {
        TransferData transferData = new TransferData();
        transferData.setUrl(str);
        if (str.contains("pdd_transfer_red_packet_receive")) {
            transferData.setTransferType("pdd_transfer_red_packet_receive");
        } else if (b(str)) {
            transferData.setTransferType("pdd_lego");
        }
        return transferData;
    }

    private static long p(Activity activity, Bundle bundle) {
        if (activity == null) {
            return 0L;
        }
        if (bundle != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745U", "0");
            return 0L;
        }
        Intent intent = activity.getIntent();
        if (intent == null) {
            return 0L;
        }
        long c = com.xunmeng.pinduoduo.aop_defensor.j.c(intent, "click_timestamp", 0L);
        if (c > 0) {
            long currentTimeMillis = System.currentTimeMillis() - c;
            Logger.logI("LFS.TransFragUtil", "launch cost: " + currentTimeMillis, "0");
            return currentTimeMillis;
        }
        return 0L;
    }

    public static boolean b(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("lego_type=v8")) {
            return true;
        }
        return false;
    }

    public static void c(String str, String str2, Context context, Intent intent, String str3, String str4, String str5) {
        TransferData s = com.xunmeng.pinduoduo.msg_floating.data.a.s();
        if (s != null && q(s)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743z", "0");
            return;
        }
        TransferData m = m(str);
        if (m != null) {
            m.setStartType(str2);
            m.setStartSuccess(false);
            m.setTimestamp(System.currentTimeMillis());
            m.setIprId(str5);
            m.setResourceType(str4);
            com.xunmeng.pinduoduo.msg_floating.data.a.r(m);
            if (com.xunmeng.pinduoduo.msg_floating.biz.c.q()) {
                n(context, intent, str3, str);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000743D", "0");
            }
        }
    }

    public static void d(Activity activity, Bundle bundle) {
        TransferData s = com.xunmeng.pinduoduo.msg_floating.data.a.s();
        if (s != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745e", "0");
            s.setStartSuccess(true);
            com.xunmeng.pinduoduo.msg_base_resource.util.h.a(s.getStartType(), s.getIprId(), GalerieService.APPID_OTHERS, s.getResourceType(), p(activity, bundle));
            com.xunmeng.pinduoduo.msg_floating.data.a.r(s);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745T", "0");
    }

    public static void f(String str) {
        String b;
        if (!com.xunmeng.pinduoduo.msg_floating.biz.c.u()) {
            return;
        }
        TransferData s = com.xunmeng.pinduoduo.msg_floating.data.a.s();
        if (s == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745Z", "0");
            return;
        }
        String url = s.getUrl();
        String startType = s.getStartType();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", str);
        if (TextUtils.isEmpty(url)) {
            b = com.pushsdk.a.d;
        } else {
            b = com.xunmeng.pinduoduo.aop_defensor.i.b(url, 0, url.indexOf("?"));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url_path", b);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "start_type", startType);
        HashMap hashMap2 = new HashMap();
        long b2 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(com.xunmeng.pinduoduo.msg_base_resource.util.d.g(url, "_cs_click_ts"));
        long j = 0;
        if (b2 > 0) {
            j = SystemClock.elapsedRealtime() - b2;
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, str + "_cost", Long.valueOf(j));
        }
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "page_url", url);
        ITracker.PMMReport().customReport(new c.a().q(70055L).l(hashMap).n(hashMap3).o(hashMap2).v());
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746x\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, startType, Long.valueOf(j));
    }

    private static boolean l(Intent intent, String str) {
        if (!com.xunmeng.pinduoduo.msg_floating.biz.c.v()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743E", "0");
            return false;
        }
        if (f18186a.contains(intent.getAction())) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
        while (V.hasNext()) {
            if (str.contains((String) V.next())) {
                return false;
            }
        }
        return true;
    }

    private static void n(final Context context, final Intent intent, final String str, String str2) {
        if (l(intent, str2)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000744o", "0");
            return;
        }
        int G = com.xunmeng.pinduoduo.msg_floating.biz.c.G();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000744t\u0005\u0007%d", "0", Integer.valueOf(G));
        com.xunmeng.pinduoduo.msg_base_resource.util.g.e("LFS#check_retry", new Runnable(context, intent, str) { // from class: com.xunmeng.pinduoduo.msg_floating.a.j

            /* renamed from: a  reason: collision with root package name */
            private final Context f18187a;
            private final Intent b;
            private final String c;

            @Override // java.lang.Runnable
            public void run() {
                i.o(this.f18187a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18187a = context;
                this.b = intent;
                this.c = str;
            }
        }, G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(Context context, Intent intent, String str) {
        TransferData s = com.xunmeng.pinduoduo.msg_floating.data.a.s();
        if (s == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007450", "0");
        } else if (Boolean.TRUE.equals(s.getStartSuccess())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007451", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007452", "0");
            s.setStartType("1");
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007453\u0005\u0007%s", "0", "1");
            com.xunmeng.pinduoduo.msg_floating.data.a.r(s);
            com.xunmeng.pinduoduo.msg_base_resource.util.d.e(context, intent, str, "forward_biz_a");
            com.xunmeng.pinduoduo.msg_base_resource.util.h.b("1", s.getIprId(), GalerieService.APPID_C, s.getResourceType());
            f("retry");
        }
    }

    private static boolean q(TransferData transferData) {
        if (System.currentTimeMillis() - transferData.getTimestamp() < 1000) {
            return true;
        }
        return false;
    }
}
