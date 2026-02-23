package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallCommentLabelView extends LinearLayout {
    private static final int c = ScreenUtil.dip2px(10.0f);
    private static final int d = ScreenUtil.dip2px(11.0f);
    private TextView e;
    private IconSVGView f;
    private GradientDrawable g;
    private int h;

    public MallCommentLabelView(Context context) {
        this(context, null);
    }

    public MallCommentLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public void b(boolean z, MallCombinationInfo.g gVar) {
        if (z) {
            this.e.setTextColor(-1);
            this.f.setTextColor(-1);
            setBackgroundDrawable(i(0));
            return;
        }
        if (!TextUtils.isEmpty(gVar.c())) {
            this.e.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.a(gVar.c(), "#e02e24"));
            this.f.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b("#25B513"));
        }
        String b = gVar.b();
        if (!TextUtils.isEmpty(b)) {
            setBackgroundDrawable(i(com.xunmeng.pinduoduo.x.a.c(b, -1)));
        }
    }

    private GradientDrawable i(int i) {
        if (this.g == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.g = gradientDrawable;
            gradientDrawable.setCornerRadius(ScreenUtil.dip2px(3.0f));
        }
        this.g.setColor(i);
        return this.g;
    }

    public void a(MallCombinationInfo.g gVar, boolean z) {
        boolean z2;
        try {
            this.e.setText(gVar.a());
            this.h = (int) (this.h + this.e.getPaint().measureText(gVar.a()) + c);
            int i = 0;
            if (gVar.d() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            IconSVGView iconSVGView = this.f;
            if (!z2) {
                i = 8;
            }
            iconSVGView.setVisibility(i);
            if (z2) {
                this.f.setText(gVar.d());
                this.h += d;
            }
            if (!TextUtils.isEmpty(gVar.c())) {
                this.e.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.a(gVar.c(), "#e02e24"));
                if (z2) {
                    this.f.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b("#25B513"));
                }
            }
            String b = gVar.b();
            if (!TextUtils.isEmpty(b)) {
                setBackgroundDrawable(i(com.xunmeng.pinduoduo.mall.c.ac.a(b, "#15e02e24")));
            }
        } catch (Exception e) {
            PLog.logE("MallCommentLabelView", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    public MallCommentLabelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = 0;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02e7, (ViewGroup) this, true);
        this.f = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f090c95);
        this.e = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090c97);
    }

    public int getLabelWidth() {
        return this.h;
    }
}
