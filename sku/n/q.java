package com.xunmeng.pinduoduo.sku.n;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    public static String f20975a = "SkuForwarderHelper";

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        boolean a(String str, String str2);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<BaseActivity> f20976a;

        @Override // java.lang.Runnable
        public void run() {
            BaseActivity baseActivity = this.f20976a.get();
            if (baseActivity != null) {
                com.xunmeng.pinduoduo.prerender.b.f().d(baseActivity, "order_pre_render.html");
            }
        }

        public b(WeakReference<BaseActivity> weakReference) {
            this.f20976a = weakReference;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x015e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(android.app.Activity r13, com.xunmeng.pinduoduo.goods.model.aa r14, com.xunmeng.pinduoduo.entity.GoodsDetailTransition r15, com.xunmeng.pinduoduo.interfaces.c r16, java.util.Map<java.lang.String, java.lang.String> r17, java.util.Map<java.lang.String, java.lang.String> r18, com.xunmeng.pinduoduo.sku.n.q.a r19) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku.n.q.e(android.app.Activity, com.xunmeng.pinduoduo.goods.model.aa, com.xunmeng.pinduoduo.entity.GoodsDetailTransition, com.xunmeng.pinduoduo.interfaces.c, java.util.Map, java.util.Map, com.xunmeng.pinduoduo.sku.n.q$a):boolean");
    }

    public static void c(Context context, String str, String str2, Map<String, String> map, JSONObject jSONObject) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("web", str2)) {
            RouterService.getInstance().builder(context, str).t(map).s(jSONObject).E().F().r();
        } else {
            RouterService.getInstance().builder(context, str).t(map).s(jSONObject).E().r();
        }
    }

    private static JSONObject g(aa aaVar, SkuEntity skuEntity) throws JSONException {
        Object goods_id;
        JSONObject jSONObject = new JSONObject();
        GoodsResponse a2 = t.a(aaVar);
        if (a2 != null) {
            if (com.xunmeng.pinduoduo.sku_service.util.a.l() && skuEntity != null) {
                goods_id = skuEntity.getGoods_id();
            } else {
                goods_id = a2.getGoods_id();
            }
            jSONObject.put("goods_id", goods_id);
            jSONObject.put("goods_name", a2.getGoods_name());
            jSONObject.put("goods_type", String.valueOf(a2.getGoods_type()));
            jSONObject.put("thumb_url", a2.getThumb_url());
            jSONObject.put("oversea_type", a2.getOverseaType());
        }
        GoodsMallEntity l = t.l(aaVar);
        if (l != null) {
            jSONObject.put("mall_id", l.getMallId());
            jSONObject.put("mall_name", l.getMallName());
            jSONObject.put("mall_logo", l.getMallLogo());
        }
        if (skuEntity != null) {
            jSONObject.put("sku_id", skuEntity.getSku_id());
            jSONObject.put("sku_thumb_url", skuEntity.getThumb_url());
            List<SpecsEntity> specs = skuEntity.getSpecs();
            JSONArray jSONArray = new JSONArray();
            if (specs != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                while (V.hasNext()) {
                    SpecsEntity specsEntity = (SpecsEntity) V.next();
                    if (specsEntity != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("spec_key", specsEntity.getKey());
                        jSONObject2.put("spec_value", specsEntity.getValue());
                        jSONArray.put(jSONObject2);
                    }
                }
            }
            jSONObject.put("specs", jSONArray);
        }
        return jSONObject;
    }

    private static void h(Context context) {
        if (context == null) {
            return;
        }
        com.xunmeng.pinduoduo.sku.e.a.g(context);
    }

    public static void b(boolean z, Context context, String str, aa aaVar, Map<String, String> map, SkuEntity skuEntity, a aVar) {
        String detailToOrderUrl;
        ForwardProps forwardProps;
        String str2;
        GoodsResponse a2 = t.a(aaVar);
        if (a2 != null) {
            a2.getDetailToOrderUrl();
        }
        JSONObject jSONObject = null;
        if (z) {
            if (skuEntity != null) {
                detailToOrderUrl = skuEntity.getDestinationUrl();
            }
            detailToOrderUrl = null;
        } else {
            if (a2 != null) {
                detailToOrderUrl = a2.getDetailToOrderUrl();
            }
            detailToOrderUrl = null;
        }
        if (!TextUtils.isEmpty(detailToOrderUrl) && !TextUtils.isEmpty(str)) {
            Uri a3 = com.xunmeng.pinduoduo.aop_defensor.r.a(str);
            Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(detailToOrderUrl).buildUpon();
            if (!TextUtils.isEmpty(a3.getQuery())) {
                for (String str3 : a3.getQueryParameterNames()) {
                    if (!TextUtils.isEmpty(str3)) {
                        buildUpon.appendQueryParameter(str3, com.xunmeng.pinduoduo.aop_defensor.q.a(a3, str3));
                    }
                }
            }
            str = buildUpon.toString();
            forwardProps = com.xunmeng.pinduoduo.router.e.C(str);
            str2 = null;
        } else {
            forwardProps = new ForwardProps(str);
            str2 = "web";
            forwardProps.setType("web");
        }
        String props = forwardProps.getProps();
        if (props == null) {
            props = "{}";
        }
        try {
            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
            jSONObject.put("pre_render_props", g(aaVar, skuEntity));
            forwardProps.setProps(jSONObject.toString());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (!aVar.a(str, detailToOrderUrl)) {
            h(context);
            c(context, str, str2, map, jSONObject);
        }
    }

    public static void d(BaseActivity baseActivity) {
        if (!com.xunmeng.pinduoduo.sku.a.a.c()) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Checkout, "SkuForwarderHelper#h5OrderDetailPreRender", new b(new WeakReference(baseActivity)));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(android.content.Context r4, java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6, com.xunmeng.pinduoduo.goods.model.aa r7, com.xunmeng.pinduoduo.sku_service.entity.SkuEntity r8, com.xunmeng.pinduoduo.sku.n.q.a r9) {
        /*
            com.aimi.android.common.entity.ForwardProps r0 = com.xunmeng.pinduoduo.router.e.C(r5)
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.String r1 = r0.getProps()
            if (r1 != 0) goto Lf
            java.lang.String r1 = "{}"
        Lf:
            r2 = 0
            org.json.JSONObject r1 = com.xunmeng.pinduoduo.aop_defensor.k.a(r1)     // Catch: org.json.JSONException -> L2c
            java.lang.String r3 = "url"
            r1.put(r3, r5)     // Catch: org.json.JSONException -> L2a
            org.json.JSONObject r8 = g(r7, r8)     // Catch: org.json.JSONException -> L2a
            java.lang.String r3 = "pre_render_props"
            r1.put(r3, r8)     // Catch: org.json.JSONException -> L2a
            java.lang.String r8 = r1.toString()     // Catch: org.json.JSONException -> L2a
            r0.setProps(r8)     // Catch: org.json.JSONException -> L2a
            goto L31
        L2a:
            r8 = move-exception
            goto L2e
        L2c:
            r8 = move-exception
            r1 = r2
        L2e:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r8)
        L31:
            com.xunmeng.pinduoduo.goods.entity.GoodsResponse r7 = com.xunmeng.pinduoduo.sku.n.t.a(r7)
            if (r7 == 0) goto L3b
            java.lang.String r2 = r7.getDetailToOrderUrl()
        L3b:
            boolean r7 = r9.a(r5, r2)
            if (r7 != 0) goto L4b
            h(r4)
            java.lang.String r7 = r0.getType()
            c(r4, r5, r7, r6, r1)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku.n.q.f(android.content.Context, java.lang.String, java.util.Map, com.xunmeng.pinduoduo.goods.model.aa, com.xunmeng.pinduoduo.sku_service.entity.SkuEntity, com.xunmeng.pinduoduo.sku.n.q$a):void");
    }
}
