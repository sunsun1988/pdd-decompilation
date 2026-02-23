package com.xunmeng.pinduoduo.app_search_common.c;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_search_common.d.g;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.a;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b<T extends com.xunmeng.pinduoduo.app_search_common.filter.entity.a> {
    public g b;
    private ViewStub e;
    private LinearLayout f;
    private LinearLayout g;
    private IconSVGView h;
    private TextView i;
    private LinearLayout j;
    private IconSVGView k;
    private TextView l;

    /* renamed from: a  reason: collision with root package name */
    public a f7776a = new C0420b();
    private View.OnClickListener m = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_search_common.c.c

        /* renamed from: a  reason: collision with root package name */
        private final b f7777a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f7777a.d(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7777a = this;
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(ViewGroup viewGroup, TextView textView, String str, boolean z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    private void o(T t, TextView textView, IconSVGView iconSVGView, LinearLayout linearLayout) {
        ?? spannableString;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        if (textView != null && textView.getPaint() != null) {
            textView.getPaint().setFakeBoldText(t.isSelected());
        }
        if (t.isSelected()) {
            spannableString = t.a();
            if (iconSVGView != null) {
                iconSVGView.setVisibility(0);
            }
            if (linearLayout != null) {
                linearLayout.setSelected(true);
            }
        } else {
            if (iconSVGView != null) {
                iconSVGView.setVisibility(8);
            }
            if (linearLayout != null) {
                linearLayout.setSelected(false);
            }
            String b = t.b();
            if (TextUtils.isEmpty(b)) {
                spannableString = t.c();
            } else {
                spannableString = new SpannableString(t.c());
                int indexOf = t.c().indexOf(b);
                if (indexOf >= 0) {
                    spannableString.setSpan(new StyleSpan(1), indexOf, l.m(b) + indexOf, 33);
                }
            }
        }
        this.f7776a.a(linearLayout, textView, spannableString.toString(), t.isSelected());
    }

    public boolean c(List<T> list) {
        int u;
        ViewStub viewStub;
        if (list != null && (u = l.u(list)) > 0) {
            if (this.f == null && (viewStub = this.e) != null) {
                LinearLayout linearLayout = (LinearLayout) viewStub.inflate();
                this.f = linearLayout;
                this.g = (LinearLayout) linearLayout.findViewById(R.id.pdd_res_0x7f090e27);
                this.j = (LinearLayout) this.f.findViewById(R.id.pdd_res_0x7f090e29);
                this.h = (IconSVGView) this.f.findViewById(R.id.icon);
                this.k = (IconSVGView) this.f.findViewById(R.id.pdd_res_0x7f0908ee);
                this.i = (TextView) this.f.findViewById(R.id.tv_content);
                this.l = (TextView) this.f.findViewById(R.id.pdd_res_0x7f0917e7);
                LinearLayout linearLayout2 = this.g;
                if (linearLayout2 != null) {
                    linearLayout2.setTag(0);
                    ((LinearLayout.LayoutParams) this.g.getLayoutParams()).height = ScreenUtil.dip2px(30.0f);
                }
                LinearLayout linearLayout3 = this.j;
                if (linearLayout3 != null) {
                    linearLayout3.setTag(1);
                    ((LinearLayout.LayoutParams) this.j.getLayoutParams()).height = ScreenUtil.dip2px(30.0f);
                }
                TextView textView = this.i;
                if (textView != null) {
                    textView.setTextSize(1, 13.0f);
                }
                TextView textView2 = this.l;
                if (textView2 != null) {
                    textView2.setTextSize(1, 13.0f);
                }
            }
            LinearLayout linearLayout4 = this.f;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
                LinearLayout linearLayout5 = this.g;
                if (linearLayout5 != null) {
                    linearLayout5.setOnClickListener(this.m);
                }
                LinearLayout linearLayout6 = this.j;
                if (linearLayout6 != null) {
                    linearLayout6.setOnClickListener(this.m);
                }
            }
            return n(list, u > 1);
        }
        LinearLayout linearLayout7 = this.f;
        if (linearLayout7 != null) {
            linearLayout7.setVisibility(8);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean n(List<T> list, boolean z) {
        int i;
        if (this.f == null) {
            return false;
        }
        if (z) {
            i = com.xunmeng.pinduoduo.app_search_common.b.a.q;
        } else {
            i = com.xunmeng.pinduoduo.app_search_common.b.a.v;
        }
        this.f.setPadding(i, 0, i, 0);
        o((com.xunmeng.pinduoduo.app_search_common.filter.entity.a) l.y(list, 0), this.i, this.h, this.g);
        if (z) {
            this.f.setWeightSum(2.0f);
            o((com.xunmeng.pinduoduo.app_search_common.filter.entity.a) l.y(list, 1), this.l, this.k, this.j);
        } else {
            this.f.setWeightSum(1.0f);
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
        return true;
    }

    public b(ViewStub viewStub) {
        this.e = viewStub;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        if (aa.a()) {
            return;
        }
        int b = p.b((Integer) view.getTag());
        g gVar = this.b;
        if (gVar != null) {
            gVar.a(b);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_search_common.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0420b implements a {
        @Override // com.xunmeng.pinduoduo.app_search_common.c.b.a
        public void a(ViewGroup viewGroup, TextView textView, String str, boolean z) {
            l.O(textView, str);
        }
    }
}
