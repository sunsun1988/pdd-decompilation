package com.xunmeng.pinduoduo.app_favorite_mall.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.support.constraint.ConstraintLayout;
import android.support.v4.view.u;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.f.t;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.r;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecPinLabelView extends LinearLayout {
    private static final int b = ScreenUtil.dip2px(8.0f);
    private static final int c = ScreenUtil.dip2px(1.0f);
    private static final int d = ScreenUtil.dip2px(4.0f);
    private static final int e = ScreenUtil.dip2px(10.0f);
    private static final int f = ScreenUtil.dip2px(13.0f);
    private static final int g = ScreenUtil.dip2px(17.0f);
    private RecPinHeadView[] h;
    private TextView i;

    public void a(FavoriteMallInfo.i iVar) {
        PaintDrawable paintDrawable;
        int i;
        t.b(this.h, iVar.b());
        if (!TextUtils.isEmpty(iVar.c())) {
            this.i.setVisibility(0);
            l.O(this.i, iVar.c());
            this.i.setTextColor(r.b(iVar.d(), -2085340));
            Drawable background = this.i.getBackground();
            if (background instanceof PaintDrawable) {
                paintDrawable = (PaintDrawable) background;
            } else {
                paintDrawable = new PaintDrawable();
            }
            int i2 = c;
            paintDrawable.setCornerRadius(i2);
            paintDrawable.getPaint().setColor(r.b(iVar.e(), 350236196));
            u.U(this.i, paintDrawable);
            int u = l.u(iVar.b());
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.i.getLayoutParams();
            if (u == 0) {
                layoutParams.leftMargin = 0;
                i = e;
            } else if (u == 1) {
                layoutParams.leftMargin = b;
                i = f;
            } else {
                layoutParams.leftMargin = f;
                i = g;
            }
            this.i.setPadding(Math.max(i, 0), i2, d, i2);
            this.i.setLayoutParams(layoutParams);
            return;
        }
        this.i.setVisibility(8);
    }

    public RecPinLabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j(context);
    }

    public RecPinLabelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        j(context);
    }

    private void j(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0226, (ViewGroup) this, true);
        this.h = new RecPinHeadView[]{(RecPinHeadView) findViewById(R.id.pdd_res_0x7f09094b), (RecPinHeadView) findViewById(R.id.pdd_res_0x7f09094c)};
        this.i = (TextView) findViewById(R.id.pdd_res_0x7f09192a);
    }
}
