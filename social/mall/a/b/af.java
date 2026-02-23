package com.xunmeng.pinduoduo.social.mall.a.b;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.social.common.view.PressedImageView;
import com.xunmeng.pinduoduo.social.mall.entity.MallInfo;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class af extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.h> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22261a;
    private final com.xunmeng.pinduoduo.social.mall.a.b.a.a f;

    private static void g(Context context, List<Moment.Goods> list, String str, int i, String str2) {
        if (com.android.efix.d.c(new Object[]{context, list, str, new Integer(i), str2}, null, f22261a, true, 14180).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("goods_list", com.xunmeng.pinduoduo.aop_defensor.k.c(JSONFormatUtils.getGson().toJson(list)));
            jSONObject.put("broadcast_sn", str);
            jSONObject.put("storage_type", i);
            jSONObject.put("mall_id", str2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        String b = com.xunmeng.pinduoduo.social.mall.c.b.b();
        if (context instanceof BaseActivity) {
            bj.f((Activity) context, b, "Mall.MultiGoodsCell", jSONObject.toString(), false, true, "pxq_goods_list_popup", new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.social.mall.a.b.af.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f22262a;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i2, String str3) {
                    if (com.android.efix.d.c(new Object[]{aVar, new Integer(i2), str3}, this, f22262a, false, 14176).f1422a) {
                        return;
                    }
                    super.b(aVar, i2, str3);
                    PLog.logI("Mall.MultiGoodsCell", "try jumpGoodsListPopup fail:errorCode=" + i2 + ",errorMsg=" + i2, "0");
                }
            }, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.h hVar) {
        if (com.android.efix.d.c(new Object[]{hVar}, this, f22261a, false, 14179).f1422a) {
            return;
        }
        super.d(hVar);
        this.f.b(hVar.g, hVar.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        String str;
        String str2 = com.pushsdk.a.d;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752p", "0");
        if (this.s != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.s.getGoodsList()) > 0 && this.s.getMallInfo() != null) {
            List<Moment.Goods> goodsList = this.s.getGoodsList();
            if (!TextUtils.isEmpty(this.s.getBroadcastSn())) {
                str = this.s.getBroadcastSn();
            } else {
                str = com.pushsdk.a.d;
            }
            MallInfo mallInfo = this.s.getMallInfo();
            if (!TextUtils.isEmpty(mallInfo.getMallId())) {
                str2 = mallInfo.getMallId();
            }
            com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8545458).click().track();
            g(view.getContext(), goodsList, str, this.s.getStorageType(), str2);
        }
    }

    public af(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        com.xunmeng.pinduoduo.social.mall.a.b.a.a aVar = new com.xunmeng.pinduoduo.social.mall.a.b.a.a(view.getContext(), this.o);
        this.f = aVar;
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09132f);
        recyclerView2.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        recyclerView2.addItemDecoration(new com.xunmeng.pinduoduo.social.mall.a.d.a());
        recyclerView2.setAdapter(aVar);
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(recyclerView2, aVar, aVar);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        ImpressionTracker impressionTracker = new ImpressionTracker(childRecyclerViewTrackableManager);
        ChildRecyclerViewTrackableStateManager childRecyclerViewTrackableStateManager = new ChildRecyclerViewTrackableStateManager();
        if (this.m != null && recyclerView != null) {
            childRecyclerViewTrackableStateManager.init(impressionTracker, recyclerView2, recyclerView, this.m);
        }
        ((PressedImageView) view.findViewById(R.id.pdd_res_0x7f090997)).a(ImString.get(R.string.app_social_mall_all_icon_url), ImString.get(R.string.app_social_mall_all_icon_pressed_url));
        ((LinearLayout) view.findViewById(R.id.pdd_res_0x7f090db8)).setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.ag
            private final af b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.e(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }
}
