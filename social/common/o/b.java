package com.xunmeng.pinduoduo.social.common.o;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.common.util.z;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b<T> extends a {
    private final FavoriteService p;
    private final com.xunmeng.pinduoduo.social.common.k.d q;
    private View r;
    private final T s;
    private Moment t;
    private String u;
    private final int v;
    private ICommonCallBack<JSONObject> w;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view, String str, int i, Boolean bool) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Zf\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), bool);
        if (x()) {
            if (i == 0 && bool != null && p.g(bool)) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_goods_collected));
                A(view);
                return;
            }
            this.p.put(y(), this.v, str, this.w);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(int i, JSONObject jSONObject) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074ZA\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), jSONObject);
        if (x() && i == 0) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_goods_favorite_successful));
            A(this.r);
            return;
        }
        ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_base_request_fail));
    }

    private void A(View view) {
        if (view != null && (this.s instanceof Moment.Goods)) {
            Moment.Goods goods = (Moment.Goods) this.s;
            if (!TextUtils.isEmpty((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.t).h(d.f22049a).j(com.pushsdk.a.d)) || !ci.ag()) {
                com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.t).pageElSn(946933).append("goods_id", goods.getGoodsId()).click().track();
            }
            if (x() && !TextUtils.equals(this.u, "-1")) {
                z.b(view.getContext(), "click", this.u, String.valueOf(946933), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.t).h(f.f22050a).h(g.f22051a).j(com.pushsdk.a.d), goods.getGoodsId(), p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.t).h(h.f22052a).j(-1L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.t).h(i.f22053a).j(com.pushsdk.a.d));
            }
        }
    }

    private boolean x() {
        com.xunmeng.pinduoduo.social.common.k.d dVar = this.q;
        if (dVar != null && dVar.L_()) {
            return true;
        }
        return false;
    }

    private Object y() {
        com.xunmeng.pinduoduo.social.common.k.d dVar = this.q;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    private Fragment z() {
        com.xunmeng.pinduoduo.social.common.k.d dVar = this.q;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.social.common.o.a
    public void f(PopupWindow popupWindow, final View view) {
        final String str;
        T t = this.s;
        if (t != null && this.p != null) {
            Moment.Goods goods = null;
            if (t instanceof Moment.Goods) {
                goods = (Moment.Goods) t;
                str = goods.getGoodsId();
            } else if (t instanceof Moment.Mall) {
                str = ((Moment.Mall) t).getMallId();
            } else if (t instanceof Moment.Brand) {
                str = ((Moment.Brand) t).getBrandId();
            } else {
                str = com.pushsdk.a.d;
            }
            if (goods != null) {
                int goodsStatus = goods.getGoodsStatus();
                if (goodsStatus == 2) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(popupWindow).f(j.b);
                    ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_goods_not_on_sale));
                    return;
                } else if (goodsStatus == 3) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(popupWindow).f(k.b);
                    ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_goods_sold_out));
                    return;
                } else if (goodsStatus == 4) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(popupWindow).f(l.b);
                    ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_goods_deleted));
                    return;
                }
            }
            this.p.getStatus(y(), this.v, str, new ICommonCallBack(this, view, str) { // from class: com.xunmeng.pinduoduo.social.common.o.m

                /* renamed from: a  reason: collision with root package name */
                private final b f22054a;
                private final View b;
                private final String c;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f22054a.k(this.b, this.c, i, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22054a = this;
                    this.b = view;
                    this.c = str;
                }
            });
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(popupWindow).f(e.b);
    }

    @Override // com.xunmeng.pinduoduo.social.common.o.a
    public int g(boolean z) {
        if (z) {
            return R.layout.pdd_res_0x7f0c055f;
        }
        return R.layout.pdd_res_0x7f0c055e;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.r.setSelected(false);
        i(z(), true);
    }

    @Override // com.xunmeng.pinduoduo.social.common.o.a, android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.r.setSelected(true);
        i(z(), false);
        return super.onLongClick(view);
    }

    public b(com.xunmeng.pinduoduo.social.common.k.d dVar, View view, CharSequence charSequence, int i, T t, Moment moment, String str, int i2) {
        super(dVar.d(), charSequence, i);
        this.w = new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.social.common.o.c

            /* renamed from: a  reason: collision with root package name */
            private final b f22048a;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i3, Object obj) {
                this.f22048a.o(i3, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22048a = this;
            }
        };
        this.p = (FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class);
        this.q = dVar;
        this.r = view;
        this.s = t;
        this.v = i2;
        this.t = moment;
        this.u = str;
    }

    @Override // com.xunmeng.pinduoduo.social.common.o.a
    public void h(View view) {
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.tv_content), this.b);
        view.setOnClickListener(this);
    }
}
