package com.xunmeng.pinduoduo.goods.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.app_album_resource.IScreenShotService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.c;
import com.xunmeng.pinduoduo.goods.model.GoodsDetailSkuDataProvider;
import com.xunmeng.pinduoduo.image_search.api.entity.JumpProps;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.router.Router;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q {
    public static boolean d(com.xunmeng.pinduoduo.goods.model.a.a aVar) {
        c.a aVar2;
        c.b bVar;
        return (aVar == null || (aVar2 = aVar.d) == null || (bVar = aVar2.d) == null || bVar.b == 0) ? false : true;
    }

    public static void e(ProductDetailFragment productDetailFragment, List<com.xunmeng.pinduoduo.goods.model.a.a> list, int i, boolean z, EasyTransitionOptions.ViewAttrs viewAttrs, int i2, float f) {
        CollectionUtils.removeNull(list);
        if (list != null && productDetailFragment != null && productDetailFragment.isAdded()) {
            com.xunmeng.pinduoduo.goods.model.m z2 = productDetailFragment.z();
            ArrayList<com.xunmeng.pinduoduo.goods.share.r> i3 = com.xunmeng.pinduoduo.goods.model.a.a.i(list);
            JSONObject z3 = z(com.xunmeng.pinduoduo.goods.share.r.h(i3), y(i3, i), i2, 0, true, false, z, f);
            try {
                JSONArray jSONArray = new JSONArray();
                for (int i4 = 0; i4 < list.size(); i4++) {
                    com.xunmeng.pinduoduo.goods.model.a.a aVar = list.get(i4);
                    if (aVar != null && aVar.f16047a != 2 && !TextUtils.isEmpty(aVar.b) && !d(aVar)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("real_pos", i4);
                        jSONObject.put("thumb_url", aVar.b);
                        jSONArray.put(jSONObject);
                    }
                }
                z3.put("thumb_items", jSONArray);
                if (z2 != null) {
                    z3.put("sku_data_key", z2.A);
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailUtils#gotoPhoto, [0]", e);
            }
            try {
                z3.put("show_open_group", GoodsDetailSkuDataProvider.isBuySupport(z2));
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailUtils#gotoPhoto, [1]", e2);
            }
            Bundle bundle = new Bundle();
            bundle.putString("photo_browse", z3.toString());
            bundle.putParcelable("view_attrs", viewAttrs);
            x(bundle, productDetailFragment);
            Logger.logD(com.pushsdk.a.d, "\u0005\u00073Fh\u0005\u0007%s", "0", "GoodsDetailGalleryActivity");
            FragmentActivity activity = productDetailFragment.getActivity();
            if (activity != null) {
                Router.build("GoodsDetailGalleryActivity").with(bundle).anim(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029).go(activity);
            }
        }
    }

    public static int g(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        if (staggeredGridLayoutManager == null) {
            return 0;
        }
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        staggeredGridLayoutManager.v(iArr);
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        for (int i = 0; i < spanCount; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i);
            if (b2 > b) {
                b = b2;
            }
        }
        return b;
    }

    public static int h(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        if (staggeredGridLayoutManager == null) {
            return 0;
        }
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        staggeredGridLayoutManager.t(iArr);
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        for (int i = 0; i < spanCount; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i);
            if (b2 < b) {
                b = b2;
            }
        }
        return b;
    }

    public static void n(String str, String str2, String str3, Activity activity, String str4, boolean z) {
        o(str, str2, str3, activity, str4, z ? 1 : 0, 0);
    }

    public static void o(String str, String str2, String str3, Activity activity, String str4, int i, int i2) {
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Fv\u0005\u0007%s", "0", str4);
        if (j.l()) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            p(activity, str2, str3, str4, str, z, false);
            return;
        }
        com.xunmeng.pinduoduo.goods.j.e.b().f(10).i(i2).g(str).c(str2).h(str3).d(activity).j(str4).e(i).l().a();
    }

    public static void s(Activity activity, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3) {
        t(activity, null, jsonElement, jsonElement2, jsonElement3);
    }

    public static IScreenShotService v(final Activity activity, final View view, final as asVar, final String str) {
        if (activity == null || view == null || !j.aL()) {
            return null;
        }
        IScreenShotService iScreenShotService = (IScreenShotService) Router.build("screen_service").getModuleService(IScreenShotService.class);
        iScreenShotService.initService(activity, IScreenShotService.a.g());
        final com.xunmeng.pinduoduo.goods.share.q qVar = new com.xunmeng.pinduoduo.goods.share.q() { // from class: com.xunmeng.pinduoduo.goods.util.q.1
            @Override // com.xunmeng.pinduoduo.goods.share.q
            public void a(String str2) {
                com.xunmeng.pinduoduo.goods.model.m z = as.this.z();
                if (z != null && z.d() != null) {
                    GoodsResponse d = z.d();
                    if (as.this.k()) {
                        com.xunmeng.pinduoduo.goods.utils.track.b.b(activity).b(4780510).h("page_sn", "10014").f("event_type", d.getEvent_type()).h("goods_id", d.getGoods_id()).h("share_channel", str2).n().p();
                    }
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(activity).b(99067).h("page_sn", "10014").f("event_type", d.getEvent_type()).h("goods_id", d.getGoods_id()).h("share_channel", str2).n().p();
                }
            }

            @Override // com.xunmeng.pinduoduo.goods.share.q
            public void b() {
                as.this.i();
            }

            @Override // com.xunmeng.pinduoduo.goods.share.q
            public void c(Bitmap bitmap) {
                String u;
                com.xunmeng.pinduoduo.goods.model.m z = as.this.z();
                if (z != null && z.d() != null) {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(activity).b(3253695).h("page_sn", "10014").h("goods_id", z.d().getGoods_id()).n().p();
                    Activity activity2 = activity;
                    if (z == null) {
                        u = com.pushsdk.a.d;
                    } else {
                        u = z.u();
                    }
                    q.m(activity2, bitmap, u, true);
                }
            }
        };
        iScreenShotService.setListener(new IScreenShotService.c(str, asVar, activity, view, qVar) { // from class: com.xunmeng.pinduoduo.goods.util.r

            /* renamed from: a  reason: collision with root package name */
            private final String f16215a;
            private final as b;
            private final Activity c;
            private final View d;
            private final com.xunmeng.pinduoduo.goods.share.q e;

            @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService.c
            public void h(String str2, Map map) {
                q.w(this.f16215a, this.b, this.c, this.d, this.e, str2, map);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16215a = str;
                this.b = asVar;
                this.c = activity;
                this.d = view;
                this.e = qVar;
            }
        });
        return iScreenShotService;
    }

    private static int y(List<com.xunmeng.pinduoduo.goods.share.r> list, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i3++) {
            com.xunmeng.pinduoduo.goods.share.r rVar = (com.xunmeng.pinduoduo.goods.share.r) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3);
            if (rVar != null && rVar.g) {
                if (i3 >= i) {
                    break;
                }
                i2++;
            }
        }
        return i - i2;
    }

    public static boolean b(GoodsEntity goodsEntity, com.xunmeng.pinduoduo.goods.model.m mVar) {
        boolean g;
        if (mVar != null) {
            g = mVar.e();
        } else {
            g = ag.g(goodsEntity);
        }
        if (goodsEntity == null || mVar == null || !g) {
            return false;
        }
        if (ag.c(goodsEntity, 2) && mVar.h() == 1) {
            return false;
        }
        if (mVar.ab() && mVar.f != null && com.xunmeng.pinduoduo.aop_defensor.l.R("2", mVar.aa())) {
            return false;
        }
        return true;
    }

    public static int c(ItemFlex itemFlex, int i, int i2) {
        if (itemFlex != null) {
            return i - itemFlex.getPositionStart((i2 == 16455426 || i2 == 16455427 || i2 == 16455428 || i2 == 16455429 || i2 == 16455425 || i2 == 16455434) ? 16455424 : 16455424);
        }
        return -1;
    }

    public static void f(Context context, List<com.xunmeng.pinduoduo.goods.share.r> list, int i, List<Comment.VideoEntity> list2, boolean z, Map<String, String> map) {
        if (list != null && com.xunmeng.pinduoduo.util.x.a(context)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("goods_url", JSONFormatUtils.toJson(list));
            jsonObject.addProperty("position", Integer.valueOf(i));
            jsonObject.addProperty("videos", JSONFormatUtils.toJson(list2));
            jsonObject.addProperty("is_loop", Boolean.valueOf(z));
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jsonObject.addProperty(entry.getKey(), entry.getValue());
                }
            }
            jsonObject.addProperty("activity_style_", (Number) 1);
            ForwardProps forwardProps = new ForwardProps("goods_photo_browse");
            forwardProps.setType("goods_photo_browse");
            forwardProps.setProps(jsonObject.toString());
            com.xunmeng.pinduoduo.router.e.e(context, forwardProps, null, null, null, false, R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029);
        }
    }

    public static void j(TextView textView, float f, String str) {
        if (textView != null && f > 0.0f) {
            if (str == null) {
                str = ImString.getString((int) R.string.goods_detail_text_view_ellipsize_end);
            }
            TextPaint paint = textView.getPaint();
            String charSequence = textView.getText().toString();
            if (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, charSequence) > f) {
                while (true) {
                    if (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, charSequence + str) <= f || com.xunmeng.pinduoduo.aop_defensor.l.m(charSequence) <= 0) {
                        break;
                    }
                    charSequence = com.xunmeng.pinduoduo.aop_defensor.i.b(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(charSequence) - 1);
                }
                StringBuilder sb = new StringBuilder(charSequence + str);
                textView.getLayoutParams().width = -2;
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, sb);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, charSequence);
        }
    }

    public static void m(Context context, Bitmap bitmap, String str, boolean z) {
        String str2;
        if (bitmap != null) {
            try {
                ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
                bitmap.copyPixelsToBuffer(allocate);
                JumpProps imageDimension = com.xunmeng.pinduoduo.image_search.api.a.c.a().setImageDimension(bitmap.getWidth(), bitmap.getHeight());
                if (z) {
                    str2 = "goods_dtl_screenshot";
                } else {
                    str2 = "goods_dtl_pic_storage";
                }
                com.xunmeng.pinduoduo.image_search.api.a.c.b(context, allocate, imageDimension.setSearchMet(str2).setGoodsId(str).setSource("10057"));
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailUtils#forwardPicSearch", th);
                l.c(com.xunmeng.pinduoduo.util.x.d(context));
            }
        }
    }

    public static String q(String str, int i) {
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= i) {
                return str;
            }
            if (i <= 0) {
                return ImString.get(R.string.goods_detail_history_ellipsis);
            }
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i) + ImString.get(R.string.goods_detail_history_ellipsis);
        }
        return com.pushsdk.a.d;
    }

    public static String u() {
        return "10014_" + System.currentTimeMillis() + "_" + com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%010d", Integer.valueOf(new Random().nextInt(Integer.MAX_VALUE)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void w(String str, as asVar, Activity activity, View view, com.xunmeng.pinduoduo.goods.share.q qVar, String str2, Map map) {
        Bitmap h;
        Logger.logI(str, "\u0005\u00073FJ", "0");
        if (!asVar.j()) {
            Logger.logI(str, "\u0005\u00073FK", "0");
            return;
        }
        com.xunmeng.pinduoduo.goods.model.m z = asVar.z();
        if (z != null && z.d() != null) {
            GoodsResponse d = z.d();
            asVar.h();
            com.xunmeng.pinduoduo.goods.model.ag agVar = (com.xunmeng.pinduoduo.goods.model.ag) com.xunmeng.pinduoduo.arch.foundation.b.f.c(z).h(s.f16216a).j(null);
            boolean k = asVar.k();
            String str3 = com.pushsdk.a.d;
            if (k) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073G1", "0");
                h = agVar.l();
                str3 = agVar.m();
                com.xunmeng.pinduoduo.goods.utils.track.b.b(activity).h("page_sn", "10014").b(4780510).o().p();
            } else {
                h = aw.h(view, true);
            }
            if (h != null && !h.isRecycled()) {
                com.xunmeng.pinduoduo.goods.holder.ao aoVar = new com.xunmeng.pinduoduo.goods.holder.ao(activity, qVar);
                if (!NewAppConfig.e()) {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(activity).b(3253695).h("page_sn", "10014").h("goods_id", d.getGoods_id()).o().p();
                }
                try {
                    try {
                        aoVar.k(h, d, str3);
                    } catch (NullPointerException e) {
                        Logger.e(str, e);
                        asVar.i();
                        com.xunmeng.pinduoduo.goods.m.a.c.g(activity, "ProductDetailFragment#onShotShare, [2]", e);
                    } catch (OutOfMemoryError e2) {
                        System.gc();
                        Logger.e(str, e2);
                        asVar.i();
                        com.xunmeng.pinduoduo.goods.m.a.c.g(activity, "ProductDetailFragment#onShotShare, [1]", e2);
                    }
                    return;
                } finally {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(activity).b(99068).f("event_type", d.getEvent_type()).h("goods_id", d.getGoods_id()).h("page_sn", "10014").o().p();
                }
            }
            Logger.logI(str, "\u0005\u00073G2", "0");
            asVar.i();
        }
    }

    private static JSONObject z(JSONArray jSONArray, int i, int i2, int i3, boolean z, boolean z2, boolean z3, float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("browse_items", jSONArray);
            jSONObject.put("current_index", i);
            if (i2 != 0) {
                jSONObject.put("identify", i2);
            }
            if (i3 != 0) {
                jSONObject.put("thumb_width", i3);
            }
            jSONObject.put("show_indicator", z);
            jSONObject.put("show_label", z2);
            jSONObject.put("is_loop", z3);
            jSONObject.put("ratio", f);
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailUtils#createPhotoExtra", e);
        }
        return jSONObject;
    }

    public static String a(GoodsEntity goodsEntity) {
        String skip_goods = goodsEntity.getSkip_goods();
        if (TextUtils.isEmpty(skip_goods) || com.xunmeng.pinduoduo.aop_defensor.l.R("0", skip_goods)) {
            return null;
        }
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(skip_goods, ",");
        if (k.length == 0 || com.xunmeng.pinduoduo.aop_defensor.l.R("0", k[0])) {
            return null;
        }
        return k[0];
    }

    public static String i(Context context, String str, int i, int i2) {
        if (!TextUtils.isEmpty(str) && i > 0) {
            String string = ImString.getString((int) R.string.goods_detail_text_view_ellipsize_end);
            TextView textView = new TextView(context);
            textView.setTextSize(1, i2);
            TextPaint paint = textView.getPaint();
            float f = i;
            if (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str) > f) {
                while (true) {
                    if (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str + string) <= f || com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= 0) {
                        break;
                    }
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1);
                }
                return str + string;
            }
            return str;
        }
        return com.pushsdk.a.d;
    }

    public static void k(TextView textView, float f) {
        j(textView, f, ImString.getString((int) R.string.goods_detail_text_view_ellipsize_end));
    }

    public static void l(String str) {
        if (!NewAppConfig.debuggable()) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "GoodsDetailUtils#logMemoryInfoInDebugMode#Memory_Debug_Mode", new com.xunmeng.pinduoduo.goods.x.b(str));
    }

    public static void p(Activity activity, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        com.xunmeng.pinduoduo.goods.j.b.b().b(str).d(str2).c(str3).m(str4).h(z).k(z2).n(activity);
    }

    public static void t(Activity activity, String str, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3) {
        if (!com.xunmeng.pinduoduo.util.x.b(activity)) {
            return;
        }
        if (jsonElement == null && jsonElement2 == null) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        if (jsonElement3 instanceof JsonObject) {
            jsonObject = (JsonObject) jsonElement3;
        }
        if (!TextUtils.isEmpty(str)) {
            jsonObject.addProperty("dialog_title", str);
        }
        jsonObject.add("service_promise", jsonElement);
        jsonObject.add("vip_service_promise", jsonElement2);
        Logger.logI("GoodsDetail.GoodsDetailUtils", jsonObject.toString(), "0");
        if (j.l()) {
            com.xunmeng.pinduoduo.goods.j.b.b().b(m.c()).c("goods_detail_promise_lego").f(jsonObject).g(500).n(activity);
        } else {
            com.xunmeng.pinduoduo.popup.j.w().b(m.c()).c("goods_detail_promise_lego").f(jsonObject).o(500).A(activity);
        }
    }

    private static void x(Bundle bundle, ProductDetailFragment productDetailFragment) {
        Map<String, String> referPageContext = productDetailFragment.getReferPageContext();
        com.xunmeng.pinduoduo.aop_defensor.l.I(referPageContext, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT, "true");
        HashMap hashMap = new HashMap();
        hashMap.putAll(productDetailFragment.getPageContext());
        for (Map.Entry<String, String> entry : referPageContext.entrySet()) {
            if (!hashMap.containsKey(entry.getKey())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), entry.getValue());
            }
        }
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, hashMap);
    }

    public static void r(BaseFragment baseFragment, int i, boolean z, Map<String, Object> map, EasyTransitionOptions.ViewAttrs viewAttrs, boolean z2, int i2, int i3, boolean z3, List<com.xunmeng.pinduoduo.goods.share.r> list, boolean z4, float f) {
        if (list == null || baseFragment == null || baseFragment.getActivity() == null) {
            return;
        }
        Bundle bundle = new Bundle();
        Map<String, String> referPageContext = baseFragment.getReferPageContext();
        com.xunmeng.pinduoduo.aop_defensor.l.I(referPageContext, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT, "true");
        HashMap hashMap = new HashMap();
        hashMap.putAll(baseFragment.getPageContext());
        for (Map.Entry<String, String> entry : referPageContext.entrySet()) {
            if (entry != null && !hashMap.containsKey(entry.getKey())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), entry.getValue());
            }
        }
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, hashMap);
        JSONObject z5 = z(com.xunmeng.pinduoduo.goods.share.r.h(list), y(list, i), i2, 0, z, false, z4, f);
        if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            try {
                for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                    if (entry2 != null) {
                        z5.put(entry2.getKey(), entry2.getValue());
                    }
                }
            } catch (JSONException e) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailUtils#gotoVideo, [0]", e);
            }
        }
        try {
            z5.put("sku_data_key", i3);
        } catch (Exception e2) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailUtils#gotoVideo, [1]", e2);
        }
        try {
            z5.put("show_open_group", z3);
        } catch (Exception e3) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailUtils#gotoVideo, [3]", e3);
        }
        bundle.putString("photo_browse", z5.toString());
        bundle.putParcelable("view_attrs", viewAttrs);
        bundle.putBoolean("tiny_mode", z2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Fw\u0005\u0007%s", "0", "GoodsDetailGalleryActivity");
        Router.build("GoodsDetailGalleryActivity").requestCode(1069).with(bundle).go(baseFragment);
        FragmentActivity activity = baseFragment.getActivity();
        if (activity != null) {
            activity.overridePendingTransition(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029);
        }
    }
}
