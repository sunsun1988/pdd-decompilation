package com.xunmeng.pinduoduo.order.a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.order.entity.s;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public a f18673a;
    private List<s> c = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(View view, int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public TextView f18675a;
        public View b;
        private Context d;

        private void e(final s sVar, final TextView textView) {
            if (sVar != null && sVar.d != null) {
                GlideUtils.with(this.d).load(sVar.d).build().into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(textView) { // from class: com.xunmeng.pinduoduo.order.a.d.b.1
                    private final int f = ScreenUtil.dip2px(10.0f);
                    private final int j = ScreenUtil.dip2px(12.0f);

                    @Override // com.xunmeng.pinduoduo.glide.target.b
                    /* renamed from: e */
                    public void k(Drawable drawable) {
                        int i;
                        int i2;
                        if (drawable != null) {
                            if (sVar.e != null) {
                                i = ScreenUtil.dip2px(sVar.e.b);
                            } else {
                                i = this.f;
                            }
                            if (sVar.e != null) {
                                i2 = ScreenUtil.dip2px(sVar.e.f18735a);
                            } else {
                                i2 = this.j;
                            }
                            drawable.setBounds(0, 0, i, i2);
                            textView.setCompoundDrawables(drawable, null, null, null);
                            textView.setCompoundDrawablePadding(ScreenUtil.dip2px(4.0f));
                        }
                    }
                });
            } else {
                textView.setCompoundDrawables(null, null, null, null);
            }
        }

        void c(s sVar) {
            if (sVar == null) {
                return;
            }
            l.O(this.f18675a, sVar.b);
            if (com.xunmeng.pinduoduo.order.utils.a.a()) {
                this.f18675a.setTextSize(1, 18.0f);
            }
            e(sVar, this.f18675a);
        }

        b(View view) {
            this.d = view.getContext();
            this.f18675a = (TextView) view.findViewById(R.id.name);
            this.b = view.findViewById(R.id.pdd_res_0x7f09026e);
        }
    }

    private View d(int i, View view, ViewGroup viewGroup) {
        final s sVar = (s) l.y(this.c, i);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c03ac, viewGroup, false);
            b bVar = new b(view);
            view.setTag(bVar);
            bVar.c(sVar);
            if (i == 0 && bVar.b != null) {
                l.T(bVar.b, 8);
            }
        } else {
            b bVar2 = (b) view.getTag();
            bVar2.c(sVar);
            if (i == 0 && bVar2.b != null) {
                l.T(bVar2.b, 8);
            }
        }
        if (i == 0) {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700e1);
        } else if (i == e() - 1) {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700d8);
        } else {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700d9);
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.a.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (d.this.f18673a != null && sVar.c) {
                    d.this.f18673a.a(view2, sVar.f18783a);
                }
            }
        });
        return view;
    }

    private int e() {
        return l.u(this.c);
    }

    public void b(List<s> list, ViewGroup viewGroup) {
        if (list != null && l.u(list) > 0) {
            this.c.clear();
            this.c.addAll(list);
            viewGroup.removeAllViews();
            for (int i = 0; i < l.u(this.c); i++) {
                viewGroup.addView(d(i, null, viewGroup));
            }
        }
    }
}
