package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.widget.MallCountDownTextView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallDiscountCountDownYellowView extends FrameLayout implements View.OnClickListener {
    public static final ConcurrentHashMap<String, CharSequence> b = new ConcurrentHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    public MallCombinationInfo.b f17877a;
    private Context k;
    private TextView l;
    private TextView m;
    private MallCountDownTextView n;
    private LinearLayout o;
    private View p;
    private boolean q;
    private boolean r;
    private boolean s;
    private Runnable t;
    private String u;
    private WeakReference<BaseFragment> v;

    public MallDiscountCountDownYellowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void c(MallCombinationInfo.b bVar, String str) {
        this.u = str;
        if (bVar != null && !TextUtils.isEmpty(com.xunmeng.pinduoduo.mall.c.ae.o(bVar.e()))) {
            this.f17877a = bVar;
            setVisibility(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            SpannableStringBuilder o = com.xunmeng.pinduoduo.mall.c.ae.o(bVar.e());
            if (!TextUtils.isEmpty(o)) {
                com.xunmeng.pinduoduo.aop_defensor.l.J(b, str, o);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, o);
            if (this.o != null) {
                if (bVar.f17542a == 1) {
                    this.o.setGravity(3);
                } else if (bVar.f17542a == 3) {
                    this.o.setGravity(5);
                } else {
                    this.o.setGravity(17);
                }
            }
            if (this.p != null) {
                if (bVar.c != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 8);
                }
            }
            if (bVar.d() != 0) {
                com.xunmeng.pinduoduo.mall.c.o.a(this.m, 0);
                long currentTimeMillis = System.currentTimeMillis();
                this.n.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallDiscountCountDownYellowView.1
                    @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                    public void onFinish() {
                        super.onFinish();
                        MallDiscountCountDownYellowView.this.setVisibility(8);
                        MallDiscountCountDownYellowView.this.f17877a = null;
                        MallDiscountCountDownYellowView.this.q = true;
                        if (MallDiscountCountDownYellowView.this.t != null) {
                            MallDiscountCountDownYellowView.this.t.run();
                        }
                        MallDiscountCountDownYellowView.this.e();
                    }

                    @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                    public void onTick(long j, long j2) {
                        super.onTick(j, j2);
                        MallDiscountCountDownYellowView.this.n.setText(MallDiscountCountDownYellowView.this.x(j, j2));
                    }
                });
                this.n.b(str, currentTimeMillis + (bVar.d() * 1000), 1000L);
            } else {
                com.xunmeng.pinduoduo.mall.c.o.a(this.m, 8);
            }
            NewEventTrackerUtils.with(this.k).pageElSn(5366378).impr().track();
            return;
        }
        setVisibility(8);
    }

    public void d(String str, long j) {
        this.u = str;
        this.n.stopResetInterval();
        long currentTimeMillis = System.currentTimeMillis() + (j * 1000);
        com.xunmeng.pinduoduo.aop_defensor.l.J(MallCountDownTextView.f17962a, str, Long.valueOf(currentTimeMillis));
        this.n.b(str, currentTimeMillis, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        WeakReference<BaseFragment> weakReference = this.v;
        if (weakReference != null) {
            BaseFragment baseFragment = (BaseFragment) com.xunmeng.pinduoduo.arch.foundation.b.f.c(weakReference).h(j.f17938a).j(null);
            if (baseFragment instanceof MallFragment) {
                MallFragment mallFragment = (MallFragment) baseFragment;
                if (mallFragment.C != null) {
                    mallFragment.C.scrollBy(1, 1);
                }
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (!this.q && this.f17877a != null && (this.s || this.r)) {
            super.setVisibility(i);
        } else {
            super.setVisibility(8);
        }
    }

    public MallDiscountCountDownYellowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = null;
        this.k = context;
        w(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02f1, (ViewGroup) this, true));
    }

    private void w(View view) {
        view.setOnClickListener(this);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f091825);
        this.n = (MallCountDownTextView) view.findViewById(R.id.pdd_res_0x7f091822);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f09055f);
        this.o = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fbf);
        this.p = view.findViewById(R.id.pdd_res_0x7f091824);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String x(long j, long j2) {
        return com.xunmeng.pinduoduo.mall.c.n.d(j, j2);
    }

    public void e() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "MallFragment#showMallInfoView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.view.i

            /* renamed from: a  reason: collision with root package name */
            private final MallDiscountCountDownYellowView f17937a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17937a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17937a = this;
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View view2;
        WeakReference<BaseFragment> weakReference;
        BaseFragment baseFragment;
        FragmentActivity activity;
        MallCombinationInfo.b bVar;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (view2 = this.p) != null && view2.getVisibility() == 0 && (weakReference = this.v) != null && (baseFragment = weakReference.get()) != null && (activity = baseFragment.getActivity()) != null && (bVar = this.f17877a) != null) {
            com.xunmeng.pinduoduo.mall.g.a.g(activity, bVar.c);
        }
    }

    public void setBaseFragment(WeakReference<BaseFragment> weakReference) {
        this.v = weakReference;
    }

    public void setMallId(String str) {
        this.u = str;
    }

    public void setOnCountDownFinishCallback(Runnable runnable) {
        this.t = runnable;
    }

    public void setPartJiaGou(boolean z) {
        this.r = z;
    }

    public void setWholeJiaGou(boolean z) {
        this.s = z;
    }
}
