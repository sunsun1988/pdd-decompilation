package com.xunmeng.pinduoduo.app_mall_video.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_mall_video.e.d;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a implements d {

    /* renamed from: a  reason: collision with root package name */
    Context f7583a;
    View b;
    SeekBar c;
    com.xunmeng.pinduoduo.app_mall_video.e.a d;
    public boolean e = false;
    final Runnable f = new RunnableC0406a();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_mall_video.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class RunnableC0406a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<a> f7584a;

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.f7584a.get();
            if (aVar != null && aVar.b != null && aVar.e) {
                aVar.h();
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Mall).postDelayed("AbstractMediaController#ProgressRunnable#run", aVar.f, 250L);
            }
        }

        private RunnableC0406a(a aVar) {
            this.f7584a = new WeakReference<>(aVar);
        }
    }

    abstract void n(Context context);

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.d
    public void g() {
        View view = this.b;
        if (view != null && !this.e) {
            this.e = true;
            l.T(view, 0);
            ThreadPool.getInstance().uiTaskWithView(this.b, ThreadBiz.Mall, "AbstractMediaController#show", this.f);
        }
    }

    void h() {
        com.xunmeng.pinduoduo.app_mall_video.e.a aVar = this.d;
        if (aVar == null) {
            return;
        }
        int currentPosition = aVar.getCurrentPosition();
        int duration = this.d.getDuration();
        SeekBar seekBar = this.c;
        if (seekBar != null) {
            if (duration > 0) {
                seekBar.setProgress((int) ((currentPosition * 1000) / duration));
            }
            int bufferPercentage = this.d.getBufferPercentage();
            if (bufferPercentage >= 90 || duration - ((duration * bufferPercentage) / 100) < 1000) {
                bufferPercentage = 100;
            }
            this.c.setSecondaryProgress(bufferPercentage * 10);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.d
    public void i() {
        if (this.b != null && this.e) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Mall).removeCallbacks(this.f);
            l.T(this.b, 8);
            this.e = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.d
    public void j(View view) {
        if (view == null) {
            return;
        }
        View view2 = this.b;
        if (view2 != null && view == view2.getParent()) {
            return;
        }
        n(this.f7583a);
        if (view instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            ((FrameLayout) view).addView(this.b, layoutParams);
        } else if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(12);
            ((RelativeLayout) view).addView(this.b, layoutParams2);
        } else if (view instanceof ViewGroup) {
            ((ViewGroup) view).addView(this.b, new ViewGroup.LayoutParams(-1, -2));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.d
    public void k(boolean z) {
        SeekBar seekBar = this.c;
        if (seekBar != null) {
            seekBar.setEnabled(z);
        }
        View view = this.b;
        if (view != null) {
            view.setEnabled(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.d
    public void m() {
        if (this.b == null) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Mall).removeCallbacks(this.f);
        l.T(this.b, 8);
        this.e = false;
        ViewParent parent = this.b.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.b);
        }
        this.b = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context) {
        this.f7583a = context;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.d
    public void l(com.xunmeng.pinduoduo.app_mall_video.e.a aVar) {
        this.d = aVar;
    }
}
