package com.xunmeng.pinduoduo.goods.holder.b;

import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ac extends a<GoodsEntity.GoodsTips> implements View.OnClickListener {
    protected ProductDetailFragment m;
    protected TextView n;
    protected IconSVGView o;
    public boolean p;
    private boolean t;
    private int u;
    private int v;

    private void w(int i, final int i2) {
        if (!com.xunmeng.pinduoduo.util.x.c(this.m) || this.p) {
            return;
        }
        boolean z = true;
        this.p = true;
        this.m.showLoading(com.pushsdk.a.d, LoadingType.BLACK);
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            z = false;
        }
        if (!z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Cq", "0");
            return;
        }
        HttpCall.get().method("get").tag(this.m.getTag()).url(com.xunmeng.pinduoduo.goods.d.a.b(i)).header(com.xunmeng.pinduoduo.goods.d.a.d()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.goods.holder.b.ac.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, JSONObject jSONObject) {
                if (!com.xunmeng.pinduoduo.util.x.c(ac.this.m)) {
                    return;
                }
                ac.this.m.hideLoading();
                ac.this.p = false;
                if (jSONObject == null) {
                    return;
                }
                ac acVar = ac.this;
                acVar.s(i2, jSONObject, acVar.m.getActivity());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.xunmeng.pinduoduo.util.x.c(ac.this.m)) {
                    return;
                }
                ac.this.m.hideLoading();
                ac.this.p = false;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                if (!com.xunmeng.pinduoduo.util.x.c(ac.this.m)) {
                    return;
                }
                ac.this.m.hideLoading();
                ac.this.p = false;
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: r */
    public void l(GoodsEntity.GoodsTips goodsTips) {
        this.m = com.xunmeng.pinduoduo.goods.util.n.d(this.d);
        String text = goodsTips.getText();
        if (TextUtils.isEmpty(text)) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = text;
        if (this.n.getPaint() != null) {
            int i = (this.n.getPaint().measureText(text) > (ScreenUtil.getDisplayWidth(this.d) - ScreenUtil.dip2px(44.0f)) ? 1 : (this.n.getPaint().measureText(text) == (ScreenUtil.getDisplayWidth(this.d) - ScreenUtil.dip2px(44.0f)) ? 0 : -1));
            spannableStringBuilder = text;
            if (i > 0) {
                spannableStringBuilder = com.xunmeng.pinduoduo.rich.g.a(text).h(0, com.xunmeng.pinduoduo.aop_defensor.l.m(text), 11).r();
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, spannableStringBuilder);
        x(this.m);
        this.u = goodsTips.getTipType();
        int dialogType = goodsTips.getDialogType();
        this.v = dialogType;
        if (dialogType == 0) {
            this.o.setVisibility(8);
            com.xunmeng.pinduoduo.goods.utils.b.h(this.b, null);
            return;
        }
        this.o.setVisibility(0);
        com.xunmeng.pinduoduo.goods.utils.b.h(this.b, this);
    }

    public void s(int i, JSONObject jSONObject, FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073CV\u0005\u0007%s", "0", jSONObject.toString());
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (com.xunmeng.pinduoduo.goods.util.j.l()) {
                        com.xunmeng.pinduoduo.goods.j.b.b().b(com.xunmeng.pinduoduo.goods.util.m.d()).c("goods_detail_promise_lego").e(jSONObject).g(500).n(fragmentActivity);
                        return;
                    } else {
                        com.xunmeng.pinduoduo.popup.j.w().b(com.xunmeng.pinduoduo.goods.util.m.d()).c("goods_detail_promise_lego").e(jSONObject).o(500).A(fragmentActivity);
                        return;
                    }
                }
                return;
            }
            ActivityToastUtil.showActivityToast(fragmentActivity, jSONObject.optString(PayChannel.IconContentVO.TYPE_TEXT, com.pushsdk.a.d));
            return;
        }
        AlertDialogHelper.build(this.m.getContext()).title(jSONObject.optString(PayChannel.IconContentVO.TYPE_TEXT, com.pushsdk.a.d)).showCloseBtn(true).confirm().show();
    }

    private void x(ProductDetailFragment productDetailFragment) {
        int i;
        if (com.xunmeng.pinduoduo.util.x.c(productDetailFragment) && !this.t) {
            this.t = true;
            b.a c = com.xunmeng.pinduoduo.goods.utils.track.b.c(productDetailFragment);
            if (com.xunmeng.pinduoduo.goods.util.k.f(this.c, 25)) {
                i = 200167;
            } else {
                i = 4331268;
            }
            c.b(i).o().p();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091ba2);
        this.o = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908e1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        b.a c = com.xunmeng.pinduoduo.goods.utils.track.b.c(this.m);
        if (com.xunmeng.pinduoduo.goods.util.k.f(this.c, 25)) {
            i = 200167;
        } else {
            i = 4331268;
        }
        c.b(i).n().p();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073CX", "0");
        w(this.u, this.v);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: q */
    public GoodsEntity.GoodsTips j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        return (GoodsEntity.GoodsTips) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar.d()).h(ad.f15918a).j(null);
    }
}
