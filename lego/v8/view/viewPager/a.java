package com.xunmeng.pinduoduo.lego.v8.view.viewPager;

import android.support.v4.view.PagerAdapter;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.util.LinkedHashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends PagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    View f16981a;
    private c g;
    private Map<Integer, View> h = new LinkedHashMap<Integer, View>(16, 0.75f, true) { // from class: com.xunmeng.pinduoduo.lego.v8.view.viewPager.LegoPageAdapter$1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Integer, View> entry) {
            if (size() > 5) {
                return true;
            }
            return false;
        }
    };
    private SparseArray<Node> i = new SparseArray<>();
    private Parser.Node j;
    private Parser.Node k;
    private int l;

    public void b(Parser.Node node) {
        this.j = node;
        this.h.clear();
        this.i.clear();
        notifyDataSetChanged();
    }

    public void d(int i) {
        this.l = i;
        notifyDataSetChanged();
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj instanceof View) {
            viewGroup.removeView((View) obj);
        }
    }

    public void f(int i) {
        View view = (View) l.h(this.h, Integer.valueOf(i));
        if (view != null) {
            view.setTag(R.id.pdd_res_0x7f091e27, 1);
        }
        this.i.remove(i);
        this.h.remove(Integer.valueOf(i));
        notifyDataSetChanged();
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        if (obj instanceof View) {
            View view = (View) obj;
            Object tag = view.getTag(R.id.pdd_res_0x7f091e27);
            if ((tag instanceof Integer) && p.b((Integer) tag) == 1) {
                view.setTag(R.id.pdd_res_0x7f091e27, 0);
                return -2;
            }
        }
        return super.getItemPosition(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.support.v4.view.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object instantiateItem(android.view.ViewGroup r10, int r11) {
        /*
            r9 = this;
            java.util.Map<java.lang.Integer, android.view.View> r0 = r9.h
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.h(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r1 = -1
            if (r0 == 0) goto L18
            android.view.ViewGroup$LayoutParams r11 = new android.view.ViewGroup$LayoutParams
            r11.<init>(r1, r1)
            r10.addView(r0, r11)
            return r0
        L18:
            com.xunmeng.pinduoduo.lego.v8.view.LegoRootViewV8 r0 = new com.xunmeng.pinduoduo.lego.v8.view.LegoRootViewV8
            android.content.Context r2 = r10.getContext()
            r0.<init>(r2)
            com.xunmeng.pinduoduo.lego.v8.core.c r2 = r9.g
            r0.setLegoContext(r2)
            android.util.SparseArray<com.xunmeng.pinduoduo.lego.v8.node.Node> r2 = r9.i
            java.lang.Object r2 = r2.get(r11)
            com.xunmeng.pinduoduo.lego.v8.node.Node r2 = (com.xunmeng.pinduoduo.lego.v8.node.Node) r2
            if (r2 != 0) goto L6a
            com.xunmeng.pinduoduo.lego.v8.core.c r3 = r9.g     // Catch: java.lang.Exception -> L62
            com.xunmeng.el.v8.core.a r3 = r3.cf()     // Catch: java.lang.Exception -> L62
            com.xunmeng.el.v8.core.Parser$Node r4 = r9.j     // Catch: java.lang.Exception -> L62
            com.xunmeng.el.v8.core.Parser$Node r5 = new com.xunmeng.el.v8.core.Parser$Node     // Catch: java.lang.Exception -> L62
            long r6 = (long) r11     // Catch: java.lang.Exception -> L62
            r5.<init>(r6)     // Catch: java.lang.Exception -> L62
            com.xunmeng.el.v8.core.Parser$Node r3 = r3.q(r4, r5)     // Catch: java.lang.Exception -> L62
            java.lang.Object r4 = r3.l     // Catch: java.lang.Exception -> L62
            boolean r4 = r4 instanceof com.xunmeng.pinduoduo.lego.v8.node.Node     // Catch: java.lang.Exception -> L62
            if (r4 == 0) goto L54
            java.lang.Object r3 = r3.l     // Catch: java.lang.Exception -> L62
            com.xunmeng.pinduoduo.lego.v8.node.Node r3 = (com.xunmeng.pinduoduo.lego.v8.node.Node) r3     // Catch: java.lang.Exception -> L62
            android.util.SparseArray<com.xunmeng.pinduoduo.lego.v8.node.Node> r2 = r9.i     // Catch: java.lang.Exception -> L52
            r2.put(r11, r3)     // Catch: java.lang.Exception -> L52
            goto L69
        L52:
            r2 = move-exception
            goto L66
        L54:
            com.xunmeng.pinduoduo.lego.v8.core.c r3 = r9.g     // Catch: java.lang.Exception -> L62
            com.xunmeng.pinduoduo.lego.v8.utils.d r3 = r3.bw()     // Catch: java.lang.Exception -> L62
            java.lang.String r4 = "LegoV8.Tabs"
            java.lang.String r5 = "LegoPageAdapter render failed"
            r3.e(r4, r5)     // Catch: java.lang.Exception -> L62
            goto L6a
        L62:
            r3 = move-exception
            r8 = r3
            r3 = r2
            r2 = r8
        L66:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r2)
        L69:
            r2 = r3
        L6a:
            r0.b(r2)
            java.util.Map<java.lang.Integer, android.view.View> r2 = r9.h
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            com.xunmeng.pinduoduo.aop_defensor.l.I(r2, r3, r0)
            android.view.ViewGroup$LayoutParams r2 = new android.view.ViewGroup$LayoutParams
            r2.<init>(r1, r1)
            r10.addView(r0, r2)
            com.xunmeng.el.v8.core.Parser$Node r10 = r9.k
            if (r10 == 0) goto L9a
            com.xunmeng.pinduoduo.lego.v8.core.c r10 = r9.g     // Catch: java.lang.Exception -> L96
            com.xunmeng.el.v8.core.a r10 = r10.cf()     // Catch: java.lang.Exception -> L96
            if (r10 == 0) goto L9a
            com.xunmeng.el.v8.core.Parser$Node r1 = r9.k     // Catch: java.lang.Exception -> L96
            com.xunmeng.el.v8.core.Parser$Node r2 = new com.xunmeng.el.v8.core.Parser$Node     // Catch: java.lang.Exception -> L96
            long r3 = (long) r11     // Catch: java.lang.Exception -> L96
            r2.<init>(r3)     // Catch: java.lang.Exception -> L96
            r10.q(r1, r2)     // Catch: java.lang.Exception -> L96
            goto L9a
        L96:
            r10 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r10)
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.view.viewPager.a.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public a(c cVar) {
        this.g = cVar;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        if (obj instanceof View) {
            this.f16981a = (View) obj;
        }
    }

    public void c(Parser.Node node) {
        this.k = node;
    }

    public View e() {
        return this.f16981a;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.l;
    }
}
