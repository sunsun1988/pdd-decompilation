package com.xunmeng.pinduoduo.sku.n;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aq;
import com.xunmeng.pinduoduo.util.x;
import java.nio.ByteBuffer;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20972a;

    public static void A(Activity activity, CharSequence charSequence) {
        if (!com.android.efix.d.c(new Object[]{activity, charSequence}, null, f20972a, true, 23024).f1422a && activity != null && charSequence != null && !TextUtils.isEmpty(charSequence)) {
            com.aimi.android.common.util.a.b(activity, charSequence);
        }
    }

    public static SkuSection.SkuSizeRec C(aa aaVar) {
        GoodsUIResponse k;
        SkuSection skuSection;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 23026);
        if (c.f1422a) {
            return (SkuSection.SkuSizeRec) c.b;
        }
        if (aaVar == null || (k = t.k(aaVar)) == null || (skuSection = k.getSkuSection()) == null) {
            return null;
        }
        return skuSection.getSkuSizeRec();
    }

    public static void D(aa aaVar, SkuSection.RecInfo recInfo) {
        GoodsUIResponse k;
        SkuSection skuSection;
        SkuSection.SkuSizeRec skuSizeRec;
        if (com.android.efix.d.c(new Object[]{aaVar, recInfo}, null, f20972a, true, 23027).f1422a || aaVar == null || recInfo == null || (k = t.k(aaVar)) == null || (skuSection = k.getSkuSection()) == null || (skuSizeRec = skuSection.getSkuSizeRec()) == null) {
            return;
        }
        skuSizeRec.setRecInfo(recInfo);
    }

    public static String E(aa aaVar) {
        GoodsUIResponse k;
        SkuSection skuSection;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 23028);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aaVar == null || (k = t.k(aaVar)) == null || (skuSection = k.getSkuSection()) == null) {
            return null;
        }
        return skuSection.getSizeSpecsTip();
    }

    public static void F(aa aaVar, String str) {
        GoodsUIResponse k;
        SkuSection skuSection;
        if (com.android.efix.d.c(new Object[]{aaVar, str}, null, f20972a, true, 23029).f1422a || aaVar == null || TextUtils.isEmpty(str) || (k = t.k(aaVar)) == null || (skuSection = k.getSkuSection()) == null) {
            return;
        }
        skuSection.setSizeSpecsTip(str);
    }

    public static int G(aa aaVar) {
        GoodsUIResponse k;
        SkuSection skuSection;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 23035);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (aaVar == null || (k = t.k(aaVar)) == null || (skuSection = k.getSkuSection()) == null) {
            return 0;
        }
        return skuSection.getSizeSpecsTipType();
    }

    public static void H(aa aaVar, int i) {
        GoodsUIResponse k;
        SkuSection skuSection;
        if (com.android.efix.d.c(new Object[]{aaVar, new Integer(i)}, null, f20972a, true, 23044).f1422a || aaVar == null || (k = t.k(aaVar)) == null || (skuSection = k.getSkuSection()) == null) {
            return;
        }
        skuSection.setSizeSpecsTipType(i);
    }

    public static int I(aa aaVar) {
        GoodsUIResponse k;
        SkuSection skuSection;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 23056);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (aaVar == null || (k = t.k(aaVar)) == null || (skuSection = k.getSkuSection()) == null) {
            return 0;
        }
        return skuSection.getReviewNum();
    }

    public static int K(aa aaVar) {
        GoodsUIResponse k;
        SkuSection skuSection;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 23072);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (aaVar == null || (k = t.k(aaVar)) == null || (skuSection = k.getSkuSection()) == null) {
            return 0;
        }
        return skuSection.getSkuShowSizeTip();
    }

    public static int L(Map<String, List<SkuItem>> map) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, null, f20972a, true, 23074);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (map == null) {
            return 0;
        }
        for (List<SkuItem> list : map.values()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (skuItem != null && !TextUtils.isEmpty(skuItem.desc)) {
                    i += Math.min(17, com.xunmeng.pinduoduo.aop_defensor.l.m(skuItem.desc));
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ View N(boolean z, final String str, final com.xunmeng.pinduoduo.sku.l.a aVar, final Context context, final Context context2, ViewGroup viewGroup) {
        View inflate;
        if (z) {
            inflate = LayoutInflater.from(context2).inflate(R.layout.pdd_res_0x7f0c053d, viewGroup, false);
            GlideUtils.with(inflate.getContext()).load(str).into((FlexibleImageView) inflate.findViewById(R.id.pdd_res_0x7f091677));
        } else {
            inflate = LayoutInflater.from(context2).inflate(R.layout.pdd_res_0x7f0c053c, viewGroup, false);
        }
        View.OnClickListener onClickListener = new View.OnClickListener(context2, str, aVar, context) { // from class: com.xunmeng.pinduoduo.sku.n.n

            /* renamed from: a  reason: collision with root package name */
            private final Context f20974a;
            private final String b;
            private final com.xunmeng.pinduoduo.sku.l.a c;
            private final Context d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                k.O(this.f20974a, this.b, this.c, this.d, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20974a = context2;
                this.b = str;
                this.c = aVar;
                this.d = context;
            }
        };
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0900a5);
        textView.setOnClickListener(onClickListener);
        textView.setMovementMethod(com.xunmeng.pinduoduo.goods.v.e.a());
        if (z) {
            inflate.setOnClickListener(onClickListener);
        }
        return inflate;
    }

    private static int P(GoodsResponse goodsResponse) {
        GoodsEntity.GoodsActivity goodsActivity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsResponse}, null, f20972a, true, 22978);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (goodsResponse == null || (goodsActivity = goodsResponse.getGoodsActivity()) == null) {
            return -1;
        }
        return goodsActivity.getActivity_type();
    }

    public static boolean b(aa aaVar, ISkuManagerExt iSkuManagerExt) {
        GoodsResponse d;
        boolean z;
        boolean z2;
        boolean z3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar, iSkuManagerExt}, null, f20972a, true, 22920);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aaVar == null || (d = aaVar.d()) == null) {
            return false;
        }
        if (c(aaVar)) {
            return true;
        }
        boolean d2 = d(aaVar);
        boolean e = e(aaVar);
        List<SkuEntity> sku = d.getSku();
        if (sku != null && !sku.isEmpty()) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(sku);
            if (u > 1) {
                z = true;
            } else {
                z = false;
            }
            if (iSkuManagerExt != null && u == 1) {
                z3 = iSkuManagerExt.isCanPopupSingle();
                List<SpecsEntity> specs = ((SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(sku, 0)).getSpecs();
                if (specs != null && !specs.isEmpty()) {
                    z2 = iSkuManagerExt.isCanPopupSingleSpec();
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
                z3 = false;
            }
            if (!z && !d2 && !z3 && !z2 && !e) {
                return false;
            }
            return true;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074W1", "0");
        return false;
    }

    public static boolean c(aa aaVar) {
        GoodsResponse a2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 22924);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku.a.a.f() && !NewAppConfig.e() && (a2 = t.a(aaVar)) != null && a2.getSkuDirectOrder() == 1;
    }

    public static boolean d(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 22930);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        SkuSection g = t.g(aaVar);
        if (g == null) {
            return false;
        }
        return g.isCarShopStyle();
    }

    public static boolean e(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 22932);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        SkuSection g = t.g(aaVar);
        if (g == null) {
            return false;
        }
        return g.isHomeInstallStyle();
    }

    public static SkuEntity f(aa aaVar) {
        List<SkuEntity> sku;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 22934);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        GoodsResponse a2 = t.a(aaVar);
        if (a2 == null || (sku = a2.getSku()) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(sku) != 1) {
            return null;
        }
        return (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(sku, 0);
    }

    public static String g(aa aaVar) {
        long min_group_price;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 22935);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = t.a(aaVar);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        if (aaVar.i()) {
            min_group_price = a2.getMin_on_sale_group_price();
        } else {
            min_group_price = a2.getMin_group_price();
        }
        return SourceReFormat.regularFormatPrice(min_group_price);
    }

    public static String h(Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, null, f20972a, true, 22940);
        if (c.f1422a) {
            return (String) c.b;
        }
        return aq.a(map);
    }

    public static void i(Context context, View.OnClickListener onClickListener) {
        String str;
        if (com.android.efix.d.c(new Object[]{context, onClickListener}, null, f20972a, true, 22950).f1422a) {
            return;
        }
        AlertDialogHelper.Builder alerm = AlertDialogHelper.build(context).title("App新下载用户才可参与拼单哦").content("您可以发起拼单，邀请App新下载用户参与").showCloseBtn(true).alerm();
        if (onClickListener == null) {
            str = "好的";
        } else {
            str = "一键发起拼单";
        }
        alerm.confirm(str).onConfirm(onClickListener).canceledOnTouchOutside(true).show();
    }

    public static boolean j(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f20972a, true, 22965);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.aimi.android.common.auth.b.K() || !k(aaVar.d(), 17)) {
            return false;
        }
        Object g = aaVar.g("is_new_app_user");
        return (g instanceof Boolean) && !com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) g);
    }

    public static boolean k(GoodsEntity goodsEntity, int... iArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsEntity, iArr}, null, f20972a, true, 22966);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (goodsEntity == null) {
            return false;
        }
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i) == goodsEntity.getEvent_type()) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(GoodsEntity goodsEntity, int i) {
        GoodsEntity.GoodsActivity goodsActivity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsEntity, new Integer(i)}, null, f20972a, true, 22967);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (goodsEntity == null || (goodsActivity = goodsEntity.getGoodsActivity()) == null || goodsActivity.getActivity_type() != i) {
            return false;
        }
        return true;
    }

    public static boolean m(aa aaVar, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar, new Integer(i)}, null, f20972a, true, 22977);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aaVar == null || P(aaVar.d()) != i) {
            return false;
        }
        return true;
    }

    public static boolean n(GoodsEntity goodsEntity) {
        GoodsEntity.GoodsActivity goodsActivity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsEntity}, null, f20972a, true, 22979);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (goodsEntity == null || (goodsActivity = goodsEntity.getGoodsActivity()) == null || goodsActivity.getActivity_start_time() < com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000) ? false : true;
    }

    public static boolean o(GoodsEntity goodsEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsEntity}, null, f20972a, true, 22987);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return goodsEntity != null && goodsEntity.getIs_onsale() == 1 && goodsEntity.getIsSkuOnsale() == 1;
    }

    public static GroupEntity p(List<GroupEntity> list, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, null, f20972a, true, 22988);
        if (c.f1422a) {
            return (GroupEntity) c.b;
        }
        CollectionUtils.removeNull(list);
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            if (z) {
                GroupEntity groupEntity = (GroupEntity) Collections.min(list);
                if (groupEntity.getCustomer_num() == 1) {
                    return groupEntity;
                }
            } else {
                GroupEntity groupEntity2 = (GroupEntity) Collections.max(list);
                if (groupEntity2.getCustomer_num() > 1) {
                    return groupEntity2;
                }
            }
        }
        return null;
    }

    public static boolean q(GoodsEntity goodsEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsEntity}, null, f20972a, true, 22989);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (goodsEntity != null) {
            if (o(goodsEntity)) {
                return true;
            }
            if (r(goodsEntity) == 1 && k(goodsEntity, 2)) {
                return true;
            }
        }
        return false;
    }

    public static int r(GoodsEntity goodsEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsEntity}, null, f20972a, true, 22998);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (goodsEntity == null) {
            return -1;
        }
        GroupEntity p = p(goodsEntity.getGroup(), false);
        if (p == null) {
            p = p(goodsEntity.getGroup(), true);
        }
        if (p == null || goodsEntity.getEvent_type() != 2) {
            return -1;
        }
        return s(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000, p.getStart_time(), p.getEnd_time());
    }

    public static String t(String str, String str2, String str3, String str4, String str5) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3, str4, str5}, null, f20972a, true, 23000);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(str5)) {
            return str + "?sku_id=" + str2 + "&group_id=" + str3 + "&goods_id=" + str4 + "&goods_number=1&group_order_id=" + str5 + "&ts=" + Calendar.getInstance().getTimeInMillis();
        }
        return str + "?sku_id=" + str2 + "&group_id=" + str3 + "&goods_id=" + str4 + "&goods_number=1&ts=" + Calendar.getInstance().getTimeInMillis();
    }

    public static String u(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, null, f20972a, true, 23001);
        if (c.f1422a) {
            return (String) c.b;
        }
        String l = com.xunmeng.pinduoduo.t.a.l(str);
        String v = v(i);
        if (!TextUtils.isEmpty(v)) {
            return com.xunmeng.pinduoduo.t.a.m(str, v);
        }
        return l;
    }

    public static String v(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, null, f20972a, true, 23009);
        if (c.f1422a) {
            return (String) c.b;
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("base.new_group_detail_page_list", "[{\"event_type\":1,\"page_url\":\"vns_group.html\"},{\"event_type\":7,\"page_url\":\"vns_group.html\"}]");
        if (TextUtils.isEmpty(y) || i == -1) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(y);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (i == jSONObject.optInt("event_type", -1)) {
                    return jSONObject.optString("page_url");
                }
            }
            return null;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public static Bitmap w(View view) {
        Bitmap bitmap = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, null, f20972a, true, 23011);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        if (view == null) {
            return null;
        }
        try {
            bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            view.draw(new Canvas(bitmap));
            return bitmap;
        } catch (Exception e) {
            Logger.e("SkuCommonUtils", e);
            return bitmap;
        }
    }

    public static void x(final Context context, final com.xunmeng.pinduoduo.sku.l.a aVar, SkuItem skuItem, CharSequence charSequence, int i) {
        if (com.android.efix.d.c(new Object[]{context, aVar, skuItem, charSequence, new Integer(i)}, null, f20972a, true, 23012).f1422a) {
            return;
        }
        if (2 != i && 3 != i) {
            aVar.ae(null, true, skuItem);
            return;
        }
        final boolean l = com.xunmeng.pinduoduo.sku.a.a.l();
        View P = aVar.P();
        final String ag = aVar.ag(skuItem);
        if (!TextUtils.isEmpty(ag)) {
            com.xunmeng.pinduoduo.app_toast.a aVar2 = new com.xunmeng.pinduoduo.app_toast.a(l, ag, aVar, context) { // from class: com.xunmeng.pinduoduo.sku.n.l
                private final boolean b;
                private final String c;
                private final com.xunmeng.pinduoduo.sku.l.a d;
                private final Context e;

                @Override // com.xunmeng.pinduoduo.app_toast.a
                public View a(Context context2, ViewGroup viewGroup) {
                    return k.N(this.b, this.c, this.d, this.e, context2, viewGroup);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = l;
                    this.c = ag;
                    this.d = aVar;
                    this.e = context;
                }
            };
            if (P != null) {
                if (l) {
                    ActivityToastUtil.showToastWithWindowAndLayout(context, aVar.O(), charSequence, 81, (int) VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS, new ToastUtil.a(0, P.getHeight() / 2, 0, 0), aVar2);
                } else {
                    ActivityToastUtil.showToastWithWindow(context, aVar.O(), charSequence, 81, (int) VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS, new ToastUtil.a(0, P.getHeight() / 2, 0, 0), aVar2);
                }
            } else if (l) {
                ActivityToastUtil.showToastWithWindowAndLayout(context, aVar.O(), charSequence, 17, (int) VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS, (ToastUtil.a) null, aVar2);
            } else {
                ActivityToastUtil.showToastWithWindow(context, aVar.O(), charSequence, 17, (int) VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS, (ToastUtil.a) null, aVar2);
            }
            EventTrackSafetyUtils.with(context).pageElSn(5968225).impr().track();
            return;
        }
        com.xunmeng.pinduoduo.app_toast.a aVar3 = m.b;
        if (P != null) {
            ActivityToastUtil.showToastWithWindow(context, aVar.O(), (CharSequence) ImString.getString((int) R.string.app_sku_common_all_sold_out), 81, (int) VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS, new ToastUtil.a(0, P.getHeight() / 2, 0, 0), aVar3);
        } else {
            ActivityToastUtil.showToastWithWindow(context, aVar.O(), (CharSequence) ImString.getString((int) R.string.app_sku_common_all_sold_out), 17, (int) VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS, (ToastUtil.a) null, aVar3);
        }
    }

    public static void y(Context context, Bitmap bitmap, String str) {
        if (com.android.efix.d.c(new Object[]{context, bitmap, str}, null, f20972a, true, 23014).f1422a) {
            return;
        }
        ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(allocate);
        com.xunmeng.pinduoduo.image_search.api.a.c.b(context, allocate, com.xunmeng.pinduoduo.image_search.api.a.c.a().setImageDimension(bitmap.getWidth(), bitmap.getHeight()).setSearchMet("goods_dtl_sku_soldout").setGoodsId(str).setSource("10225"));
    }

    public static SpannableString z(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f20972a, true, 23015);
        if (c.f1422a) {
            return (SpannableString) c.b;
        }
        SpannableString spannableString = new SpannableString(ImString.getString((int) R.string.app_sku_common_sold_out) + "  ");
        spannableString.setSpan(new com.xunmeng.pinduoduo.goods.v.c(context, R.drawable.pdd_res_0x7f0703e1, R.drawable.pdd_res_0x7f0703e2, null), spannableString.length() - 1, spannableString.length(), 33);
        spannableString.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(6.0f)), spannableString.length() + (-2), spannableString.length() - 1, 33);
        return spannableString;
    }

    public static String B(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public static void J(Activity activity, SkuSection.SkuSizeRec skuSizeRec, String str, String str2, String str3, String str4, int i, String str5, int i2) {
        int userIdentity;
        SkuSection.RecInfo recInfo = null;
        if (com.android.efix.d.c(new Object[]{activity, skuSizeRec, str, str2, str3, str4, new Integer(i), str5, new Integer(i2)}, null, f20972a, true, 23058).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.sku.a.a.v() && i2 == 4) {
            return;
        }
        Uri.Builder appendQueryParameter = new Uri.Builder().path("comm_size_detail.html").appendQueryParameter("notification_key", str4);
        if (skuSizeRec != null && (userIdentity = skuSizeRec.getUserIdentity()) != 0) {
            appendQueryParameter.appendQueryParameter("user_identity", String.valueOf(userIdentity));
        }
        if (skuSizeRec != null) {
            recInfo = skuSizeRec.getRecInfo();
        }
        if (recInfo != null) {
            String userH = recInfo.getUserH();
            if (!TextUtils.isEmpty(userH)) {
                appendQueryParameter.appendQueryParameter("user_h", userH);
            }
            String userW = recInfo.getUserW();
            if (!TextUtils.isEmpty(userW)) {
                appendQueryParameter.appendQueryParameter("user_w", userW);
            }
            String recSize = recInfo.getRecSize();
            if (!TextUtils.isEmpty(recSize)) {
                appendQueryParameter.appendQueryParameter("rec_size", recSize);
            }
            String specKey = recInfo.getSpecKey();
            if (!TextUtils.isEmpty(specKey)) {
                appendQueryParameter.appendQueryParameter("spec_key", specKey);
            }
            String specValue = recInfo.getSpecValue();
            if (!TextUtils.isEmpty(specValue)) {
                appendQueryParameter.appendQueryParameter("spec_value", specValue);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            appendQueryParameter.appendQueryParameter("goods_id", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            appendQueryParameter.appendQueryParameter("mall_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            appendQueryParameter.appendQueryParameter("mall_sn", str3);
        }
        appendQueryParameter.appendQueryParameter("review_num", String.valueOf(i));
        RouterService.getInstance().builder(activity, appendQueryParameter.toString()).r();
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(activity);
        with.appendSafely("size_recommend", i2 + "：" + str5).appendSafely("goods_id", str).pageElSn(6280945).click().track();
    }

    public static int s(long j, long j2, long j3) {
        if (j >= j2) {
            if (j > j3) {
                return 3;
            }
            return 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void O(final Context context, String str, final com.xunmeng.pinduoduo.sku.l.a aVar, Context context2, View view) {
        GlideUtils.with(context).load(str).asBitmap().imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).into(new EmptyTarget<Bitmap>() { // from class: com.xunmeng.pinduoduo.sku.n.k.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20973a;

            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
            /* renamed from: d */
            public void onResourceReady(Bitmap bitmap) {
                String aq;
                if (!com.android.efix.d.c(new Object[]{bitmap}, this, f20973a, false, 22906).f1422a && bitmap != null && (aq = com.xunmeng.pinduoduo.sku.l.a.this.aq()) != null && !TextUtils.isEmpty(aq) && x.a(context)) {
                    k.y(context, bitmap, aq);
                }
            }
        });
        EventTrackSafetyUtils.with(context2).pageElSn(5968225).click().track();
    }
}
