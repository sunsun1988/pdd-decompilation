package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.new_moments.a.a;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class jx<T extends com.xunmeng.pinduoduo.social.new_moments.a.a> extends com.xunmeng.pinduoduo.timeline.new_moments.base.c<T> {
    public static com.android.efix.a Q;
    private Moment o;
    private String p;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: R */
    public void e(T t) {
        String str;
        if (com.android.efix.d.c(new Object[]{t}, this, Q, false, 23762).f1422a) {
            return;
        }
        Moment moment = t.f22316a;
        this.o = moment;
        if (moment == null) {
            return;
        }
        if (this.y != null) {
            str = this.y.g();
        } else {
            str = "-1";
        }
        this.p = str;
    }

    public void S(TextView textView, String str) {
        if (!com.android.efix.d.c(new Object[]{textView, str}, this, Q, false, 23763).f1422a && textView != null && !TextUtils.isEmpty(str)) {
            new com.xunmeng.pinduoduo.social.common.o.n(this.v, textView, ScreenUtil.dip2px(67.0f), ImString.get(R.string.app_social_common_script_copy), str).onLongClick(textView);
        }
    }

    public void T(View view, String str, int i) {
        Moment moment;
        if (com.android.efix.d.c(new Object[]{view, str, new Integer(i)}, this, Q, false, 23764).f1422a || (moment = this.o) == null) {
            return;
        }
        Moment.Goods goods = moment.getGoods();
        if (goods == null) {
            goods = new Moment.Goods();
        }
        Moment.Goods goods2 = goods;
        goods2.setGoodsId(str);
        goods2.setGoodsStatus(i);
        new com.xunmeng.pinduoduo.social.common.o.b(this, view, ImString.get(R.string.app_timeline_goods_favorite_desc_text), ScreenUtil.dip2px(95.0f), goods2, this.o, this.p, 0).onLongClick(view);
    }

    public void U(Object obj) {
        if (!com.android.efix.d.c(new Object[]{obj}, this, Q, false, 23787).f1422a && this.x != null) {
            this.x.m(obj);
        }
    }

    public void V(TextView textView, String str) {
        if (com.android.efix.d.c(new Object[]{textView, str}, this, Q, false, 23788).f1422a) {
            return;
        }
        S(textView, str);
    }

    public void W(Moment moment) {
        if (!com.android.efix.d.c(new Object[]{moment}, this, Q, false, 23793).f1422a && this.x != null) {
            this.x.l(moment, 2);
        }
    }

    public void X(Context context, String str) {
        Moment moment;
        if (!com.android.efix.d.c(new Object[]{context, str}, this, Q, false, 23808).f1422a && (moment = this.o) != null) {
            f(context, moment);
        }
    }

    public void Y() {
        Moment moment;
        if (!com.android.efix.d.c(new Object[0], this, Q, false, 23809).f1422a && (moment = this.o) != null) {
            m(moment);
            g(this.o);
        }
    }

    public jx(View view) {
        super(view);
    }
}
