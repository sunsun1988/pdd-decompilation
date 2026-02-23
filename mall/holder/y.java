package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.AppCompatTextView;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class y extends v {
    public static com.android.efix.a J;
    private com.xunmeng.pinduoduo.mall.b.ag L;

    @Override // com.xunmeng.pinduoduo.mall.holder.v
    public void A() {
        if (!com.android.efix.d.c(new Object[0], this, J, false, 9582).f1422a && this.w != null && (this.w.get() instanceof PDDFragment)) {
            this.n.k((PDDFragment) this.w.get(), this.o, "TYPE_PRODUCT_NORMAL");
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.v
    public void D(MallGoods mallGoods, int i, GlideUtils.Listener listener, boolean z) {
        if (com.android.efix.d.c(new Object[]{mallGoods, new Integer(i), listener, new Byte(z ? (byte) 1 : (byte) 0)}, this, J, false, 9584).f1422a) {
            return;
        }
        super.D(mallGoods, i, listener, z);
        com.xunmeng.pinduoduo.mall.c.o.a(this.l, 8);
        if (this.f != null) {
            this.f.setSlideEnable(false);
        }
        if (this.k != null) {
            this.k.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.v
    public void E(MallGoods mallGoods, boolean z) {
        boolean z2;
        int i;
        if (com.android.efix.d.c(new Object[]{mallGoods, new Byte(z ? (byte) 1 : (byte) 0)}, this, J, false, 9589).f1422a) {
            return;
        }
        String b = com.xunmeng.pinduoduo.mall.c.ae.b(mallGoods);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (mallGoods.getPriceType() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        AppCompatTextView appCompatTextView = this.m;
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        appCompatTextView.setVisibility(i);
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(12.0f)), 0, 1, 17);
        spannableStringBuilder.append((CharSequence) b);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(17.0f)), 1, spannableStringBuilder.length(), 17);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, spannableStringBuilder);
    }

    public void K() {
        com.xunmeng.pinduoduo.mall.b.ag agVar;
        if (!com.android.efix.d.c(new Object[0], this, J, false, 9592).f1422a && (agVar = this.L) != null) {
            agVar.l();
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.v
    public com.xunmeng.pinduoduo.mall.b.ac x(com.xunmeng.pinduoduo.mall.a.i iVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{iVar}, this, J, false, 9571);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.mall.b.ac) c.b;
        }
        com.xunmeng.pinduoduo.mall.b.ag agVar = new com.xunmeng.pinduoduo.mall.b.ag(this, iVar, this.w);
        this.L = agVar;
        return agVar;
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.v
    public void y() {
        if (com.android.efix.d.c(new Object[0], this, J, false, 9576).f1422a) {
            return;
        }
        this.j = new com.xunmeng.pinduoduo.mall.b.az(this.v);
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.v
    public void z() {
        if (!com.android.efix.d.c(new Object[0], this, J, false, 9579).f1422a && this.i != null) {
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            int displayWidth = (ScreenUtil.getDisplayWidth(this.v) - ScreenUtil.dip2px(3.0f)) / 2;
            layoutParams.width = displayWidth;
            layoutParams.height = displayWidth;
            this.i.setLayoutParams(layoutParams);
        }
    }

    public y(View view, com.xunmeng.pinduoduo.mall.a.i iVar, com.xunmeng.pinduoduo.mall.h.b bVar, String str, com.xunmeng.pinduoduo.mall.entity.p pVar, WeakReference<BaseFragment> weakReference) {
        super(view, iVar, bVar, str, pVar, weakReference);
    }
}
