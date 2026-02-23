package com.xunmeng.pinduoduo.timeline.redenvelope.view;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseRedPacketView extends FrameLayout {
    protected View D;
    protected View E;
    protected View F;
    protected View G;
    protected ImageView H;
    protected View I;
    protected final q J;
    private long b;

    public BaseRedPacketView(Context context) {
        this(context, null);
    }

    public BaseRedPacketView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected abstract void a(View view);

    protected abstract void e();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void f();

    protected abstract void g();

    protected abstract int getLayoutRes();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void K() {
        this.H.clearAnimation();
        com.xunmeng.pinduoduo.amui.popupwindow.c cVar = new com.xunmeng.pinduoduo.amui.popupwindow.c(this.H);
        cVar.i = -1257827;
        cVar.f6415a = ScreenUtil.dip2px(48.0f);
        cVar.h = -3985372;
        cVar.g = ScreenUtil.dip2px(4.0f);
        this.H.setImageResource(R.drawable.pdd_res_0x7f07045d);
        this.H.setOnClickListener(this.J);
    }

    protected final void L() {
        this.H.setBackgroundDrawable(null);
        this.H.setImageDrawable(getResources().getDrawable(R.drawable.pdd_res_0x7f07044f));
        ((AnimationDrawable) this.H.getDrawable()).start();
        this.H.setOnClickListener(null);
    }

    public long getTargetDialogDelayTime() {
        return Math.max(this.b - SystemClock.elapsedRealtime(), 0L);
    }

    public BaseRedPacketView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.J = new q() { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.view.BaseRedPacketView.1
            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view) {
                if (BaseRedPacketView.this.c()) {
                    BaseRedPacketView.this.L();
                    BaseRedPacketView.this.b = SystemClock.elapsedRealtime() + 1000;
                    BaseRedPacketView.this.e();
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view) {
                r.a(this, view);
            }
        };
        d(context);
    }

    private void d(Context context) {
        View inflate = LayoutInflater.from(context).inflate(getLayoutRes(), this);
        h(inflate);
        a(inflate);
    }

    private void h(View view) {
        this.D = view.findViewById(R.id.pdd_res_0x7f090fa2);
        this.E = view.findViewById(R.id.pdd_res_0x7f091ddf);
        this.G = view.findViewById(R.id.pdd_res_0x7f091de0);
        this.F = view.findViewById(R.id.pdd_res_0x7f091e2c);
        com.xunmeng.pinduoduo.timeline.redenvelope.d.a.a().o(true).k(-895679).n(true).j(ScreenUtil.dip2px(48.0f)).i(this.G);
        com.xunmeng.pinduoduo.timeline.redenvelope.d.a.a().o(false).k(-893620).n(false).j(ScreenUtil.dip2px(48.0f)).p(-3192778).q(ScreenUtil.dip2px(4.0f)).i(this.F);
        this.H = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b6e);
        K();
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090032);
        this.I = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.view.a

            /* renamed from: a  reason: collision with root package name */
            private final BaseRedPacketView f24475a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24475a.N(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24475a = this;
            }
        });
    }

    public final void M() {
        long targetDialogDelayTime = getTargetDialogDelayTime();
        if (targetDialogDelayTime <= 0) {
            f();
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).postDelayed("BaseRedPacketView#showOpenSucceedAnim", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.view.b

                /* renamed from: a  reason: collision with root package name */
                private final BaseRedPacketView f24476a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f24476a.f();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24476a = this;
                }
            }, targetDialogDelayTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(View view) {
        g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean c() {
        return true;
    }
}
