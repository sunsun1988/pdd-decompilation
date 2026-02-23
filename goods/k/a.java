package com.xunmeng.pinduoduo.goods.k;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BottomBuyingSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.RecommendGoodsListFinal;
import com.xunmeng.pinduoduo.goods.entity.navigation.BottomUserLimit;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.ag;
import com.xunmeng.pinduoduo.goods.util.p;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private int m = 0;
    private com.xunmeng.pinduoduo.goods.k.a.a n;
    private RecommendGoodsListFinal o;
    private WeakReference<ProductDetailFragment> p;
    private String q;
    private com.xunmeng.pinduoduo.goods.k.b.a r;
    private com.xunmeng.pinduoduo.goods.k.b.a s;
    private m t;
    private boolean u;

    public void i() {
        this.r = null;
    }

    public static void b(m mVar, ProductDetailFragment productDetailFragment, String str) {
        if (mVar != null) {
            mVar.aj().v(productDetailFragment, str, mVar);
        }
    }

    private void v(ProductDetailFragment productDetailFragment, String str, m mVar) {
        this.p = new WeakReference<>(productDetailFragment);
        this.q = str;
        this.t = mVar;
        this.u = false;
    }

    private boolean w() {
        com.xunmeng.pinduoduo.goods.k.a.a aVar = this.n;
        if (aVar != null && l.R("1", aVar.d)) {
            return true;
        }
        return false;
    }

    private boolean x() {
        com.xunmeng.pinduoduo.goods.k.a.a aVar = this.n;
        if (aVar != null && l.R("0", aVar.d)) {
            return true;
        }
        return false;
    }

    public com.xunmeng.pinduoduo.goods.k.b.a a(Context context, com.xunmeng.pinduoduo.goods.k.a.a aVar, RecommendGoodsListFinal recommendGoodsListFinal, String str) {
        com.xunmeng.pinduoduo.goods.k.b.a aVar2 = this.s;
        if (aVar2 != null) {
            return aVar2;
        }
        g a2 = g.a(context, aVar, recommendGoodsListFinal, str);
        this.s = a2;
        return a2;
    }

    public void c(m mVar) {
        PDDFragment h;
        BottomUserLimit bottomUserLimit;
        JsonObject jsonObject;
        if (g(mVar) && (h = h()) != null && h.isAdded()) {
            BottomBuyingSection e = ab.e(mVar);
            GoodsResponse goodsResponse = null;
            if (e != null) {
                bottomUserLimit = e.getBottomUserLimit();
            } else {
                bottomUserLimit = null;
            }
            if (bottomUserLimit != null) {
                jsonObject = com.xunmeng.pinduoduo.basekit.util.l.a(bottomUserLimit.getDialogData());
            } else {
                jsonObject = null;
            }
            if (jsonObject == null) {
                jsonObject = new JsonObject();
            }
            boolean isEmpty = TextUtils.isEmpty(this.q);
            String str = com.pushsdk.a.d;
            if (!isEmpty) {
                jsonObject.addProperty("goods_id", this.q);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Do", "0");
            }
            p.d(h.requestTag(), jsonObject.toString(), new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.goods.k.b

                /* renamed from: a  reason: collision with root package name */
                private final a f15999a;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f15999a.l(i, (com.xunmeng.pinduoduo.goods.k.a.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15999a = this;
                }
            });
            if (mVar != null) {
                goodsResponse = mVar.d();
            }
            if (goodsResponse != null) {
                str = goodsResponse.getMall_sn();
            }
            String m = com.xunmeng.pinduoduo.goods.d.a.m(this.q, com.xunmeng.pinduoduo.goods.d.a.c(), 1, "goods_detail", com.xunmeng.pinduoduo.goods.util.m.b(), ag.C(mVar), str, h.getReferPageContext(), 0, null);
            HashMap hashMap = new HashMap(4);
            l.I(hashMap, "biz_scene", "goods_limit");
            l.I(hashMap, "noAd", "true");
            p.e(h.requestTag(), m + "&" + ag.D(hashMap), new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.goods.k.c

                /* renamed from: a  reason: collision with root package name */
                private final a f16003a;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f16003a.k(i, (RecommendGoodsListFinal) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16003a = this;
                }
            });
        }
    }

    public void e() {
        com.xunmeng.pinduoduo.goods.k.b.a aVar = this.r;
        if (aVar != null && aVar.isShowing()) {
            this.r.s();
        }
    }

    public void f() {
        com.xunmeng.pinduoduo.goods.k.b.a aVar = this.r;
        if (aVar != null && aVar.isShowing()) {
            this.r.s();
        }
        com.xunmeng.pinduoduo.goods.model.a aVar2 = (com.xunmeng.pinduoduo.goods.model.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.t).h(e.f16007a).j(null);
        if (aVar2 != null && !aVar2.a()) {
            return;
        }
        if (w()) {
            this.r = g.a(y(), this.n, this.o, this.q);
        } else if (x()) {
            this.r = h.a(y(), this.n, this.q, this);
        } else {
            Logger.logE("LimitManager", "showLimitDialog(), LimitDialogData = " + this.n, "0");
        }
        GoodsViewModel fromContext = GoodsViewModel.fromContext(y());
        if (fromContext != null && this.n != null) {
            fromContext.getBottomNavigation().c(this.n.f15997a);
        }
    }

    public PDDFragment h() {
        WeakReference<ProductDetailFragment> weakReference = this.p;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(int i, RecommendGoodsListFinal recommendGoodsListFinal) {
        this.o = recommendGoodsListFinal;
        f();
    }

    public static boolean g(m mVar) {
        BottomUserLimit bottomUserLimit;
        BottomBuyingSection e = ab.e(mVar);
        if (e == null || !TextUtils.equals(e.getType(), "user_limit") || (bottomUserLimit = e.getBottomUserLimit()) == null || bottomUserLimit.getCallDialog() != 1) {
            return false;
        }
        return true;
    }

    private Context y() {
        PDDFragment h = h();
        if (h != null) {
            return h.getContext();
        }
        return null;
    }

    public void d(com.xunmeng.pinduoduo.goods.k.a.a aVar) {
        GoodsResponse d;
        String mall_sn;
        PDDFragment h = h();
        if (h != null && h.isAdded()) {
            if (aVar != null) {
                this.n = aVar;
            }
            if (this.n == null) {
                return;
            }
            if (x()) {
                f();
                return;
            }
            m mVar = this.t;
            if (mVar == null) {
                d = null;
            } else {
                d = mVar.d();
            }
            if (d == null) {
                mall_sn = com.pushsdk.a.d;
            } else {
                mall_sn = d.getMall_sn();
            }
            String m = com.xunmeng.pinduoduo.goods.d.a.m(this.q, com.xunmeng.pinduoduo.goods.d.a.c(), 1, "goods_detail", com.xunmeng.pinduoduo.goods.util.m.b(), ag.C(this.t), mall_sn, h.getReferPageContext(), 0, null);
            HashMap hashMap = new HashMap(4);
            l.I(hashMap, "biz_scene", "goods_limit");
            l.I(hashMap, "noAd", "true");
            p.e(h.requestTag(), m + "&" + ag.D(hashMap), new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.goods.k.d

                /* renamed from: a  reason: collision with root package name */
                private final a f16005a;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f16005a.j(i, (RecommendGoodsListFinal) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16005a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(int i, RecommendGoodsListFinal recommendGoodsListFinal) {
        this.o = recommendGoodsListFinal;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(int i, com.xunmeng.pinduoduo.goods.k.a.a aVar) {
        this.n = aVar;
    }
}
