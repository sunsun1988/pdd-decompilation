package com.xunmeng.pinduoduo.notificationbox.e;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.view.ViewGroup;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.lego.t;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.notificationbox.e.g;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static List<Long> e = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public g.a f18458a;
    public RunnableC0756a b;
    public com.xunmeng.pinduoduo.notificationbox.f.b c;
    public Fragment d;
    private g l = new g();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.notificationbox.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class RunnableC0756a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        ViewGroup f18460a;
        private String c;

        public RunnableC0756a(ViewGroup viewGroup, String str) {
            this.f18460a = viewGroup;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.a(a.this.c, f.f18462a);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dt\u0005\u0007%s", "0", this.c);
            LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(this.f18460a.getContext(), ILegoModuleService.Biz.CHAT, "activity-remind-setting");
            a.this.h(c);
            this.f18460a.removeAllViews();
            this.f18460a.addView(c);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("from", this.c);
            jsonObject.addProperty("deviceModel", Build.MODEL);
            jsonObject.addProperty("manufacture", Build.MANUFACTURER);
            try {
                n nVar = new n();
                nVar.i(false);
                nVar.g("activity-remind-setting");
                if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                    c.setConfig(nVar);
                } else {
                    com.xunmeng.pinduoduo.lego.v8.core.c legoContext = c.getLegoContext();
                    if (legoContext == null) {
                        legoContext = new com.xunmeng.pinduoduo.lego.v8.core.c(this.f18460a.getContext());
                    }
                    legoContext.bt(nVar);
                }
                c.j(a.this.f18458a.f18463a);
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.add("apiData", a.this.f18458a.b);
                jsonObject2.add("userInfo", jsonObject);
                c.l(jsonObject2);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074du", "0");
            } catch (Exception e) {
                PLog.i("LegoActivityNotifyPage", e);
            }
        }
    }

    public void g(ViewGroup viewGroup, String str, com.xunmeng.pinduoduo.notificationbox.f.b bVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074d6\u0005\u0007%s", "0", str);
        RunnableC0756a runnableC0756a = new RunnableC0756a(viewGroup, str);
        if (this.f18458a != null) {
            runnableC0756a.run();
        } else {
            this.b = runnableC0756a;
        }
        this.c = bVar;
    }

    public void f(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("from", str);
        jsonObject.addProperty("device_model", Build.MODEL);
        jsonObject.addProperty("name", "activity-remind-setting");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074d5\u0005\u0007%s", "0", str);
        this.l.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), new com.xunmeng.pinduoduo.chat.api.foundation.c<g.a>() { // from class: com.xunmeng.pinduoduo.notificationbox.e.a.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            /* renamed from: b */
            public void accept(g.a aVar) {
                a.this.f18458a = aVar;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074d2", "0");
                if (a.this.b != null) {
                    a.this.b.run();
                }
            }
        });
    }

    public void h(LegoView legoView) {
        legoView.y(3037, new t().d(legoView));
        legoView.k(3038, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.notificationbox.e.a.2
            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List<Object> list, Context context) throws Exception {
                if (list != null && list.size() > 0 && (list.get(0) instanceof Double)) {
                    long longValue = ((Double) list.get(0)).longValue();
                    if (a.e.contains(Long.valueOf(longValue))) {
                        return "1";
                    }
                    if (longValue > 0) {
                        a.e.add(Long.valueOf(longValue));
                        return "0";
                    }
                    return "0";
                }
                return "0";
            }
        });
        legoView.k(3040, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.notificationbox.e.a.3
            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List<Object> list, Context context) throws Exception {
                if (list != null && list.size() >= 2 && (list.get(0) instanceof Double) && (list.get(1) instanceof Boolean) && a.this.c != null) {
                    a.this.c.a(((Double) list.get(0)).longValue(), ((Boolean) list.get(1)).booleanValue());
                    return null;
                }
                return null;
            }
        });
        legoView.k(3039, b.b);
        legoView.k(3004, c.b);
        legoView.k(3002, new com.xunmeng.pinduoduo.lego.service.a(this) { // from class: com.xunmeng.pinduoduo.notificationbox.e.d
            private final a b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return this.b.i(list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object i(List list, Context context) throws Exception {
        Activity activity;
        if (list != null && list.size() > 0 && (list.get(0) instanceof String) && (activity = (Activity) m.a.a(this.d).g(e.f18461a).b()) != null) {
            ToastUtil.showSafeToast(activity, (String) list.get(0));
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object j(List list, Context context) throws Exception {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object k(List list, Context context) throws Exception {
        return null;
    }
}
