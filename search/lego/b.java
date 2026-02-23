package com.xunmeng.pinduoduo.search.lego;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.search.lego.b;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private com.xunmeng.pinduoduo.lego.service.a n;
    private com.xunmeng.pinduoduo.lego.service.a o;
    private com.xunmeng.pinduoduo.lego.service.a p;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(List<Object> list);
    }

    private void q(DynamicViewEntity dynamicViewEntity, List<Object> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lj", "0");
        if (dynamicViewEntity == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074LH", "0");
        } else if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 1) {
            JSONObject clientExtraData = dynamicViewEntity.getClientExtraData();
            if (clientExtraData == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074LO", "0");
                return;
            }
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            if (y instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) y;
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = jSONObject.opt(next);
                    try {
                        clientExtraData.put(next, opt);
                    } catch (JSONException unused) {
                        Logger.logE("Search.LgAct", "key: " + next + ", val: " + opt, "0");
                    }
                }
            }
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074LI", "0");
        }
    }

    public void a(final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        bVar.ai(39003, new com.xunmeng.pinduoduo.lego.service.a(this, bVar) { // from class: com.xunmeng.pinduoduo.search.lego.c
            private final b b;
            private final com.xunmeng.pinduoduo.app_dynamic_view.f.b c;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return this.b.m(this.c, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = bVar;
            }
        });
    }

    public void b(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar, final a aVar) {
        bVar.ai(39004, new com.xunmeng.pinduoduo.lego.service.a(aVar) { // from class: com.xunmeng.pinduoduo.search.lego.d
            private final b.a b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return b.l(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar;
            }
        });
    }

    public void c(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        if (this.n == null) {
            this.n = e.b;
        }
        bVar.ai(39007, this.n);
    }

    public void d(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        if (this.o == null) {
            this.o = f.b;
        }
        bVar.ai(39008, this.o);
    }

    public void e(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar, final a aVar) {
        bVar.ai(39009, new com.xunmeng.pinduoduo.lego.service.a(aVar) { // from class: com.xunmeng.pinduoduo.search.lego.g
            private final b.a b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return b.i(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar;
            }
        });
    }

    public void f(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        if (this.p == null) {
            this.p = h.b;
        }
        bVar.ai(39010, this.p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object h(List list, Context context) throws Exception {
        int l = com.xunmeng.pinduoduo.app_search_common.g.i.l();
        Logger.logI("Search.LgAct", "get org: " + l, "0");
        return Integer.valueOf(l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object i(a aVar, List list, Context context) throws Exception {
        if (aa.a()) {
            return null;
        }
        aVar.a(list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object j(List list, Context context) throws Exception {
        if (aa.a()) {
            return null;
        }
        Object obj = list.get(0);
        if ((context instanceof Activity) && (obj instanceof JSONObject)) {
            com.xunmeng.pinduoduo.search.s.k.a((Activity) context, (JSONObject) obj);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object k(List list, Context context) throws Exception {
        if (!aa.a() && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed())) {
                Object obj = list.get(0);
                if (obj instanceof JSONObject) {
                    String optString = ((JSONObject) obj).optString("message");
                    if (!TextUtils.isEmpty(optString)) {
                        ActivityToastUtil.showActivityToast(activity, optString);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object l(a aVar, List list, Context context) throws Exception {
        aVar.a(list);
        return null;
    }

    public void g(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        f(bVar);
        c(bVar);
        d(bVar);
        a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object m(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar, List list, Context context) throws Exception {
        q(bVar.z(), list);
        return null;
    }
}
