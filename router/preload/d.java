package com.xunmeng.pinduoduo.router.preload;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20039a;
    private static volatile Map<String, List<Object>> e = new ConcurrentHashMap();
    private static final boolean f = g();

    public static void b(Bundle bundle, HttpCall.Builder builder) {
        List list;
        h hVar;
        boolean z = false;
        c cVar = null;
        if (com.android.efix.d.c(new Object[]{bundle, builder}, null, f20039a, true, 22668).f1422a) {
            return;
        }
        String string = bundle.getString("route_preload_session_id");
        String string2 = bundle.getString("route_preload_id");
        if (f && !TextUtils.isEmpty(string2)) {
            string2 = string + "__" + string2;
        }
        boolean z2 = bundle.getBoolean("route_preload_pre_page");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(e, string);
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                hVar = null;
                while (V.hasNext()) {
                    Object next = V.next();
                    if ((next instanceof b) && com.xunmeng.pinduoduo.aop_defensor.l.R(string2, ((b) next).a())) {
                        hVar = (h) next;
                    }
                }
            } else {
                hVar = null;
            }
        } else {
            list = null;
            hVar = null;
        }
        HttpCall build = builder.build();
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && (z2 || hVar != null)) {
            if (hVar == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074HD", "0");
                Type a2 = com.xunmeng.pinduoduo.basekit.util.f.a(build.getCallback().getClass());
                BaseCallback callback = build.getCallback();
                if (callback instanceof c) {
                    cVar = (c) callback;
                }
                h hVar2 = new h(a2, string2, cVar);
                hVar2.c();
                builder.callback(hVar2);
                builder.tag(string2);
                if (list == null) {
                    list = new CopyOnWriteArrayList();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(e, string, list);
                }
                String str = string + "_call_tag_list";
                List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(e, str);
                if (list2 == null) {
                    list2 = new CopyOnWriteArrayList();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(e, str, list2);
                }
                list2.add(string2);
                list.add(hVar2);
                Logger.logI("Router.PreloadExecutor", "preload execute before, sessionId: " + string + " id: " + string2, "0");
                builder.build().execute();
                com.xunmeng.pinduoduo.net_adapter.hera.a.e(a2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074HV", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074I7", "0");
            hVar.d();
            CommonCallback commonCallback = (CommonCallback) build.getCallback();
            bundle.remove("route_preload_id");
            list.remove(hVar);
            if ((commonCallback instanceof c) && !((c) commonCallback).e(hVar.e())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074I8", "0");
                build.execute();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074I9", "0");
            hVar.f(commonCallback);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("normal request sessionId: ");
        sb.append(string);
        sb.append(" id: ");
        sb.append(string2);
        sb.append(" ");
        sb.append(z2);
        sb.append(" callback null: ");
        if (hVar == null) {
            z = true;
        }
        sb.append(z);
        Logger.logI("Router.PreloadExecutor", sb.toString(), "0");
        build.execute();
    }

    public static void c(Bundle bundle) {
        String str;
        if (!com.android.efix.d.c(new Object[]{bundle}, null, f20039a, true, 22682).f1422a && bundle != null) {
            String string = bundle.getString("route_preload_session_id");
            if (!TextUtils.isEmpty(string)) {
                HttpCall.cancel((List<Object>) com.xunmeng.pinduoduo.aop_defensor.l.h(e, str));
                e.remove(string + "_call_tag_list");
                List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(e, string);
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V.hasNext()) {
                        Object next = V.next();
                        if (next instanceof b) {
                            ((b) next).b();
                        }
                    }
                    list.clear();
                }
                e.remove(string);
            }
        }
    }

    public static void d(Fragment fragment) {
        Bundle arguments;
        FragmentActivity activity;
        Intent intent;
        Bundle n;
        String string;
        if (!com.android.efix.d.c(new Object[]{fragment}, null, f20039a, true, 22683).f1422a && (arguments = fragment.getArguments()) != null && (activity = fragment.getActivity()) != null && (intent = activity.getIntent()) != null && (n = com.xunmeng.pinduoduo.aop_defensor.j.n(intent)) != null) {
            String string2 = n.getString("route_preload_id");
            if (string2 != null && (string = n.getString("route_preload_session_id")) != null) {
                if (!arguments.containsKey("route_preload_id")) {
                    arguments.putString("route_preload_id", string2);
                }
                if (!arguments.containsKey("route_preload_session_id")) {
                    arguments.putString("route_preload_session_id", string);
                }
                arguments.putBoolean("route_preload_pre_page", false);
            }
            arguments.putLong("router_preload_timestamp", n.getLong("router_preload_timestamp", -1L));
        }
    }

    private static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20039a, true, 22671);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_router_preload_tag_6430", false);
    }
}
