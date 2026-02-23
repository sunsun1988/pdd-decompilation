package com.xunmeng.pinduoduo.search.switch_address;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.app_search_common.g.i;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.a;
import com.xunmeng.pinduoduo.search.fragment.NewBaseResultFragment;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.switch_address.SelectAddressFragment;
import com.xunmeng.pinduoduo.search.switch_address.f;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ak;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SwitchAddressTopView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    TextView f20459a;
    TextView b;
    TextView c;
    TextView d;
    IconView e;
    private com.xunmeng.pinduoduo.search.filter.g l;
    private WeakReference<Fragment> m;
    private View n;
    private View o;
    private String p;
    private String q;
    private String r;
    private boolean s;
    private boolean t;

    private void v(String str, String str2, String str3, boolean z, boolean z2) {
        float f;
        if (TextUtils.equals(this.p, str) && TextUtils.equals(this.q, str2) && TextUtils.equals(this.r, str3) && this.s == z && this.t == z2) {
            return;
        }
        this.p = str;
        this.q = str2;
        this.r = str3;
        this.s = z;
        this.t = z2;
        if (z) {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f0703b0);
            this.b.setTextColor(-10987173);
            l.O(this.b, ImString.getString((int) R.string.app_search_top_address_bottom_cancel));
        } else {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f0703af);
            this.b.setTextColor(getResources().getColorStateList(R.color.pdd_res_0x7f0601d2));
            l.O(this.b, ImString.getString((int) R.string.app_search_top_address_bottom));
        }
        if (u.i()) {
            this.e.setVisibility(0);
        }
        View view = this.n;
        view.measure(View.MeasureSpec.makeMeasureSpec(ScreenUtil.getDisplayWidth(view.getContext()), 1073741824), View.MeasureSpec.makeMeasureSpec(com.xunmeng.pinduoduo.search.d.b.I, Integer.MIN_VALUE));
        TextView textView = this.f20459a;
        if (textView != null) {
            l.O(textView, str);
        }
        l.O(this.c, str3);
        l.O(this.d, str2);
        int measuredWidth = this.o.getMeasuredWidth();
        float f2 = 0.0f;
        if (u.i()) {
            f = ak.a(this.b) + (com.xunmeng.pinduoduo.search.d.b.p * 2) + com.xunmeng.pinduoduo.search.d.b.m;
        } else {
            f = 0.0f;
        }
        int i = com.xunmeng.pinduoduo.search.d.b.e;
        float f3 = 0.0f;
        for (int i2 = 15; i2 >= 12; i2--) {
            float f4 = i2;
            this.f20459a.setTextSize(1, f4);
            this.c.setTextSize(1, f4);
            this.d.setTextSize(1, f4);
            f3 = ak.a(this.c) + ak.a(this.d) + i + f;
            if (ak.a(this.f20459a) + f3 <= measuredWidth) {
                break;
            }
        }
        if (z2) {
            f2 = com.xunmeng.pinduoduo.search.left_brand_bar.c.e();
        }
        float f5 = f3 + f2;
        float f6 = measuredWidth;
        if (f6 > f5) {
            this.f20459a.setMaxWidth((int) (f6 - f5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(Fragment fragment, String str, boolean z, String str2) {
        if (fragment == null) {
            return;
        }
        Fragment parentFragment = fragment.getParentFragment();
        if (str != null && (parentFragment instanceof NewBaseResultFragment)) {
            ((NewBaseResultFragment) parentFragment).r(str, z, str2);
        }
    }

    public SwitchAddressTopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        u(context);
    }

    public SwitchAddressTopView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        u(context);
    }

    private void u(Context context) {
        this.n = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c04a9, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f0916c4);
        this.f20459a = textView;
        if (textView != null) {
            textView.getPaint().setAntiAlias(true);
            this.f20459a.getPaint().setFlags(8);
        }
        this.b = (TextView) findViewById(R.id.pdd_res_0x7f091bcd);
        this.c = (TextView) findViewById(R.id.pdd_res_0x7f091a6e);
        this.d = (TextView) findViewById(R.id.pdd_res_0x7f091bc9);
        this.e = (IconView) findViewById(R.id.pdd_res_0x7f090032);
        this.o = findViewById(R.id.pdd_res_0x7f090db4);
        TextView textView2 = this.f20459a;
        if (textView2 != null) {
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            this.f20459a.setTextSize(1, 15.0f);
            this.f20459a.setPadding(com.xunmeng.pinduoduo.search.d.b.d, 0, com.xunmeng.pinduoduo.search.d.b.d, 0);
        }
        this.c.setTextSize(1, 15.0f);
        this.d.setTextSize(1, 15.0f);
    }

    private void x(a.C0825a c0825a) {
        if (aa.a()) {
            return;
        }
        EventTrackSafetyUtils.with(getContext()).click().pageElSn(3077470).track();
        final Fragment fragment = this.m.get();
        if (fragment == null) {
            return;
        }
        FragmentManager fragmentManager = fragment.getFragmentManager();
        final SelectAddressFragment selectAddressFragment = new SelectAddressFragment();
        selectAddressFragment.c(c0825a.h(), new f.a() { // from class: com.xunmeng.pinduoduo.search.switch_address.SwitchAddressTopView.1
            @Override // com.xunmeng.pinduoduo.search.switch_address.f.a
            public void a(SearchFilterProperty.b bVar) {
                if (bVar == null) {
                    return;
                }
                selectAddressFragment.d();
                if (TextUtils.isEmpty(bVar.c)) {
                    return;
                }
                String str = bVar.d + com.pushsdk.a.d;
                Iterator V = l.V(SwitchAddressTopView.this.l.E());
                while (V.hasNext()) {
                    SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
                    if (searchFilterProperty != null && l.R(str, searchFilterProperty.getId())) {
                        Iterator V2 = l.V(searchFilterProperty.getItems());
                        while (V2.hasNext()) {
                            SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) V2.next();
                            if (propertyItem.isSelected()) {
                                SwitchAddressTopView.this.l.t().remove(propertyItem);
                                propertyItem.setTemporarySelected(false);
                                propertyItem.commitSelected(true);
                            }
                        }
                    }
                }
                SwitchAddressTopView.this.w(fragment, bVar.c, false, str);
            }
        });
        try {
            selectAddressFragment.show(fragmentManager, (String) null);
        } catch (Throwable unused) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074LR", "0");
        }
    }

    public void f(final a.C0825a c0825a, Fragment fragment, SelectAddressFragment.a aVar, final com.xunmeng.pinduoduo.search.filter.g gVar) {
        int i;
        v(c0825a.j(), c0825a.d(), c0825a.c(), c0825a.e(), gVar.Y());
        this.l = gVar;
        this.m = new WeakReference<>(fragment);
        TextView textView = this.f20459a;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener(this, c0825a) { // from class: com.xunmeng.pinduoduo.search.switch_address.c

                /* renamed from: a  reason: collision with root package name */
                private final SwitchAddressTopView f20462a;
                private final a.C0825a b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f20462a.i(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20462a = this;
                    this.b = c0825a;
                }
            });
        }
        this.b.setOnClickListener(new View.OnClickListener(this, c0825a) { // from class: com.xunmeng.pinduoduo.search.switch_address.d

            /* renamed from: a  reason: collision with root package name */
            private final SwitchAddressTopView f20463a;
            private final a.C0825a b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20463a.h(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20463a = this;
                this.b = c0825a;
            }
        });
        this.e.setOnClickListener(new View.OnClickListener(this, gVar, c0825a) { // from class: com.xunmeng.pinduoduo.search.switch_address.e

            /* renamed from: a  reason: collision with root package name */
            private final SwitchAddressTopView f20464a;
            private final com.xunmeng.pinduoduo.search.filter.g b;
            private final a.C0825a c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20464a.g(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20464a = this;
                this.b = gVar;
                this.c = c0825a;
            }
        });
        if (this.l.P()) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(com.xunmeng.pinduoduo.search.filter.g gVar, a.C0825a c0825a, View view) {
        if (aa.a()) {
            return;
        }
        gVar.Q(false);
        setVisibility(8);
        if (!c0825a.e()) {
            i.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(a.C0825a c0825a, View view) {
        if (aa.a()) {
            return;
        }
        if (c0825a.e()) {
            w(this.m.get(), c0825a.i(), true, c0825a.b());
        } else {
            w(this.m.get(), c0825a.i(), false, c0825a.b());
        }
        EventTrackSafetyUtils.with(getContext()).click().pageElSn(3449518).track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(a.C0825a c0825a, View view) {
        x(c0825a);
    }
}
