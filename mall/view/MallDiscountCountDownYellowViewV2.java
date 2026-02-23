package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.mall.widget.MallCountDownTextView;
import com.xunmeng.pinduoduo.mall.widget.f;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallDiscountCountDownYellowViewV2 extends FrameLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public MallDiscountCountDownYellowView f17879a;
    public TextView b;
    private Context m;
    private TextView n;
    private TextView o;
    private ViewGroup p;
    private boolean q;
    private WeakReference<BaseFragment> r;
    private MallCombinationInfo.d s;
    private String t;
    private f.a u;

    public MallDiscountCountDownYellowViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static Pair<List<CharSequence>, ai.a> x(List<ai.a> list, TextView textView, TextView textView2) {
        ai.a aVar;
        if (list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return null;
        }
        int i = 0;
        while (true) {
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                aVar = (ai.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (aVar != null && aVar.n() == 2) {
                    break;
                }
                i++;
            } else {
                aVar = null;
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return null;
        }
        return new Pair<>(Arrays.asList(com.xunmeng.pinduoduo.mall.n.e.a(textView, list.subList(0, i)), com.xunmeng.pinduoduo.mall.n.e.a(textView2, list.subList(i, com.xunmeng.pinduoduo.aop_defensor.l.u(list)))), aVar);
    }

    public boolean e() {
        setHeight(-2);
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (TextUtils.isEmpty(this.t)) {
            g();
            return false;
        }
        if (!TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.g(MallDiscountCountDownYellowView.b, this.t))) {
            Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.g(MallCountDownTextView.f17962a, this.t);
            if (l != null && com.xunmeng.pinduoduo.aop_defensor.p.c(l) < System.currentTimeMillis()) {
                g();
            } else {
                MallDiscountCountDownYellowView mallDiscountCountDownYellowView = this.f17879a;
                if (mallDiscountCountDownYellowView != null) {
                    if (mallDiscountCountDownYellowView.f17877a == null) {
                        g();
                        return false;
                    }
                    setVisibility(0);
                    this.f17879a.setWholeJiaGou(true);
                    this.f17879a.setVisibility(0);
                    return true;
                }
            }
        } else {
            g();
        }
        return false;
    }

    public boolean f() {
        setHeight(-2);
        if (com.xunmeng.pinduoduo.mall.widget.f.f(this.t).m()) {
            g();
            return false;
        }
        setVisibility(0);
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
            return true;
        }
        return true;
    }

    public void g() {
        setHeight(0);
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (!TextUtils.isEmpty(this.t)) {
            com.xunmeng.pinduoduo.mall.widget.f.f(this.t).t(this.m);
        }
        this.q = true;
        MallCombinationInfo.d dVar = this.s;
        if (dVar != null && dVar.d != null) {
            CharSequence a2 = com.xunmeng.pinduoduo.mall.n.e.a(this.n, this.s.d.c);
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, a2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, com.pushsdk.a.d);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, com.pushsdk.a.d);
        }
    }

    public void c(MallCombinationInfo mallCombinationInfo, BaseFragment baseFragment, final String str, boolean z) {
        MallDiscountCountDownYellowView mallDiscountCountDownYellowView;
        if (baseFragment == null || TextUtils.isEmpty(str)) {
            return;
        }
        WeakReference<BaseFragment> weakReference = new WeakReference<>(baseFragment);
        this.r = weakReference;
        MallDiscountCountDownYellowView mallDiscountCountDownYellowView2 = this.f17879a;
        if (mallDiscountCountDownYellowView2 != null) {
            mallDiscountCountDownYellowView2.setBaseFragment(weakReference);
        }
        this.t = str;
        if (mallCombinationInfo == null) {
            setVisibility(8);
            return;
        }
        this.s = mallCombinationInfo.mallBrowseCouponInfo;
        d();
        if (z && mallCombinationInfo.getJiaGouReductionInfo() != null && (mallDiscountCountDownYellowView = this.f17879a) != null) {
            mallDiscountCountDownYellowView.setWholeJiaGou(true);
            this.f17879a.setMallId(str);
            this.f17879a.c(mallCombinationInfo.getJiaGouReductionInfo(), str);
            this.f17879a.setOnCountDownFinishCallback(new Runnable() { // from class: com.xunmeng.pinduoduo.mall.view.MallDiscountCountDownYellowViewV2.3
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.mall.widget.f f = com.xunmeng.pinduoduo.mall.widget.f.f(str);
                    List<WeakReference<View>> list = f.e;
                    int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
                    for (int i = 0; i < u; i++) {
                        WeakReference weakReference2 = (WeakReference) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                        if (weakReference2 != null && (weakReference2.get() instanceof MallDiscountCountDownYellowViewV2)) {
                            View view = (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c((WeakReference) com.xunmeng.pinduoduo.mall.c.r.a(f.d, i)).h(l.f17940a).j(null);
                            if (MallDiscountCountDownYellowViewV2.this.p != null && MallDiscountCountDownYellowViewV2.this.p.getVisibility() == 8) {
                                com.xunmeng.pinduoduo.mall.widget.f.l(view);
                            }
                        }
                    }
                }
            });
        }
        Context context = this.m;
        if (context != null) {
            NewEventTrackerUtils.with(context).pageElSn(5366378).impr().track();
        }
    }

    public void d() {
        Pair<List<CharSequence>, ai.a> x;
        if (this.s != null) {
            com.xunmeng.pinduoduo.mall.widget.f f = com.xunmeng.pinduoduo.mall.widget.f.f(this.t);
            if (f.m()) {
                ViewGroup viewGroup = this.p;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                    return;
                }
                return;
            }
            f.s(this.u);
            if (this.s.d != null && (x = x(this.s.d.b, this.n, this.o)) != null && x.first != null && x.second != null) {
                List<CharSequence> list = x.first;
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 2) {
                    setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
                    if (f.n() > 0) {
                        com.xunmeng.pinduoduo.mall.c.o.a(this.o, 0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, String.valueOf(f.n()));
                        this.b.setTextSize(1, com.xunmeng.pinduoduo.basekit.commonutil.b.g(x.second.m(), 14.0f));
                        this.b.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(x.second.l()));
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1));
                        return;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, com.pushsdk.a.d);
                    v();
                    return;
                }
                setVisibility(8);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WeakReference<BaseFragment> weakReference;
        if (this.q && (weakReference = this.r) != null) {
            com.xunmeng.pinduoduo.mall.m.d.y(weakReference, this.s, this.t, new com.xunmeng.android_ui.red_packet.a() { // from class: com.xunmeng.pinduoduo.mall.view.MallDiscountCountDownYellowViewV2.2
                @Override // com.xunmeng.android_ui.red_packet.a
                public void c() {
                    com.xunmeng.pinduoduo.mall.widget.f.f(MallDiscountCountDownYellowViewV2.this.t).k();
                }

                @Override // com.xunmeng.android_ui.red_packet.a
                public void a() {
                }

                @Override // com.xunmeng.android_ui.red_packet.a
                public void b() {
                }

                @Override // com.xunmeng.android_ui.red_packet.a
                public void d() {
                }
            });
        }
    }

    public void setMallId(String str) {
        this.t = str;
        MallDiscountCountDownYellowView mallDiscountCountDownYellowView = this.f17879a;
        if (mallDiscountCountDownYellowView != null) {
            mallDiscountCountDownYellowView.setMallId(str);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        MallCombinationInfo.d dVar = this.s;
        if (dVar != null && dVar.d == null) {
            super.setVisibility(8);
        } else {
            super.setVisibility(i);
        }
    }

    public MallDiscountCountDownYellowViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = false;
        this.u = new f.a() { // from class: com.xunmeng.pinduoduo.mall.view.MallDiscountCountDownYellowViewV2.1
            @Override // com.xunmeng.pinduoduo.mall.widget.f.a
            public void b(int i2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(MallDiscountCountDownYellowViewV2.this.b, String.valueOf(i2));
            }

            @Override // com.xunmeng.pinduoduo.mall.widget.f.a
            public void c() {
                MallDiscountCountDownYellowViewV2.this.v();
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_id", MallDiscountCountDownYellowViewV2.this.t);
                if (MallDiscountCountDownYellowViewV2.this.s != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "activity_sn", MallDiscountCountDownYellowViewV2.this.s.c);
                }
                HttpCall.get().method("get").tag(com.xunmeng.pinduoduo.arch.foundation.b.f.c(MallDiscountCountDownYellowViewV2.this.r).h(k.f17939a).j(null)).url(com.xunmeng.pinduoduo.mall.c.ah.M(hashMap)).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CommonCallback<String>() { // from class: com.xunmeng.pinduoduo.mall.view.MallDiscountCountDownYellowViewV2.1.1
                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: b */
                    public void onResponseSuccess(int i2, String str) {
                    }
                }).build().execute();
            }
        };
        this.m = context;
        w(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02f2, (ViewGroup) this, true));
    }

    private void setHeight(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
            setLayoutParams(layoutParams);
        }
    }

    private void w(View view) {
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091826);
        this.f17879a = (MallDiscountCountDownYellowView) view.findViewById(R.id.pdd_res_0x7f091f09);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091823);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f090560);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090e27);
        this.p = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
    }
}
