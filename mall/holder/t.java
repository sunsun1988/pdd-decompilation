package com.xunmeng.pinduoduo.mall.holder;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t extends RecyclerView.ViewHolder {
    private TextView d;
    private ImageView e;
    private com.xunmeng.pinduoduo.mall.a.f f;
    private GradientDrawable g;
    private final boolean h;

    private void i(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (z) {
            layoutParams.width = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(36.0f);
        } else {
            layoutParams.width = (ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(39.0f)) / 2;
        }
        this.itemView.setLayoutParams(layoutParams);
    }

    public GradientDrawable a(String str, boolean z, boolean z2) {
        float f;
        if (this.g == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.g = gradientDrawable;
            gradientDrawable.setCornerRadius(ScreenUtil.dip2px(4.0f));
        }
        GradientDrawable gradientDrawable2 = this.g;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        int i = -1;
        gradientDrawable2.setStroke(ScreenUtil.dip2px(f), com.xunmeng.pinduoduo.x.a.c(str, -1));
        GradientDrawable gradientDrawable3 = this.g;
        if (gradientDrawable3 != null) {
            if (z2) {
                i = com.xunmeng.pinduoduo.mall.c.ac.b("#FDF3F2");
            }
            gradientDrawable3.setColor(i);
        }
        return this.g;
    }

    public void b(final MallPageGoods.MallPrioritySortInfo mallPrioritySortInfo, final int i, final int i2, boolean z) {
        int i3;
        if (mallPrioritySortInfo == null) {
            return;
        }
        final boolean isNeedTick = mallPrioritySortInfo.isNeedTick();
        ImageView imageView = this.e;
        if (isNeedTick) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i3);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, mallPrioritySortInfo.getText());
        this.d.setTypeface(Typeface.defaultFromStyle(isNeedTick ? 1 : 0));
        if (!TextUtils.isEmpty(mallPrioritySortInfo.getColor())) {
            try {
                this.d.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.a(mallPrioritySortInfo.getColor(), "#e02e24"));
                this.itemView.setBackgroundDrawable(a(mallPrioritySortInfo.getColor(), isNeedTick, false));
            } catch (Exception unused) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073Ul", "0");
            }
        }
        this.itemView.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.mall.holder.t.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        t.this.itemView.setBackgroundDrawable(t.this.a(mallPrioritySortInfo.getColor(), isNeedTick, false));
                    }
                } else {
                    t.this.itemView.setBackgroundDrawable(t.this.a(mallPrioritySortInfo.getColor(), isNeedTick, true));
                }
                return false;
            }
        });
        this.itemView.setOnClickListener(new View.OnClickListener(this, isNeedTick, mallPrioritySortInfo, i, i2) { // from class: com.xunmeng.pinduoduo.mall.holder.u

            /* renamed from: a  reason: collision with root package name */
            private final t f17753a;
            private final boolean b;
            private final MallPageGoods.MallPrioritySortInfo c;
            private final int d;
            private final int e;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17753a.c(this.b, this.c, this.d, this.e, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17753a = this;
                this.b = isNeedTick;
                this.c = mallPrioritySortInfo;
                this.d = i;
                this.e = i2;
            }
        });
        i(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(boolean z, MallPageGoods.MallPrioritySortInfo mallPrioritySortInfo, int i, int i2, View view) {
        String condition;
        com.xunmeng.pinduoduo.mall.a.f fVar = this.f;
        if (fVar != null) {
            if (z) {
                condition = com.pushsdk.a.d;
            } else {
                condition = mallPrioritySortInfo.getCondition();
            }
            fVar.k(condition, i, i2);
        }
    }

    public t(View view, com.xunmeng.pinduoduo.mall.a.f fVar, boolean z) {
        super(view);
        this.h = false;
        this.f = fVar;
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f09125b);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f09125c);
        i(z);
    }
}
