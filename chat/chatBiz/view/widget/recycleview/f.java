package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.view.utils.ViewWrapper;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends RecyclerView.ViewHolder {
    private ImageView l;
    private Animation m;
    private int n;
    private int o;

    public void d(int i) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wf\u0005\u0007%d", "0", Integer.valueOf(i));
        this.o = i;
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.height = i;
        this.itemView.setLayoutParams(layoutParams);
    }

    public void i(int i) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wz\u0005\u0007%d", "0", Integer.valueOf(i));
        this.o = i;
    }

    public static f a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new f(layoutInflater.inflate(R.layout.pdd_res_0x7f0c014d, viewGroup, false));
    }

    private int p() {
        int i = this.n;
        if (i != 1 && i != 3) {
            return this.o + 1;
        }
        return h();
    }

    public void b(float f) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        float f2 = layoutParams.height + f;
        if (f2 > h()) {
            k(3);
        }
        if (this.o > 0) {
            int i = layoutParams.height;
            int i2 = this.o;
            if (i >= i2) {
                if (f2 < i2) {
                    f2 = i2;
                }
                layoutParams.height = (int) f2;
                this.itemView.setLayoutParams(layoutParams);
            }
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        layoutParams.height = (int) f2;
        this.itemView.setLayoutParams(layoutParams);
    }

    public void c(int i) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (i >= layoutParams.height) {
            return;
        }
        layoutParams.height = i;
        this.itemView.setLayoutParams(layoutParams);
    }

    public void e(int i) {
        if (i == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        int i2 = layoutParams.height + i;
        this.o = i2;
        layoutParams.height = i2;
        this.itemView.setLayoutParams(layoutParams);
    }

    public int f() {
        return this.itemView.getLayoutParams().height;
    }

    public void g() {
        this.itemView.getLayoutParams().height = h();
    }

    public int h() {
        return ScreenUtil.dip2px(40.0f) + this.o;
    }

    public void k(int i) {
        int i2 = this.n;
        if (i2 != i && i2 != 2) {
            this.n = i;
            if (this.l.getAnimation() != null && !this.l.getAnimation().hasEnded()) {
                this.l.getAnimation().cancel();
            }
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            l.U(this.l, 0);
                            return;
                        }
                        return;
                    }
                    this.n = 2;
                    this.l.setImageResource(0);
                    l.U(this.l, 4);
                    return;
                }
                l.U(this.l, 0);
                this.l.startAnimation(this.m);
                return;
            }
            l.U(this.l, 4);
        }
    }

    public f(View view) {
        super(view);
        this.o = 0;
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f0912f2);
        this.l = imageView;
        l.U(imageView, 4);
        this.m = AnimationUtils.loadAnimation(view.getContext(), R.anim.pdd_res_0x7f01002c);
    }

    public void j() {
        int f = f();
        int p = p();
        if (f > p) {
            ObjectAnimator ofInt = ObjectAnimator.ofInt(new ViewWrapper(this.itemView), "height", f, p);
            ofInt.setDuration(400L);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.f.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (f.this.f() < f.this.h()) {
                        f.this.k(0);
                    }
                }
            });
            ofInt.start();
        }
    }
}
