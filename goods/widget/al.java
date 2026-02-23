package com.xunmeng.pinduoduo.goods.widget;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.f;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.HorizontalRecyclerView;
import java.util.Arrays;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class al extends com.xunmeng.pinduoduo.goods.holder.b.a<com.xunmeng.pinduoduo.goods.model.m> implements MessageReceiver, com.xunmeng.pinduoduo.goods.holder.c.a {
    public static com.android.efix.a m;
    private ImpressionTracker A;
    private boolean B;
    private HorizontalRecyclerView u;
    private View v;
    private View w;
    private com.xunmeng.pinduoduo.goods.b.o x;
    private com.xunmeng.pinduoduo.goods.util.aq y;
    private String z;

    private boolean C(com.xunmeng.pinduoduo.goods.util.aq aqVar, com.xunmeng.pinduoduo.goods.util.aq aqVar2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aqVar, aqVar2}, this, m, false, 8356);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aqVar == null || aqVar2 == null || aqVar.b == null || aqVar2.b == null || TextUtils.isEmpty(aqVar2.f16204a) || com.xunmeng.pinduoduo.aop_defensor.l.u(aqVar.b) != com.xunmeng.pinduoduo.aop_defensor.l.u(aqVar2.b)) {
            return false;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(aqVar.b);
        for (int i = 0; i < u; i++) {
            if (!TextUtils.equals(((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(aqVar.b, i)).desc, ((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(aqVar2.b, i)).desc)) {
                return false;
            }
        }
        return true;
    }

    private void D() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 8359).f1422a) {
            return;
        }
        this.u.setLayoutManager(new CenterLayoutManager(this.d, 0, false));
        f.a aVar = new f.a();
        aVar.b = this.z;
        int i = com.xunmeng.pinduoduo.goods.utils.a.P;
        int i2 = com.xunmeng.pinduoduo.goods.utils.a.e;
        com.xunmeng.pinduoduo.goods.b.o oVar = new com.xunmeng.pinduoduo.goods.b.o(this.d, aVar, this.y, this.u, i);
        this.x = oVar;
        oVar.u = i2;
        this.u.setAdapter(this.x);
    }

    public static void n(Fragment fragment, com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.util.aq aqVar) {
        if (!com.android.efix.d.c(new Object[]{fragment, mVar, aqVar}, null, m, true, 8333).f1422a && aqVar != null && aqVar.b != null && !TextUtils.isEmpty(aqVar.f16204a) && aqVar.c != null) {
            int dip2px = ScreenUtil.dip2px(40.0f);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(aqVar.b);
            for (int i = 0; i < 7 && i < u; i++) {
                GlideUtils.with(fragment).load((String) com.xunmeng.pinduoduo.aop_defensor.l.y(aqVar.c, i)).error(R.drawable.pdd_res_0x7f070570).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).isWebp(true).override(dip2px, dip2px).diskCacheStrategy(DiskCacheStrategy.SOURCE).priority(Priority.IMMEDIATE).preload();
            }
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(am.f16263a).h(an.f16264a).g(ao.f16265a).h(ap.f16266a).h(aq.f16267a).j(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str)) {
                GlideUtils.with(fragment).load(str).error(R.drawable.pdd_res_0x7f070570).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).isWebp(true).override(dip2px, dip2px).diskCacheStrategy(DiskCacheStrategy.SOURCE).priority(Priority.IMMEDIATE).preload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ GoodsEntity.GalleryEntity q(List list) {
        return (GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ GoodsEntity.GalleryEntity s(List list) {
        return (GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, m, false, 8349).f1422a) {
            return;
        }
        this.v = view.findViewById(R.id.pdd_res_0x7f091329);
        this.w = view.findViewById(R.id.pdd_res_0x7f0914bd);
        HorizontalRecyclerView horizontalRecyclerView = (HorizontalRecyclerView) view.findViewById(R.id.pdd_res_0x7f091328);
        this.u = horizontalRecyclerView;
        horizontalRecyclerView.setItemAnimator(null);
        MessageCenter.getInstance().register(this, Arrays.asList("goods_banner_selected_changed_v2", "sku_graphic_sku_selected_changed_v2"));
        GoodsViewModel fromContext = GoodsViewModel.fromContext(com.xunmeng.pinduoduo.goods.util.n.c(view.getContext()));
        if (fromContext != null) {
            fromContext.putMessageRecycler(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: o */
    public com.xunmeng.pinduoduo.goods.model.m j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar, goodsDynamicSection}, this, m, false, 8344);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.model.m) c.b;
        }
        com.xunmeng.pinduoduo.goods.util.aq aqVar = mVar.z;
        if (C(this.y, aqVar)) {
            aqVar.e = this.y.e;
            this.y = aqVar;
            this.B = true;
            return mVar;
        }
        this.B = false;
        this.z = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(ar.f16268a).h(as.f16269a).g(at.f16270a).h(au.f16271a).h(av.f16272a).j(com.pushsdk.a.d);
        com.xunmeng.pinduoduo.goods.util.aq aqVar2 = mVar.z;
        this.y = aqVar2;
        if (aqVar2 != null && aqVar2.j()) {
            return mVar;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c.a
    public void onCleared() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 8369).f1422a) {
            return;
        }
        MessageCenter.getInstance().unregister(this, Arrays.asList("goods_banner_selected_changed_v2", "sku_graphic_sku_selected_changed_v2"));
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x009c -> B:39:0x00a1). Please submit an issue!!! */
    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        boolean optBoolean;
        String optString;
        String optString2;
        String optString3;
        com.xunmeng.pinduoduo.goods.util.aq aqVar;
        if (com.android.efix.d.c(new Object[]{message0}, this, m, false, 8362).f1422a || !com.xunmeng.pinduoduo.goods.utils.b.l(this.b)) {
            return;
        }
        String str = message0.name;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != 1130455297) {
            if (i == 1718861424 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "sku_graphic_sku_selected_changed_v2")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "goods_banner_selected_changed_v2")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0 || c == 1) {
            try {
                optBoolean = message0.payload.optBoolean("isSku");
                optString = message0.payload.optString("sku_item_key");
                optString2 = message0.payload.optString("sku_item_value");
                optString3 = message0.payload.optString("check_value");
                aqVar = this.y;
            } catch (Exception e) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.PreviewSkuSection#onReceive", e);
            }
            if (aqVar != null && TextUtils.equals(aqVar.f, optString3)) {
                int m2 = this.y.m(optString, optString2);
                com.xunmeng.pinduoduo.goods.b.o oVar = this.x;
                if (oVar != null) {
                    if (optBoolean && m2 != -1) {
                        this.y.e = m2;
                        this.x.z(2, com.xunmeng.pinduoduo.goods.b.o.B(m2));
                    } else {
                        oVar.z(0, 0);
                        this.y.e = -1;
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: p */
    public void l(com.xunmeng.pinduoduo.goods.model.m mVar) {
        com.xunmeng.pinduoduo.goods.b.o oVar;
        if (com.android.efix.d.c(new Object[]{mVar}, this, m, false, 8353).f1422a || this.B) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
        D();
        if (this.A == null && (oVar = this.x) != null) {
            ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(this.u, oVar, oVar));
            this.A = impressionTracker;
            impressionTracker.startTracking();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean r(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean t(List list) {
        return !list.isEmpty();
    }
}
