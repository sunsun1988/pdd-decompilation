package com.xunmeng.pinduoduo.app_dynamic_view.f;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_dynamic_view.DynamicViewException;
import com.xunmeng.pinduoduo.app_dynamic_view.b.c;
import com.xunmeng.pinduoduo.app_dynamic_view.b.d;
import com.xunmeng.pinduoduo.app_dynamic_view.e.e;
import com.xunmeng.pinduoduo.app_dynamic_view.e.f;
import com.xunmeng.pinduoduo.app_dynamic_view.e.g;
import com.xunmeng.pinduoduo.app_dynamic_view.e.j;
import com.xunmeng.pinduoduo.app_dynamic_view.e.k;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.interfaces.h;
import com.xunmeng.pinduoduo.lego.service.l;
import com.xunmeng.pinduoduo.lego.service.m;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.service.o;
import com.xunmeng.pinduoduo.util.p;
import com.xunmeng.pinduoduo.util.x;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b<T extends DynamicViewEntity> extends a<T> {
    protected m J;
    public l K;
    public String L;
    public List<JSONObject> M;
    public d N;
    public Object O;
    public Object P;
    public Object Q;
    public Object R;
    public Object S;
    public Object T;
    public com.xunmeng.pinduoduo.base.lifecycle.a U;
    public c V;
    public c.a W;
    public final boolean X;
    public final boolean Y;

    /* renamed from: a  reason: collision with root package name */
    private n f7284a;
    private j.c b;
    private WeakReference<com.xunmeng.pinduoduo.app_dynamic_view.b.a> c;
    private Context d;
    private h e;

    public static final b aa(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, PDDFragment pDDFragment) {
        return ab(layoutInflater, viewGroup, i, null, pDDFragment);
    }

    public static final b ab(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, Context context, PDDFragment pDDFragment) {
        if (i == 0) {
            i = R.layout.pdd_res_0x7f0c01cd;
        }
        return new b(layoutInflater.inflate(i, viewGroup, false), context, pDDFragment);
    }

    public static final b ac(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, Context context, PDDFragment pDDFragment, boolean z) {
        if (i == 0) {
            i = R.layout.pdd_res_0x7f0c01cd;
        }
        return new b(layoutInflater.inflate(i, viewGroup, false), context, pDDFragment, z);
    }

    private void f() {
        Context context = this.d;
        if (context == null) {
            context = this.g;
        }
        l i = e.i(context);
        this.K = i;
        if (i != null) {
            i.a(30001, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.4
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    return Integer.valueOf(b.this.m);
                }
            });
            this.K.a(30002, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.14
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    return Integer.valueOf(b.this.n);
                }
            });
            this.K.a(30005, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.15
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    if (list != null && !list.isEmpty()) {
                        Object obj = list.get(0);
                        if ((obj instanceof Long) && ((Long) obj).longValue() == 1) {
                            return "local://app_dynamic_view_placeholder_round";
                        }
                        return null;
                    }
                    return null;
                }
            });
            this.K.a(30003, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.16
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    return b.this.B(list);
                }
            });
            this.K.a(30004, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.17
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    return b.this.A(list);
                }
            });
            this.K.a(30007, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.18
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    if (b.this.r != null) {
                        b.this.r.notifyItemChanged(b.this.getAdapterPosition());
                        return null;
                    }
                    String format = String.format(Locale.getDefault(), "code %d for refresh but found null adapter", 30007);
                    if (!NewAppConfig.debuggable()) {
                        Logger.logE("DynamicViewHolder", format, "0");
                        return null;
                    }
                    throw new DynamicViewException(format);
                }
            });
            this.K.a(30009, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.19
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    JSONObject j = e.j(list);
                    if (j != null) {
                        String optString = j.optString("module");
                        String optString2 = j.optString("key");
                        String optString3 = j.optString("value");
                        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
                            p.b(optString, optString2, optString3);
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
            });
            this.K.a(30008, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.20
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    JSONObject j = e.j(list);
                    if (j != null) {
                        String optString = j.optString("module");
                        String optString2 = j.optString("key");
                        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                            return p.a(optString, optString2);
                        }
                        return null;
                    }
                    return null;
                }
            });
            this.K.a(30010, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.12
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    JSONObject j = e.j(list);
                    if (j != null) {
                        JSONObject optJSONObject = j.optJSONObject("stat_track");
                        int i2 = -1;
                        if (b.this.s) {
                            PDDFragment pDDFragment = b.this.t;
                            Map<String, Object> F = b.this.F();
                            if (f.a()) {
                                i2 = b.this.y();
                            }
                            k.e(pDDFragment, optJSONObject, F, i2, true);
                            return null;
                        }
                        Map<String, Object> F2 = b.this.F();
                        if (f.a()) {
                            i2 = b.this.y();
                        }
                        k.c(context2, optJSONObject, F2, i2);
                        return null;
                    }
                    return null;
                }
            });
            this.K.a(30011, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.21
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    JSONObject j = e.j(list);
                    if (j != null) {
                        JSONObject optJSONObject = j.optJSONObject("stat_track");
                        int i2 = -1;
                        if (b.this.s) {
                            PDDFragment pDDFragment = b.this.t;
                            Map<String, Object> F = b.this.F();
                            if (f.a()) {
                                i2 = b.this.y();
                            }
                            k.b(pDDFragment, optJSONObject, F, i2, true);
                            return null;
                        }
                        Map<String, Object> F2 = b.this.F();
                        if (f.a()) {
                            i2 = b.this.y();
                        }
                        k.a(context2, optJSONObject, F2, i2);
                        return null;
                    }
                    return null;
                }
            });
            this.K.a(30013, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.22
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    return Integer.valueOf(b.this.y());
                }
            });
            this.K.a(30012, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.23
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    if (b.this.N != null) {
                        b.this.N.b(b.this.itemView.getContext(), list);
                        return null;
                    }
                    return null;
                }
            });
            this.K.b(30015, new com.xunmeng.pinduoduo.lego.v8.g.b() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.24
                @Override // com.xunmeng.pinduoduo.lego.v8.g.b
                public Object a(List list, Context context2) throws Exception {
                    if (list != null && list.size() > 0) {
                        b.this.O = list.get(0);
                        return null;
                    }
                    return null;
                }
            });
            this.K.b(30016, new com.xunmeng.pinduoduo.lego.v8.g.b() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.25
                @Override // com.xunmeng.pinduoduo.lego.v8.g.b
                public Object a(List list, Context context2) throws Exception {
                    if (list != null && list.size() > 0) {
                        b.this.P = list.get(0);
                        return null;
                    }
                    return null;
                }
            });
            this.K.b(30017, new com.xunmeng.pinduoduo.lego.v8.g.b() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.26
                @Override // com.xunmeng.pinduoduo.lego.v8.g.b
                public Object a(List list, Context context2) throws Exception {
                    if (list != null && list.size() > 0) {
                        b.this.Q = list.get(0);
                        return null;
                    }
                    return null;
                }
            });
            this.K.b(30018, new com.xunmeng.pinduoduo.lego.v8.g.b() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.27
                @Override // com.xunmeng.pinduoduo.lego.v8.g.b
                public Object a(List list, Context context2) throws Exception {
                    if (list != null && list.size() > 0) {
                        b.this.R = list.get(0);
                        return null;
                    }
                    return null;
                }
            });
            this.K.a(30019, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.2
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    Object obj = null;
                    if (b.this.V == null) {
                        return null;
                    }
                    if (list != null && list.size() > 0) {
                        obj = list.get(0);
                    }
                    return b.this.V.a(obj);
                }
            });
            this.K.b(30020, new com.xunmeng.pinduoduo.lego.v8.g.b() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.3
                @Override // com.xunmeng.pinduoduo.lego.v8.g.b
                public Object a(List list, Context context2) throws Exception {
                    if (list != null && list.size() > 0) {
                        b.this.S = list.get(0);
                        return null;
                    }
                    return null;
                }
            });
            this.K.b(30021, new com.xunmeng.pinduoduo.lego.v8.g.b() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.5
                @Override // com.xunmeng.pinduoduo.lego.v8.g.b
                public Object a(List list, Context context2) throws Exception {
                    if (list != null && list.size() > 0) {
                        b.this.T = list.get(0);
                        if (b.this.V != null) {
                            b.this.V.b(b.this.W);
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
            });
            this.f7284a.i(false);
            this.f7284a.k(false);
            this.K.c(this.f7284a);
            this.K.f(new com.xunmeng.pinduoduo.lego.service.j() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.6
                @Override // com.xunmeng.pinduoduo.lego.service.j
                public void b(List<JSONObject> list) {
                    b.this.M = list;
                }
            });
            this.K.k(new o() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.7
                @Override // com.xunmeng.pinduoduo.lego.service.o
                public void b(View view) {
                    if (view instanceof m) {
                        b.this.J = (m) view;
                    }
                    if (view != null) {
                        b.this.E(view);
                    }
                    com.xunmeng.pinduoduo.app_dynamic_view.b.a ae = b.this.ae();
                    if (ae != null) {
                        ae.d(view, b.this);
                    }
                }

                @Override // com.xunmeng.pinduoduo.lego.service.o
                public void c(int i2, String str, Exception exc) {
                    Logger.logE("DynamicViewHolder", "error code:" + i2 + ",render fail " + str + ", errorMsg=" + com.xunmeng.pinduoduo.aop_defensor.l.s(exc), "0");
                    g.a(String.valueOf(i2), b.this.h, str, exc);
                    com.xunmeng.pinduoduo.app_dynamic_view.b.a ae = b.this.ae();
                    if (ae != null) {
                        ae.b(i2, str, exc, b.this);
                    }
                }
            });
            this.K.a(30022, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.8
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    return Boolean.valueOf(b.this.I());
                }
            });
        }
    }

    public void ad(com.xunmeng.pinduoduo.app_dynamic_view.b.a aVar) {
        this.c = new WeakReference<>(aVar);
    }

    public com.xunmeng.pinduoduo.app_dynamic_view.b.a ae() {
        WeakReference<com.xunmeng.pinduoduo.app_dynamic_view.b.a> weakReference = this.c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public boolean ai(int i, com.xunmeng.pinduoduo.lego.service.a aVar) {
        l lVar = this.K;
        if (lVar != null && aVar != null && i > 31000) {
            lVar.a(i, aVar);
            return true;
        }
        return false;
    }

    public void aj() {
        l lVar;
        Object obj = this.Q;
        if (obj != null && (lVar = this.K) != null) {
            try {
                lVar.m(obj, null);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public void am() {
        if (this.t == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000723Z", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007240", "0");
        if (this.U == null) {
            this.U = new com.xunmeng.pinduoduo.base.lifecycle.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.10
                @Override // com.xunmeng.pinduoduo.base.lifecycle.a
                public void S(boolean z, VisibleType visibleType) {
                    String str = "null sn";
                    int i = 0;
                    if (z) {
                        Object[] objArr = new Object[2];
                        if (b.this.h != null) {
                            str = b.this.h.getTemplateSn();
                        }
                        objArr[0] = str;
                        if (b.this.h != null) {
                            i = b.this.h.hashCode();
                        }
                        objArr[1] = Integer.valueOf(i);
                        Logger.logI("DynamicViewHolder", "template_sn=%s hash=%d onDisplay from become visible", "0", objArr);
                        if (b.this.O != null && b.this.K != null) {
                            try {
                                b.this.K.m(b.this.O, null);
                                return;
                            } catch (Exception e) {
                                ThrowableExtension.printStackTrace(e);
                                return;
                            }
                        }
                        return;
                    }
                    Object[] objArr2 = new Object[2];
                    if (b.this.h != null) {
                        str = b.this.h.getTemplateSn();
                    }
                    objArr2[0] = str;
                    if (b.this.h != null) {
                        i = b.this.h.hashCode();
                    }
                    objArr2[1] = Integer.valueOf(i);
                    Logger.logI("DynamicViewHolder", "template_sn=%s hash=%d endDisplay from become invisible", "0", objArr2);
                    if (b.this.P != null && b.this.K != null) {
                        try {
                            b.this.K.m(b.this.P, null);
                        } catch (Exception e2) {
                            Logger.e("DynamicViewHolder", "onBecomeVisible", e2);
                        }
                    }
                }
            };
        }
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.11
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                String str;
                int i;
                Object[] objArr = new Object[2];
                if (b.this.h != null) {
                    str = b.this.h.getTemplateSn();
                } else {
                    str = "null sn";
                }
                objArr[0] = str;
                if (b.this.h != null) {
                    i = b.this.h.hashCode();
                } else {
                    i = 0;
                }
                objArr[1] = Integer.valueOf(i);
                Logger.logI("DynamicViewHolder", "template_sn=%s  hash=%d onDisplay from attach", "0", objArr);
                if (b.this.O != null && b.this.K != null) {
                    JSONObject jSONObject = null;
                    try {
                        if (b.this.Y && b.this.t != null && (!b.this.t.isResumed() || !b.this.t.hasBecomeVisible())) {
                            jSONObject = new JSONObject();
                            jSONObject.put("page_visible", false);
                        }
                        b.this.K.m(b.this.O, jSONObject);
                    } catch (Exception e) {
                        Logger.e("DynamicViewHolder", "addOnAttachStateChangeListener", e);
                    }
                }
                if (b.this.t != null) {
                    b.this.t.addFVCListener(b.this.U);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                String str;
                Object[] objArr = new Object[2];
                if (b.this.h != null) {
                    str = b.this.h.getTemplateSn();
                } else {
                    str = "null sn";
                }
                int i = 0;
                objArr[0] = str;
                if (b.this.h != null) {
                    i = b.this.h.hashCode();
                }
                objArr[1] = Integer.valueOf(i);
                Logger.logI("DynamicViewHolder", "template_sn=%s hash=%d endDisplay from detach", "0", objArr);
                if (b.this.P != null && b.this.K != null) {
                    try {
                        b.this.K.m(b.this.P, null);
                    } catch (Exception e) {
                        Logger.e("DynamicViewHolder", "onViewDetachedFromWindow", e);
                    }
                }
                if (b.this.t != null) {
                    b.this.t.removeFVCListener(b.this.U);
                }
            }
        });
    }

    public void an() {
        if (this.t == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007241", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007242", "0");
        if (this.e == null) {
            this.e = new h() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.13
                @Override // com.xunmeng.pinduoduo.interfaces.h
                public void e() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000723X", "0");
                    if (b.this.R != null && b.this.K != null) {
                        try {
                            b.this.K.m(b.this.R, null);
                        } catch (Exception e) {
                            Logger.e("DynamicViewHolder", e);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.interfaces.h
                public void c(View view, Bundle bundle) {
                }

                @Override // com.xunmeng.pinduoduo.interfaces.h
                public void b(Bundle bundle) {
                }

                @Override // com.xunmeng.pinduoduo.interfaces.h
                public void d() {
                }
            };
        }
        if (this.t != null) {
            this.t.addLifecycle(this.e);
        }
    }

    public void ao(JSONObject jSONObject) {
        l lVar;
        Object obj = this.S;
        if (obj != null && (lVar = this.K) != null) {
            try {
                lVar.m(obj, jSONObject);
            } catch (Exception e) {
                Logger.e("DynamicViewHolder", e);
            }
        }
    }

    public b(View view) {
        super(view);
        this.f7284a = new n();
        this.W = new c.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.1
            @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.c.a
            public void a(JSONObject jSONObject) {
                if (b.this.T != null && b.this.K != null) {
                    try {
                        b.this.K.m(b.this.T, jSONObject);
                    } catch (Exception e) {
                        Logger.e("DynamicViewHolder", e);
                    }
                }
            }
        };
        this.X = i.a("ab_lego_android_index_string_6840", false);
        this.Y = i.a("ab_lego_android_return_visible_6870", false);
        f();
    }

    public b(View view, Context context, PDDFragment pDDFragment) {
        super(view);
        this.f7284a = new n();
        this.W = new c.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.1
            @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.c.a
            public void a(JSONObject jSONObject) {
                if (b.this.T != null && b.this.K != null) {
                    try {
                        b.this.K.m(b.this.T, jSONObject);
                    } catch (Exception e) {
                        Logger.e("DynamicViewHolder", e);
                    }
                }
            }
        };
        this.X = i.a("ab_lego_android_index_string_6840", false);
        this.Y = i.a("ab_lego_android_return_visible_6870", false);
        this.d = context;
        this.t = pDDFragment;
        f();
    }

    public b(View view, Context context, PDDFragment pDDFragment, boolean z) {
        super(view);
        this.f7284a = new n();
        this.W = new c.a() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.1
            @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.c.a
            public void a(JSONObject jSONObject) {
                if (b.this.T != null && b.this.K != null) {
                    try {
                        b.this.K.m(b.this.T, jSONObject);
                    } catch (Exception e) {
                        Logger.e("DynamicViewHolder", e);
                    }
                }
            }
        };
        this.X = i.a("ab_lego_android_index_string_6840", false);
        this.Y = i.a("ab_lego_android_return_visible_6870", false);
        this.s = z;
        this.d = context;
        this.t = pDDFragment;
        f();
    }

    public static final b Z(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return aa(layoutInflater, viewGroup, R.layout.pdd_res_0x7f0c01cd, null);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: ah */
    public void bindData(T t) {
        super.bindData(t);
        if (this.K == null || t == null) {
            return;
        }
        this.h = t;
        DynamicTemplateEntity dynamicTemplateEntity = this.h.getDynamicTemplateEntity();
        if (dynamicTemplateEntity == null || this.h.getJSONObjectData() == null) {
            return;
        }
        this.f7284a.i(dynamicTemplateEntity.isRpMode());
        this.f7284a.g(dynamicTemplateEntity.getTemplateSn());
        this.f7284a.e(dynamicTemplateEntity.getPageId());
        this.K.c(this.f7284a);
        if (this.b == null) {
            this.b = new j.c() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.b.9
                @Override // com.xunmeng.pinduoduo.app_dynamic_view.e.j.c
                public void a(String str) {
                    JSONObject jSONObjectData;
                    Activity d;
                    if (b.this.h == null || (jSONObjectData = b.this.h.getJSONObjectData()) == null) {
                        return;
                    }
                    try {
                        jSONObjectData.put("client_extra_info", b.this.h.getClientExtraData());
                        jSONObjectData.put("dy_template", b.this.h.getJSONObjectTemplate());
                    } catch (JSONException e) {
                        Logger.logE("DynamicViewHolder", e.getMessage(), "0");
                    }
                    if (TextUtils.equals(str, b.this.L)) {
                        if (b.this.X) {
                            b.this.K.j(jSONObjectData.toString());
                        } else {
                            b.this.K.i(jSONObjectData);
                        }
                    } else if (b.this.L == null) {
                        b.this.K.e(str);
                        if (b.this.X) {
                            b.this.K.h(jSONObjectData.toString());
                        } else {
                            b.this.K.g(jSONObjectData);
                        }
                    } else {
                        if (NewAppConfig.debuggable() && (d = x.d(b.this.g)) != null) {
                            ActivityToastUtil.showActivityToast(d, "模板内容发生变化");
                        }
                        PLog.logE(com.pushsdk.a.d, "\u0005\u000723U", "0");
                    }
                    b.this.L = str;
                }

                @Override // com.xunmeng.pinduoduo.app_dynamic_view.e.j.c
                public void b(String str) {
                    g.a("dynamicFetchError", b.this.h, str, null);
                }
            };
        }
        j.c.d(dynamicTemplateEntity, this.b);
    }

    public void ag(c cVar) {
        this.V = cVar;
    }

    public void al(d dVar) {
        this.N = dVar;
    }

    public List<JSONObject> af() {
        return this.M;
    }

    public n ak() {
        return this.f7284a;
    }
}
