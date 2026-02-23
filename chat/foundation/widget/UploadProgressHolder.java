package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class UploadProgressHolder extends FrameLayout {
    private ImageView c;
    private TextView d;

    public UploadProgressHolder(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UploadProgressHolder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e(context);
    }

    private void e(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c015f, (ViewGroup) null);
        this.c = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090bab);
        this.d = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a3e);
        addView(inflate, new ViewGroup.LayoutParams(-1, -1));
    }

    public void a() {
        Animation animation;
        if (getVisibility() == 0 && (animation = this.c.getAnimation()) != null) {
            animation.cancel();
        }
    }

    public void b() {
        if (getVisibility() == 0) {
            a();
            setVisibility(4);
        }
    }

    public void setProgress(int i) {
        Context context;
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        Animation animation = this.c.getAnimation();
        if (animation == null && (context = this.c.getContext()) != null) {
            animation = AnimationUtils.loadAnimation(context, R.anim.pdd_res_0x7f01002c);
        }
        if (animation != null && (!animation.hasStarted() || animation.hasEnded())) {
            this.c.startAnimation(animation);
        }
        TextView textView = this.d;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, i + "%");
    }
}
