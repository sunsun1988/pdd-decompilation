package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LiveTipView extends ConstraintLayout {
    private final boolean p;
    private final TextView q;
    private final ImageView r;

    public LiveTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void s() {
        t(true);
    }

    private void u() {
        v(true);
    }

    public void n(int i) {
        if (i == 2) {
            s();
        } else if (i == 3) {
            u();
        } else if (i == 4) {
            w();
        } else {
            x();
        }
    }

    public void o(int i, int i2, boolean z) {
        if (i == 1) {
            if (i2 == 1) {
                if (this.p) {
                    t(!z);
                } else {
                    s();
                }
            } else if (i2 == 2) {
                if (this.p) {
                    v(!z);
                } else {
                    u();
                }
            } else {
                x();
            }
        } else if (i == 2) {
            y();
        } else {
            w();
        }
    }

    private void t(boolean z) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, ImString.getString((int) R.string.app_timeline_mall_live_red_envelop_title));
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 0);
            this.r.setImageResource(R.drawable.pdd_res_0x7f07040c);
            if (this.r.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.r.getLayoutParams();
                marginLayoutParams.leftMargin = ScreenUtil.dip2px(3.0f);
                marginLayoutParams.width = ScreenUtil.dip2px(14.0f);
                marginLayoutParams.height = ScreenUtil.dip2px(17.0f);
                this.r.setLayoutParams(marginLayoutParams);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 8);
    }

    private void v(boolean z) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, ImString.getString((int) R.string.app_timeline_mall_live_lottery_title));
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 0);
            com.xunmeng.pinduoduo.social.common.util.e.a(getContext()).load(ImString.getString((int) R.string.app_timeline_mall_live_lottery_icon)).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.r);
            if (this.r.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.r.getLayoutParams();
                marginLayoutParams.leftMargin = ScreenUtil.dip2px(2.0f);
                marginLayoutParams.width = ScreenUtil.dip2px(16.0f);
                marginLayoutParams.height = ScreenUtil.dip2px(16.0f);
                this.r.setLayoutParams(marginLayoutParams);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 8);
    }

    private void w() {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, ImString.getString((int) R.string.app_timeline_mall_live_end_title));
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 8);
    }

    private void x() {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, ImString.getString((int) R.string.app_timeline_mall_live_normal_title));
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 8);
    }

    private void y() {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, ImString.getString((int) R.string.app_timeline_live_order_goods_explain_title));
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 8);
    }

    public LiveTipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = com.xunmeng.pinduoduo.timeline.b.ap.at();
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c06dc, (ViewGroup) this, true);
        this.q = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09195a);
        this.r = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b0d);
    }
}
