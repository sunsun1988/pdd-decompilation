package com.xunmeng.pinduoduo.review.video.widght;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.xunmeng.pinduoduo.goods.utils.b;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.an;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NormalSeekBar extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    an f19903a;
    private boolean h;
    private SeekBar i;
    private com.xunmeng.pinduoduo.review.video.b.a j;
    private final a k;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<NormalSeekBar> f19904a;

        @Override // java.lang.Runnable
        public void run() {
            NormalSeekBar normalSeekBar = this.f19904a.get();
            if (!b.l(normalSeekBar)) {
                return;
            }
            normalSeekBar.m();
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).postDelayed("NormalSeekBar#updateProgress", normalSeekBar.k, 350L);
        }

        public a(NormalSeekBar normalSeekBar) {
            this.f19904a = new WeakReference<>(normalSeekBar);
        }
    }

    public NormalSeekBar(Context context) {
        this(context, null);
    }

    public NormalSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.xunmeng.pinduoduo.review.video.b.a aVar = this.j;
        if (aVar == null) {
            return;
        }
        long o = aVar.o();
        long p = aVar.p();
        int i = 0;
        if (p > 0) {
            i = (int) ((o * 1000) / p);
            this.i.setProgress(i);
        }
        if (i >= 90 || p - ((i * p) / 100) < 1000) {
            i = 100;
        }
        this.i.setSecondaryProgress(i * 10);
    }

    public void b(View view) {
        ViewParent parent;
        if (view == null || view == (parent = getParent())) {
            return;
        }
        if (parent != null) {
            ((ViewGroup) parent).removeView(this);
        }
        if (view instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            ((FrameLayout) view).addView(this, layoutParams);
        } else if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(12);
            ((RelativeLayout) view).addView(this, layoutParams2);
        } else if (view instanceof ConstraintLayout) {
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams3.bottomToBottom = 0;
            ((ConstraintLayout) view).addView(this, layoutParams3);
        } else {
            ((ViewGroup) view).addView(this, new ViewGroup.LayoutParams(-1, -2));
        }
    }

    public void c() {
        if (this.h) {
            return;
        }
        this.h = true;
        setVisibility(0);
        this.f19903a = ThreadPool.getInstance().postTaskWithView(this, ThreadBiz.Goods, "NormalSeekBar#show", this.k);
    }

    public void d() {
        if (this.h) {
            if (this.f19903a != null) {
                ThreadPool.getInstance().removeCallbacksWithView(this, this.f19903a);
            }
            setVisibility(8);
            this.h = false;
        }
    }

    public void e() {
        if (this.f19903a != null) {
            ThreadPool.getInstance().removeCallbacksWithView(this, this.f19903a);
        }
        setVisibility(8);
        this.h = false;
        this.j = null;
    }

    public NormalSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = new a(this);
        l(context, attributeSet);
    }

    private void l(Context context, AttributeSet attributeSet) {
        SeekBar seekBar = (SeekBar) LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c044f, this).findViewById(R.id.pdd_res_0x7f0914b5);
        this.i = seekBar;
        seekBar.setProgress(0);
        this.i.setMax(1000);
        this.i.setPadding(0, 0, 0, 0);
        setVisibility(8);
    }

    public void setController(com.xunmeng.pinduoduo.review.video.b.a aVar) {
        this.j = aVar;
    }
}
