package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CountDownTextView extends TextView {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f26179a = AbTest.instance().isFlowControl("ab_base_ui_enable_quit_handler_thread_5700", false);
    private long b;
    private long c;
    private CountDownListener d;
    private PddHandler e;
    private a f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a implements PddHandler.b {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<CountDownTextView> f26180a;
        private long e;

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            final CountDownTextView countDownTextView = this.f26180a.get();
            if (countDownTextView != null && message.what == 0) {
                final long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
                ThreadPool.getInstance().getMainHandler(ThreadBiz.PddUI).post("CountDownTextView#handleMessage", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.widget.CountDownTextView.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CountDownTextView countDownTextView2 = countDownTextView;
                        if (countDownTextView2 != null) {
                            countDownTextView2.countDown(a.this.e, c);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.threadpool.an
                    public String getSubName() {
                        return ao.a(this);
                    }

                    @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                    public boolean isNoLog() {
                        return z.a(this);
                    }
                });
            }
        }

        public a(CountDownTextView countDownTextView) {
            this.f26180a = new WeakReference<>(countDownTextView);
        }

        public void c(long j) {
            if (!b(j)) {
                j *= 1000;
            }
            this.e = j;
        }

        public boolean b(long j) {
            if (j / 31536000000L > 0) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void countDown(long j, long j2) {
        if (j <= j2) {
            CountDownListener countDownListener = this.d;
            if (countDownListener != null) {
                countDownListener.onFinish();
            }
            stop();
            return;
        }
        start(this.c);
        CountDownListener countDownListener2 = this.d;
        if (countDownListener2 != null) {
            countDownListener2.onTick(j, j2);
        }
    }

    public void hide() {
        setVisibility(8);
    }

    public void start(long j) {
        if (j != -1 && this.b > 0) {
            PddHandler pddHandler = this.e;
            if (pddHandler == null || !pddHandler.hasMessages(0)) {
                if (this.f == null) {
                    this.f = new a(this);
                }
                if (this.e == null) {
                    this.e = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, this.f);
                }
                this.c = j;
                setVisibility(0);
                this.f.c(j);
                this.e.sendEmptyMessageDelayed("CountDownTextView#start", 0, this.b);
            }
        }
    }

    public void start(long j, long j2) {
        if (j != -1 && j2 > 0) {
            PddHandler pddHandler = this.e;
            if (pddHandler == null || !pddHandler.hasMessages(0)) {
                if (this.f == null) {
                    this.f = new a(this);
                }
                if (this.e == null) {
                    this.e = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, (PddHandler.b) this.f, true);
                }
                this.c = j;
                this.b = j2;
                setVisibility(0);
                this.f.c(j);
                this.e.sendEmptyMessage("CountDownTextView#start", 0);
            }
        }
    }

    @Deprecated
    public void stop() {
        PddHandler pddHandler = this.e;
        if (pddHandler != null && pddHandler.hasMessages(0)) {
            this.e.removeMessages(0);
            if (f26179a) {
                this.e = null;
            }
        }
    }

    public void stopResetInterval() {
        this.b = 0L;
        PddHandler pddHandler = this.e;
        if (pddHandler != null && pddHandler.hasMessages(0)) {
            this.e.removeMessages(0);
            if (f26179a) {
                this.e = null;
            }
        }
    }

    public CountDownTextView(Context context) {
        super(context);
        this.b = 0L;
        this.c = -1L;
    }

    public CountDownTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0L;
        this.c = -1L;
    }

    public CountDownTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 0L;
        this.c = -1L;
    }

    public CountDownTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b = 0L;
        this.c = -1L;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        start(this.c);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            start(this.c);
        } else {
            stop();
        }
    }

    public void setCountDownListener(CountDownListener countDownListener) {
        this.d = countDownListener;
    }
}
