package com.xunmeng.pinduoduo.web.prerender;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import com.xunmeng.pinduoduo.web.prerender.config.PreRenderConfigCenter;
import com.xunmeng.pinduoduo.web.prerender.config.PreRenderPageConfig;
import com.xunmeng.pinduoduo.web.prerender.config.PreRenderTemplateControl;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PreRenderUtil {
    private static final int H = W();
    private static long I = 0;
    private static final boolean J = com.xunmeng.pinduoduo.apollo.a.l().s("ab_pre_render_intercept_4720", true);
    private static final String K;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26088a;
    public static final Pair<Boolean, String> b;
    public static final boolean c;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class ConfigUpdate implements Serializable {
        public int groupId;
        public int updateDuration;
        public int uploadTimeGap;
        public int versionChangeId;

        public String toString() {
            return "ConfigUpdate{versionChangeId=" + this.versionChangeId + ", updateDuration=" + this.updateDuration + ", uploadTimeGap=" + this.uploadTimeGap + ", groupId=" + this.groupId + '}';
        }

        ConfigUpdate() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b();

        void c();
    }

    public static String A(Bundle bundle) {
        Map map;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bundle}, null, f26088a, true, 18864);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (!bundle.containsKey(BaseFragment.EXTRA_KEY_REFERER) || (map = (Map) bundle.getSerializable(BaseFragment.EXTRA_KEY_REFERER)) == null) {
            return null;
        }
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "page_sn");
    }

    public static boolean B(Page page) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{page}, null, f26088a, true, 18865);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_pre_render_update_ui_4890", false)) {
            return com.xunmeng.pinduoduo.web.prerender.a.e(page.l(), "pre_render_ready_show") && com.xunmeng.pinduoduo.web.prerender.a.e(page.l(), "pre_render_show");
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076a1", "0");
        return false;
    }

    private static boolean L() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f26088a, true, 18765);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return (com.xunmeng.pinduoduo.fastjs.utils.j.a() && mecox.c.a.d()) ? false : true;
    }

    private static Map<String, String> N(String str, String str2, int i, String str3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2, new Integer(i), str3}, null, f26088a, true, 18771);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "template_url", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "refer_page_sn", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "status", String.valueOf(i));
        if (TextUtils.isEmpty(str3)) {
            str3 = "null";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "hit_url", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "core_name", com.xunmeng.pinduoduo.bc.b.a().b().getCurrentCoreName());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sdk_int", String.valueOf(Build.VERSION.SDK_INT));
        return hashMap;
    }

    private static Map<String, String> O(PreRenderBean preRenderBean, int i) {
        String str;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{preRenderBean, new Integer(i)}, null, f26088a, true, 18773);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        if (preRenderBean == null) {
            return null;
        }
        PreRenderPageConfig pageConfig = preRenderBean.getPageConfig();
        if (pageConfig != null) {
            str = pageConfig.preRenderUrl;
        } else {
            str = com.pushsdk.a.d;
        }
        return N(str, preRenderBean.getHostPageSn(), i, preRenderBean.getHitUrl());
    }

    private static Map<String, String> P() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f26088a, true, 18775);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        Map<String, String> a2 = com.xunmeng.pinduoduo.web.modules.f.b().a();
        if (a2.isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : a2.entrySet()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mc_key_" + entry.getKey(), entry.getValue());
        }
        return hashMap;
    }

    private static boolean R(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, null, f26088a, true, 18783);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return PreRenderTemplateControl.c(str) && PreRenderConfigCenter.e(str);
    }

    private static void S(final Page page) {
        if (com.android.efix.d.c(new Object[]{page}, null, f26088a, true, 18791).f1422a) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postDelayed("Uno#uploadPreRenderPerformanceInfo", new Runnable(page) { // from class: com.xunmeng.pinduoduo.web.prerender.d

            /* renamed from: a  reason: collision with root package name */
            private final Page f26097a;

            @Override // java.lang.Runnable
            public void run() {
                PreRenderUtil.E(this.f26097a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26097a = page;
            }
        }, 2000L);
    }

    private static Map<String, Float> T(Map<String, Long> map) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{map}, null, f26088a, true, 18804);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        HashMap hashMap = new HashMap();
        if (map == null) {
            return hashMap;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            long j = Long.MAX_VALUE;
            for (Long l : map.values()) {
                if (U(l) > 0) {
                    j = Math.min(U(l), j);
                }
            }
            if (j != Long.MAX_VALUE) {
                for (Map.Entry<String, Long> entry : map.entrySet()) {
                    if (U(entry.getValue()) > 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), Float.valueOf((float) (U(entry.getValue()) - j)));
                    } else if (U(entry.getValue()) == 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), Float.valueOf((float) U(entry.getValue())));
                    }
                }
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000766u", "0");
            }
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000766v", "0");
        }
        return hashMap;
    }

    private static long U(Long l) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{l}, null, f26088a, true, 18811);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        if (l != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.c(l);
        }
        return 0L;
    }

    private static boolean V(String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2}, null, f26088a, true, 18861);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        if (matcher == null || !matcher.matches()) {
            return false;
        }
        return true;
    }

    private static int W() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f26088a, true, 18862);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        try {
            return Integer.parseInt(com.xunmeng.pinduoduo.apollo.a.l().y("pre_render.cmtv_group_id", "10091"));
        } catch (Throwable unused) {
            return 10091;
        }
    }

    private static long X(Map<String, Long> map, Page page) {
        long j;
        long j2;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{map, page}, null, f26088a, true, 18872);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(page.v().z(), "nativePageCreateElapsedTime");
        if (h instanceof Long) {
            j = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) h);
        } else {
            j = 0;
        }
        Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "nativePageCreate");
        if (l != null) {
            j2 = com.xunmeng.pinduoduo.aop_defensor.p.c(l);
        } else {
            j2 = 0;
        }
        if (j2 > 0 && j > 0) {
            return (j2 - j) + com.xunmeng.pinduoduo.aop_defensor.j.c(page.n().getIntent(), "router_time", 0L);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076am\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(j2), Long.valueOf(j));
        return 0L;
    }

    public static boolean d() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f26088a, true, 18763);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.fastjs.utils.e.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000760P", "0");
            if (com.xunmeng.pinduoduo.fastjs.utils.e.b) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000761b", "0");
                return false;
            }
        }
        if (com.xunmeng.pinduoduo.web_auto_recovery.a.b().c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000761r", "0");
            return false;
        }
        String b2 = com.xunmeng.pinduoduo.web.prerender.config.c.a().b();
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(com.xunmeng.pinduoduo.arch.config.m.j().D(b2))) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y(b2, "false"));
            Logger.logI(com.pushsdk.a.d, "\u0005\u000761J\u0005\u0007%s\u0005\u0007%b", "0", b2, Boolean.valueOf(g));
            return g;
        } else if (L()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000761K", "0");
            return false;
        } else {
            boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_pre_render_4600", false);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000762b\u0005\u0007%b", "0", Boolean.valueOf(s));
            return s;
        }
    }

    public static void e(Throwable th, int i) {
        if (com.android.efix.d.c(new Object[]{th, new Integer(i)}, null, f26088a, true, 18770).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(30110).d(i).f(Log.getStackTraceString(th)).l();
    }

    public static FragmentActivity f(Fragment fragment) {
        FragmentActivity fragmentActivity = null;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{fragment}, null, f26088a, true, 18776);
        if (c2.f1422a) {
            return (FragmentActivity) c2.b;
        }
        if (fragment != null) {
            fragmentActivity = Q(fragment.getActivity());
        }
        if (fragmentActivity == null) {
            return Q(com.xunmeng.pinduoduo.aa.a.a().i());
        }
        return fragmentActivity;
    }

    public static void g(PreRenderBean preRenderBean, int i) {
        if (com.android.efix.d.c(new Object[]{preRenderBean, new Integer(i)}, null, f26088a, true, 18779).f1422a) {
            return;
        }
        Map<String, String> O = O(preRenderBean, i);
        Logger.logD(com.pushsdk.a.d, "\u0005\u000763e\u0005\u0007%s", "0", O);
        com.aimi.android.common.cmt.a.a().E(10275L, O, P(), null);
    }

    public static void h(PreRenderBean preRenderBean, int i, String str) {
        if (com.android.efix.d.c(new Object[]{preRenderBean, new Integer(i), str}, null, f26088a, true, 18780).f1422a) {
            return;
        }
        Map<String, String> O = O(preRenderBean, i);
        Logger.logD(com.pushsdk.a.d, "\u0005\u000763x\u0005\u0007%s", "0", O);
        ITracker.PMMReport().customReport(new c.a().q(70033L).l(O).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).n(P()).v());
    }

    public static void i(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f26088a, true, 18781).f1422a) {
            return;
        }
        j(str, str2, 8);
    }

    public static void j(final String str, final String str2, final int i) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Integer(i)}, null, f26088a, true, 18782).f1422a) {
            return;
        }
        if (!d()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000763O", "0");
        } else {
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("Uno#uploadPreRenderType", new Runnable(str, i, str2) { // from class: com.xunmeng.pinduoduo.web.prerender.b

                /* renamed from: a  reason: collision with root package name */
                private final String f26090a;
                private final int b;
                private final String c;

                @Override // java.lang.Runnable
                public void run() {
                    PreRenderUtil.G(this.f26090a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26090a = str;
                    this.b = i;
                    this.c = str2;
                }
            });
        }
    }

    public static void k(final Page page) {
        if (!com.android.efix.d.c(new Object[]{page}, null, f26088a, true, 18785).f1422a && page != null && page.v() != null && com.xunmeng.pinduoduo.web.prerender.a.a(page.l()) && !page.v().y().containsKey("nativePageShow")) {
            n(page, "nativePageShow");
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(page) { // from class: com.xunmeng.pinduoduo.web.prerender.c

                /* renamed from: a  reason: collision with root package name */
                private final Page f26091a;

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    return PreRenderUtil.F(this.f26091a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26091a = page;
                }
            });
        }
    }

    public static void l(Page page) {
        long j;
        if (com.android.efix.d.c(new Object[]{page}, null, f26088a, true, 18794).f1422a) {
            return;
        }
        if (page != null && page.v() != null && page.n() != null && page.n().getIntent() != null) {
            try {
                Map<String, Long> y = page.v().y();
                long longValue = ((Long) com.xunmeng.pinduoduo.aop_defensor.l.h(page.v().z(), "nativePageCreateElapsedTime")).longValue();
                Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(y, "nativePageCreate");
                if (l != null) {
                    j = l.longValue();
                } else {
                    j = 0;
                }
                if (j <= 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000764E\u0005\u0007%d", "0", Long.valueOf(j));
                    return;
                }
                long longExtra = (j - longValue) + page.n().getIntent().getLongExtra("router_time", 0L);
                if (longExtra <= 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000764F\u0005\u0007%s", "0", Long.valueOf(longExtra));
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("page_url", page.o());
                String l2 = com.xunmeng.pinduoduo.web_url_handler.b.a.l(page.o());
                hashMap.put("page_url_path", l2);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("unified_router", Long.valueOf(longExtra));
                hashMap2.put("page_create", Long.valueOf(j));
                hashMap2.put("page_display", (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(y, "nativePageShow"));
                hashMap2.put("start_request", (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(y, "requestStart"));
                hashMap2.put("end_request", (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(y, "requestEnd"));
                hashMap2.put("start_render", (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(y, "dataRenderTime"));
                hashMap2.put("end_render", (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(y, "dataRenderTimeEnd"));
                Map<String, Float> T = T(hashMap2);
                HashMap hashMap3 = new HashMap();
                hashMap3.put("tag_page", l2);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000764U\u0005\u0007%s\u0005\u0007%s", "0", hashMap, T);
                com.aimi.android.common.cmt.a.a().A(10131L, hashMap3, hashMap, T);
                return;
            } catch (Throwable th) {
                PLog.i("PreRenderUtil", "pageTimeRecordUpload exception", th);
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000764h", "0");
    }

    public static void m(Page page) {
        long j;
        if (com.android.efix.d.c(new Object[]{page}, null, f26088a, true, 18798).f1422a) {
            return;
        }
        if (page != null && page.v() != null) {
            try {
                Map<String, Long> y = page.v().y();
                long longValue = ((Long) com.xunmeng.pinduoduo.aop_defensor.l.h(page.v().z(), "nativePageCreateElapsedTime")).longValue();
                Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(y, "nativePageCreate");
                if (l != null) {
                    j = l.longValue();
                } else {
                    j = 0;
                }
                if (j <= 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000765a\u0005\u0007%d", "0", Long.valueOf(j));
                    return;
                }
                long longExtra = (j - longValue) + page.n().getIntent().getLongExtra("router_time", 0L);
                if (longExtra <= 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000764F\u0005\u0007%s", "0", Long.valueOf(longExtra));
                    return;
                }
                y.put("unified_router", Long.valueOf(longExtra));
                HashMap hashMap = new HashMap();
                hashMap.put("pageUrl", page.o());
                HashMap hashMap2 = new HashMap();
                hashMap2.put("page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(page.o()));
                hashMap2.put("web_view_type", page.v().F());
                Map<String, Float> T = T(page.v().y());
                PLog.logD(com.pushsdk.a.d, "\u0005\u000766b\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap2, hashMap, T);
                com.aimi.android.common.cmt.a.a().A(H, hashMap2, hashMap, T);
                return;
            } catch (Throwable th) {
                PLog.i("PreRenderUtil", "pageTimeRecordUpload exception", th);
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007659", "0");
    }

    public static void n(Page page, String str) {
        if (com.android.efix.d.c(new Object[]{page, str}, null, f26088a, true, 18815).f1422a) {
            return;
        }
        o(page, str, System.currentTimeMillis());
    }

    public static void o(Page page, String str, long j) {
        if (com.android.efix.d.c(new Object[]{page, str, new Long(j)}, null, f26088a, true, 18817).f1422a) {
            return;
        }
        if (page != null && page.v() != null && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.meepo.core.base.i v = page.v();
            PLog.logI("PreRenderUtil", "PreRenderMap put period: " + str + " ,time: " + j, "0");
            com.xunmeng.pinduoduo.aop_defensor.l.I(v.y(), str, Long.valueOf(j));
            return;
        }
        PLog.logI("PreRenderUtil", "recordPreRenderInfo fail, page : " + page + " ,period : " + str, "0");
    }

    public static void p(Page page) {
        if (com.android.efix.d.c(new Object[]{page}, null, f26088a, true, 18826).f1422a) {
            return;
        }
        if (page != null && page.v() != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(page.v().z(), "nativePageCreateElapsedTime", Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        PLog.logI("PreRenderUtil", "recordPageCreateElapsedTime fail, page : " + page, "0");
    }

    public static void q(final Page page, final a aVar) {
        com.aimi.android.hybrid.b.n nVar = null;
        if (com.android.efix.d.c(new Object[]{page, aVar}, null, f26088a, true, 18828).f1422a) {
            return;
        }
        if (page != null) {
            nVar = page.y();
        }
        if (nVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000766Z", "0");
            if (aVar != null) {
                aVar.c();
                return;
            }
            return;
        }
        nVar.b("window.__pre_render_performance_timing", new ValueCallback(page, aVar) { // from class: com.xunmeng.pinduoduo.web.prerender.e

            /* renamed from: a  reason: collision with root package name */
            private final Page f26098a;
            private final PreRenderUtil.a b;

            @Override // android.webkit.ValueCallback
            public void onReceiveValue(Object obj) {
                PreRenderUtil.D(this.f26098a, this.b, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26098a = page;
                this.b = aVar;
            }
        });
    }

    public static boolean r(ForwardProps forwardProps, String str, boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{forwardProps, str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f26088a, true, 18830);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                return new JSONObject(forwardProps.getProps()).optBoolean(str, z);
            } catch (Throwable th) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000767d\u0005\u0007%s", "0", Log.getStackTraceString(th));
            }
        }
        return z;
    }

    public static void s(Fragment fragment) {
        FragmentActivity activity;
        if (com.android.efix.d.c(new Object[]{fragment}, null, f26088a, true, 18835).f1422a) {
            return;
        }
        if (c) {
            activity = f(fragment);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000767e", "0");
        } else {
            activity = fragment.getActivity();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000767f", "0");
        }
        if (activity == null) {
            PLog.logI("PreRenderUtil", "removeCurrentFragment fail, hostActivity == null, currentFragment : " + fragment.toString(), "0");
            return;
        }
        try {
            activity.getSupportFragmentManager().beginTransaction().remove(fragment).commitAllowingStateLoss();
        } catch (Throwable th) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000767x\u0005\u0007%s", "0", fragment);
            Logger.e("PreRenderUtil", "removeCurrentFragment: remove fragment failed", th);
        }
    }

    public static Map<String, String> t() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f26088a, true, 18843);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Cache-Control", "no-store, no-cache, must-revalidate, proxy-revalidate");
        return hashMap;
    }

    public static boolean u() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f26088a, true, 18844);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("pre_render_nocache_login_change_510", true);
    }

    public static String v(Page page) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{page}, null, f26088a, true, 18850);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (page == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000767P", "0");
            return null;
        } else if (!(page.l() instanceof BaseFragment)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000767Q", "0");
            return null;
        } else {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((BaseFragment) page.l()).getPageContext(), "page_sn");
            if (TextUtils.isEmpty(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000768a", "0");
                str = page.S();
                if (!TextUtils.isEmpty(str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000768b\u0005\u0007%s", "0", str);
                }
            }
            return str;
        }
    }

    public static String w(BaseActivity baseActivity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{baseActivity}, null, f26088a, true, 18852);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (baseActivity == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000768c", "0");
            return null;
        }
        Map<String, String> pageContext = baseActivity.getPageContext();
        if (pageContext != null && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(pageContext, "page_sn"))) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(pageContext, "page_sn");
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000768r", "0");
        return null;
    }

    public static boolean y(String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2}, null, f26088a, true, 18856);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        String i = com.xunmeng.pinduoduo.web_url_handler.b.a.i(str2);
        String i2 = com.xunmeng.pinduoduo.web_url_handler.b.a.i(str);
        if (!TextUtils.isEmpty(i) && !TextUtils.isEmpty(i2)) {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(i2)) {
                for (String str3 : com.xunmeng.pinduoduo.aop_defensor.l.k(i2, "&")) {
                    String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str3, "=");
                    if (k.length == 2) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, k[0], k[1]);
                    }
                }
            }
            for (String str4 : com.xunmeng.pinduoduo.aop_defensor.l.k(i, "&")) {
                String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str4, "=");
                if (k2.length == 2 && (!hashMap.containsKey(k2[0]) || !V((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, k2[0]), k2[1]))) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000769J\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
                    return false;
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000769K\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return true;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000769p\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return false;
    }

    public static void C(JSONObject jSONObject, Page page) {
        if (com.android.efix.d.c(new Object[]{jSONObject, page}, null, f26088a, true, 18868).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076a2", "0");
        if (jSONObject != null && page != null && page.v() != null && page.v().y() != null) {
            try {
                Map<String, Long> y = page.v().y();
                jSONObject.put("nativeRenderStart", com.xunmeng.pinduoduo.aop_defensor.l.h(y, "nativeRenderStart"));
                jSONObject.put("nativeReceiveTemplateReady", com.xunmeng.pinduoduo.aop_defensor.l.h(y, "nativeReceiveTemplateReady"));
                jSONObject.put("nativeSendShowEvent", com.xunmeng.pinduoduo.aop_defensor.l.h(y, "nativeSendShowEvent"));
                jSONObject.put("nativePageShow", com.xunmeng.pinduoduo.aop_defensor.l.h(y, "nativePageShow"));
                jSONObject.put("nativeUnifiedRoute", X(y, page));
            } catch (Throwable th) {
                PLog.i("PreRenderUtil", "putPreRenderPerformanceTiming exception: ", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void D(Page page, a aVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            o(page, "dataRenderStart", jSONObject.optLong("dataRenderStart"));
            o(page, "onPreRenderFinish", jSONObject.optLong("onPreRenderFinish"));
            o(page, "onPreRenderShow", jSONObject.optLong("onPreRenderShow"));
            o(page, "preRenderTime", jSONObject.optLong("preRenderTime"));
            o(page, "requestStart", jSONObject.optLong("requestStart"));
            o(page, "requestEnd", jSONObject.optLong("requestEnd"));
            o(page, "dataRenderTime", jSONObject.optLong("dataRenderTime"));
            o(page, "dataRenderTimeEnd", jSONObject.optLong("dataRenderTimeEnd"));
            o(page, "dataRenderTimeEndWithImg", jSONObject.optLong("dataRenderTimeEndWithImg"));
            if (aVar != null) {
                aVar.b();
            }
        } catch (Throwable th) {
            PLog.i("PreRenderUtil", "getPreRenderPerformanceFormH5 exception", th);
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void E(final Page page) {
        if (page == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076aK", "0");
        } else {
            q(page, new a() { // from class: com.xunmeng.pinduoduo.web.prerender.PreRenderUtil.1
                @Override // com.xunmeng.pinduoduo.web.prerender.PreRenderUtil.a
                public void b() {
                    PreRenderUtil.l(Page.this);
                    PreRenderUtil.m(Page.this);
                }

                @Override // com.xunmeng.pinduoduo.web.prerender.PreRenderUtil.a
                public void c() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000760K", "0");
                }
            });
        }
    }

    private static Pair<Boolean, String> M() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f26088a, true, 18767);
        if (c2.f1422a) {
            return (Pair) c2.b;
        }
        try {
            String y = com.xunmeng.pinduoduo.arch.config.m.j().y("mc_enable_attach_pre_render_temp_home_5950", com.pushsdk.a.d);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000762o\u0005\u0007%s", "0", y);
            if (!TextUtils.isEmpty(y)) {
                JSONObject jSONObject = new JSONObject(y);
                boolean optBoolean = jSONObject.optBoolean("enable");
                String optString = jSONObject.optString("home_class_name");
                if (TextUtils.isEmpty(optString)) {
                    optString = "com.xunmeng.pinduoduo.ui.activity.HomeActivity";
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000762p\u0005\u0007%b\u0005\u0007%s", "0", Boolean.valueOf(optBoolean), optString);
                return Pair.create(Boolean.valueOf(optBoolean), optString);
            }
        } catch (Throwable th) {
            Logger.e("PreRenderUtil", "getAttachTempByHomePageExpValue", th);
        }
        return Pair.create(false, com.pushsdk.a.d);
    }

    private static FragmentActivity Q(Activity activity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{activity}, null, f26088a, true, 18778);
        if (c2.f1422a) {
            return (FragmentActivity) c2.b;
        }
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000762S\u0005\u0007%s", "0", activity);
            if ((activity instanceof FragmentActivity) && activity.getClass().getName().equalsIgnoreCase(K)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000763c", "0");
                return (FragmentActivity) activity;
            }
        } catch (Throwable th) {
            PLog.e("PreRenderUtil", "getHomeByActivity", th);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000763d", "0");
        return null;
    }

    public static boolean x(String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2}, null, f26088a, true, 18853);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (TextUtils.equals(str, str2)) {
            return true;
        }
        if (!str2.startsWith(com.xunmeng.pinduoduo.web_url_handler.b.a.j(str))) {
            return false;
        }
        try {
            String[] split = com.xunmeng.pinduoduo.web_url_handler.b.a.i(str).split("&");
            String[] split2 = com.xunmeng.pinduoduo.web_url_handler.b.a.i(str2).split("&");
            Arrays.sort(split);
            Arrays.sort(split2);
            if (Arrays.equals(split, split2)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000768M\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
                return true;
            }
        } catch (Throwable th) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007691\u0005\u0007%s", "0", Log.getStackTraceString(th));
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007692\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return false;
    }

    static {
        Pair<Boolean, String> M = M();
        b = M;
        c = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) M.first);
        K = (String) M.second;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean F(Page page) {
        S(page);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void G(String str, int i, String str2) {
        try {
            Map<String, String> c2 = PreRenderConfigCenter.d().c();
            if (c2.isEmpty()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076aL", "0");
                return;
            }
            String path = Uri.parse(str).getPath();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            if (!c2.containsKey(path)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076aM\u0005\u0007%s", "0", path);
                return;
            }
            String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(c2, path);
            if (i == 8 && !R(str3)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076b2", "0");
                return;
            }
            Map<String, String> N = N(str3, str2, i, path);
            Logger.logD(com.pushsdk.a.d, "\u0005\u00076b3\u0005\u0007%s", "0", N);
            com.aimi.android.common.cmt.a.a().E(10275L, N, P(), null);
        } catch (Throwable th) {
            PLog.e("PreRenderUtil", "uploadPreRenderType", th);
        }
    }

    public static boolean z() {
        return J;
    }
}
