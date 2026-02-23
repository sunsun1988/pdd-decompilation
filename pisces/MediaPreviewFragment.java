package com.xunmeng.pinduoduo.pisces;

import android.arch.lifecycle.Observer;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.BarUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.pisces.model.PiscesViewModel;
import com.xunmeng.pinduoduo.pisces.widget.SelectBottomContainer;
import com.xunmeng.pinduoduo.widget.CustomViewPager;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MediaPreviewFragment extends PDDFragment implements ViewPager.OnPageChangeListener, View.OnClickListener {
    private CustomViewPager j;
    private FlexibleIconView k;
    private ImageView l;
    private SelectBottomContainer m;
    private PiscesViewModel n;
    private com.xunmeng.pinduoduo.pisces.a.d o;
    private boolean p;
    private List<MediaEntity> q;

    private void s(int i) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nh\u0005\u0007%s", "0", Integer.valueOf(i));
        if (this.n == null) {
            return;
        }
        List<MediaEntity> list = this.q;
        if (list != null && !list.isEmpty()) {
            if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
                this.n.n((MediaEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i), getActivity());
                return;
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074nA\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)));
                return;
            }
        }
        d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(List<MediaEntity> list, int i) {
        if (list != null && !list.isEmpty()) {
            List<MediaEntity> list2 = this.q;
            if (list2 != null && !list2.isEmpty()) {
                if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
                    d(list.contains((MediaEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i)));
                    return;
                } else {
                    d(false);
                    return;
                }
            }
            d(false);
            return;
        }
        d(false);
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(final int i) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074o0\u0005\u0007%s", "0", Integer.valueOf(i));
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.n).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, i) { // from class: com.xunmeng.pinduoduo.pisces.f
            private final MediaPreviewFragment b;
            private final int c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.e(this.c, (PiscesViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = i;
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).f(g.b);
    }

    public void b() {
        PiscesViewModel piscesViewModel = this.n;
        if (piscesViewModel == null) {
            return;
        }
        piscesViewModel.e().observe(this, new Observer<List<MediaEntity>>() { // from class: com.xunmeng.pinduoduo.pisces.MediaPreviewFragment.1
            @Override // android.arch.lifecycle.Observer
            /* renamed from: b */
            public void onChanged(List<MediaEntity> list) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074mT\u0005\u0007%s", "0", list);
                Integer value = MediaPreviewFragment.this.n.f().getValue();
                if (value != null && com.xunmeng.pinduoduo.aop_defensor.p.b(value) >= 0) {
                    MediaPreviewFragment.this.t(list, com.xunmeng.pinduoduo.aop_defensor.p.b(value));
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074mU\u0005\u0007%s", "0", value);
                }
            }
        });
        this.n.f().observe(this, new Observer<Integer>() { // from class: com.xunmeng.pinduoduo.pisces.MediaPreviewFragment.2
            @Override // android.arch.lifecycle.Observer
            /* renamed from: b */
            public void onChanged(Integer num) {
                PLog.logI("MediaPreviewFragment", "getCurrentIndex changed position is " + num, "0");
                if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) >= 0) {
                    MediaPreviewFragment.this.j.setCurrentItem(com.xunmeng.pinduoduo.aop_defensor.p.b(num), false);
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074ni\u0005\u0007%s", "0", num);
                }
            }
        });
    }

    public List<MediaEntity> c() {
        return this.n.a().getValue();
    }

    public void d(boolean z) {
        int i;
        ImageView imageView = this.l;
        if (imageView != null && imageView.getVisibility() != 8) {
            PLog.logI("MediaPreviewFragment", "setIconSelected selected is " + z + ", selectedMode is " + z, "0");
            ImageView imageView2 = this.l;
            if (z) {
                i = R.drawable.pdd_res_0x7f070361;
            } else {
                i = R.drawable.pdd_res_0x7f07035d;
            }
            imageView2.setImageResource(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i, PiscesViewModel piscesViewModel) {
        t(this.n.e().getValue(), i);
        this.n.f().setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.pisces.a.q f(com.xunmeng.pinduoduo.pisces.a.d dVar) {
        return dVar.b(this.j.getCurrentItem());
    }

    private void r(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (this.p) {
                BarUtils.n(activity.getWindow(), 0);
                ((ViewGroup.MarginLayoutParams) view.findViewById(R.id.pdd_res_0x7f090f93).getLayoutParams()).topMargin = ScreenUtil.getStatusBarHeight(getContext());
            } else {
                BarUtils.a(activity, -16777216);
                com.xunmeng.pinduoduo.social.common.util.f.a(activity, false);
            }
        }
        this.q = c();
        this.m = (SelectBottomContainer) view.findViewById(R.id.pdd_res_0x7f09057b);
        this.k = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f0909d9);
        this.l = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bf0);
        this.m.setTotalEntities(this.q);
        this.m.n(this);
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        CustomViewPager customViewPager = (CustomViewPager) view.findViewById(R.id.pdd_res_0x7f091e02);
        this.j = customViewPager;
        com.xunmeng.pinduoduo.pisces.a.d dVar = new com.xunmeng.pinduoduo.pisces.a.d();
        this.o = dVar;
        customViewPager.setAdapter(dVar);
        this.j.addOnPageChangeListener(this);
        this.o.e(this.q);
        b();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(a(), viewGroup, false);
        PiscesViewModel p = PiscesViewModel.p(getActivity());
        this.n = p;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074mV\u0005\u0007%s", "0", p);
        r(inflate);
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0909d9) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(b.b);
        } else if (id == R.id.pdd_res_0x7f090bf0) {
            s(this.j.getCurrentItem());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                this.p = new JSONObject(forwardProps.getProps()).optBoolean("immersive");
                PLog.logI("MediaPreviewFragment", " onCreate immersive is " + this.p, "0");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).f(e.b);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.pisces.c

            /* renamed from: a  reason: collision with root package name */
            private final MediaPreviewFragment f19284a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f19284a.f((com.xunmeng.pinduoduo.pisces.a.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19284a = this;
            }
        }).f(d.b);
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    public int a() {
        return R.layout.pdd_res_0x7f0c0404;
    }
}
