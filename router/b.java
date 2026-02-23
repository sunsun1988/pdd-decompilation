package com.xunmeng.pinduoduo.router;

import android.app.Activity;
import android.app.PddActivityThread;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.n;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.AptHub;
import com.xunmeng.router.ClassHub;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static List<String> d;
    private static com.xunmeng.pinduoduo.router.j.a e;

    public static void c() {
        final HashMap hashMap = new HashMap();
        long currentTimeMillis = System.currentTimeMillis();
        l.I(hashMap, "coldstart_gap", Float.valueOf((float) (System.currentTimeMillis() - com.aimi.android.common.build.b.b)));
        String currentProcessName = PddActivityThread.currentProcessName();
        boolean equals = TextUtils.equals(currentProcessName, PddActivityThread.getApplication().getPackageName());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074H5\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", currentProcessName, com.aimi.android.common.auth.b.g(), com.aimi.android.common.auth.b.N());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074H6\u0005\u0007%s\u0005\u0007%s", "0", Build.VERSION.INCREMENTAL, Boolean.valueOf(n.j()));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074H7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", com.aimi.android.common.build.a.h, Integer.valueOf(com.aimi.android.common.build.a.P), com.aimi.android.common.build.a.o);
        l.I(hashMap, "process_name", Float.valueOf((float) (System.currentTimeMillis() - currentTimeMillis)));
        long currentTimeMillis2 = System.currentTimeMillis();
        if (equals) {
            try {
                Class.forName("com.xunmeng.router.ServiceHub");
            } catch (Exception e2) {
                Logger.e("Router.RewriteForward", e2);
            }
            float currentTimeMillis3 = (float) (System.currentTimeMillis() - currentTimeMillis2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hw\u0005\u0007%s", "0", Float.valueOf(currentTimeMillis3));
            l.I(hashMap, "service_hub", Float.valueOf(currentTimeMillis3));
            long currentTimeMillis4 = System.currentTimeMillis();
            AptHub.containsType(com.pushsdk.a.d);
            float currentTimeMillis5 = (float) (System.currentTimeMillis() - currentTimeMillis4);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074HA\u0005\u0007%s", "0", Float.valueOf(currentTimeMillis5));
            l.I(hashMap, "apt_hub", Float.valueOf(currentTimeMillis5));
            long currentTimeMillis6 = System.currentTimeMillis();
            g();
            float currentTimeMillis7 = (float) (System.currentTimeMillis() - currentTimeMillis6);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074HZ\u0005\u0007%s", "0", Float.valueOf(currentTimeMillis7));
            l.I(hashMap, "preload_class", Float.valueOf(currentTimeMillis7));
            long currentTimeMillis8 = System.currentTimeMillis();
            if (com.aimi.android.common.auth.b.K() && TextUtils.isEmpty(com.aimi.android.common.auth.b.N())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074I3", "0");
                com.xunmeng.pinduoduo.api_login.b.a.a().b().f();
                ITracker.error().e(30509).b(true).d(50503).f("uin is empty").l();
            }
            TypeRewrite.c();
            e = new com.xunmeng.pinduoduo.router.j.a();
            com.xunmeng.pinduoduo.util.a.f().n(e);
            ThreadPool.getInstance().computeTask(ThreadBiz.Router, "RewriteForward#RouterConfigChangedListener", new Runnable() { // from class: com.xunmeng.pinduoduo.router.b.1
                @Override // java.lang.Runnable
                public void run() {
                    new f().c();
                }
            });
            float currentTimeMillis9 = (float) (System.currentTimeMillis() - currentTimeMillis8);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074IB\u0005\u0007%s", "0", Float.valueOf(currentTimeMillis9));
            l.I(hashMap, "listeners_init", Float.valueOf(currentTimeMillis9));
            Router.setRouterReporter(new com.xunmeng.pinduoduo.router.h.b());
            ThreadPool.getInstance().computeTask(ThreadBiz.Router, "RewriteForward#router_cold_start_report", new Runnable() { // from class: com.xunmeng.pinduoduo.router.b.2
                @Override // java.lang.Runnable
                public void run() {
                    Float f;
                    Map<String, String> singletonMap = Collections.singletonMap("pageName", "router_init");
                    float f2 = 0.0f;
                    for (String str : hashMap.keySet()) {
                        if (!l.R("coldstart_gap", str) && (f = (Float) l.h(hashMap, str)) != null) {
                            f2 += p.d(f);
                        }
                    }
                    l.I(hashMap, "total_time", Float.valueOf(f2));
                    Logger.logI("Router.RewriteForward", "init timeMap: " + hashMap, "0");
                    if (com.xunmeng.pinduoduo.router.utils.a.g()) {
                        ITracker.cmtKV().C(10647L, singletonMap, hashMap);
                    }
                }
            });
        }
        if (com.xunmeng.pinduoduo.router.utils.a.v()) {
            com.xunmeng.pinduoduo.a.a.a().d(new com.xunmeng.pinduoduo.a.b() { // from class: com.xunmeng.pinduoduo.router.b.3
                @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    com.xunmeng.pinduoduo.router.h.a.a(activity);
                }

                @Override // com.xunmeng.pinduoduo.a.b
                public String e() {
                    return "Router.ActivityLifecycle";
                }
            });
        }
    }

    private static void f() {
        d = new ArrayList(16);
        String configuration = Configuration.getInstance().getConfiguration("base.type_style_list_trans_nav", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration)) {
            d.addAll(Arrays.asList(l.k(configuration, ",")));
            return;
        }
        d.add("pdd_new_mall");
        d.add("pdd_mall");
        d.add("pdd_goods_detail");
        d.add("pdd_comment_picture_list");
        d.add("search");
        d.add("search_view");
        d.add("pdd_image_search_capture");
        d.add("pdd_moments");
        d.add("pdd_live_play_room");
    }

    public static void a(ForwardProps forwardProps) {
        JSONObject jSONObject;
        String type = forwardProps.getType();
        if (d == null) {
            f();
        }
        if (d.contains(type)) {
            try {
                if (!TextUtils.isEmpty(forwardProps.getProps())) {
                    jSONObject = new JSONObject(forwardProps.getProps());
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("activity_style_", 2);
                forwardProps.setProps(jSONObject.toString());
            } catch (Exception e2) {
                Logger.e("Router.RewriteForward", e2);
            }
        }
    }

    public static void b(ForwardProps forwardProps) {
        TypeRewrite.c().g(forwardProps);
        String type = forwardProps.getType();
        if (!l.R("virtual_vgt_mall_list", type) && !l.R("virtual_svideo_personal", type)) {
            if (type == null || !AptHub.containsType(type)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Gw\u0005\u0007%s", "0", type);
                if (com.xunmeng.pinduoduo.router.utils.a.b() && !com.aimi.android.common.build.a.q) {
                    HashMap hashMap = new HashMap();
                    l.K(hashMap, "forward", forwardProps.toString());
                    l.K(hashMap, "type", type);
                    l.K(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, forwardProps.getUrl());
                    l.K(hashMap, "commit_id", com.aimi.android.common.build.a.o);
                    l.K(hashMap, "last_page", com.xunmeng.pinduoduo.api_router.a.a.a().o());
                    l.K(hashMap, "stack_trace", Log.getStackTraceString(new Throwable()));
                    ITracker.error().e(30509).b(true).d(48000).f("invalid type").g(hashMap).l();
                }
                forwardProps.setType("web");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074H1", "0");
            }
        }
    }

    private static void g() {
        Iterator V = l.V(ClassHub.getPreloadClass());
        while (V.hasNext()) {
            try {
                Class.forName((String) V.next());
            } catch (Exception e2) {
                Logger.e("Router.RewriteForward", e2);
            }
        }
    }
}
