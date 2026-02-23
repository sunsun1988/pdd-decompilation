package com.xunmeng.pinduoduo.goods.dynamic.section.mall.c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.StarRatingDsrView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.model.ae;
import com.xunmeng.pinduoduo.goods.util.q;
import com.xunmeng.pinduoduo.util.ak;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup f15764a;
    private LayoutInflater g;
    private C0660b h;
    private c i;
    private a j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        private TextView c;

        public void a(CharSequence charSequence) {
            this.c.setVisibility(0);
            l.O(this.c, charSequence);
        }

        public void b() {
            this.c.setVisibility(8);
        }

        public a(ViewGroup viewGroup) {
            TextView textView = new TextView(viewGroup.getContext());
            viewGroup.addView(textView, -2, -2);
            textView.setSingleLine(true);
            textView.setTextColor(-6513508);
            textView.setTextSize(1, 13.0f);
            this.c = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0660b {
        private Context c;
        private View d;
        private ImageView e;
        private TextView f;
        private TextView g;

        public void a(ae aeVar, boolean z, int i) {
            l.T(this.d, 0);
            if (z) {
                this.f.setTextColor(-1);
                this.g.setTextColor(-1);
            } else {
                this.f.setTextColor(-10987173);
                this.g.setTextColor(-10987173);
            }
            GlideUtils.with(this.c).load(aeVar.l).fitCenter().into(this.e);
            l.O(this.f, aeVar.m);
            l.O(this.g, aeVar.n);
            q.k(this.f, i - (com.xunmeng.pinduoduo.goods.utils.a.v + ak.a(this.g)));
        }

        public void b() {
            l.T(this.d, 8);
        }

        private C0660b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            this.c = viewGroup.getContext();
            View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0774, viewGroup, true);
            this.d = inflate;
            this.e = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b65);
            this.f = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919ee);
            this.g = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919ed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        private View d;
        private StarRatingDsrView e;
        private TextView f;

        public void a(ae aeVar) {
            l.T(this.d, 0);
            this.e.a(aeVar.o);
            l.O(this.f, aeVar.p);
        }

        public void b(float f) {
            l.T(this.d, 0);
            this.e.a(f);
        }

        public void c() {
            l.T(this.d, 8);
        }

        public c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0775, viewGroup, true);
            this.d = inflate;
            this.e = (StarRatingDsrView) inflate.findViewById(R.id.pdd_res_0x7f091d44);
            this.f = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091983);
        }
    }

    private C0660b k() {
        if (this.h == null) {
            this.h = new C0660b(this.g, this.f15764a);
        }
        return this.h;
    }

    private c l() {
        if (this.i == null) {
            this.i = new c(this.g, this.f15764a);
        }
        return this.i;
    }

    private a m() {
        if (this.j == null) {
            this.j = new a(this.f15764a);
        }
        return this.j;
    }

    public void b(ae aeVar, boolean z, int i) {
        a aVar = this.j;
        if (aVar != null) {
            aVar.b();
        }
        c cVar = this.i;
        if (cVar != null) {
            cVar.c();
        }
        this.f15764a.setVisibility(0);
        k().a(aeVar, z, i);
    }

    public void c(ae aeVar) {
        a aVar = this.j;
        if (aVar != null) {
            aVar.b();
        }
        C0660b c0660b = this.h;
        if (c0660b != null) {
            c0660b.b();
        }
        this.f15764a.setVisibility(0);
        l().a(aeVar);
    }

    public void d(float f, ViewGroup viewGroup) {
        new c(this.g, viewGroup).b(f);
    }

    public void e(CharSequence charSequence) {
        C0660b c0660b = this.h;
        if (c0660b != null) {
            c0660b.b();
        }
        c cVar = this.i;
        if (cVar != null) {
            cVar.c();
        }
        this.f15764a.setVisibility(0);
        m().a(charSequence);
    }

    public void f() {
        this.f15764a.setVisibility(8);
    }

    public b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.g = layoutInflater;
        this.f15764a = viewGroup;
    }
}
