package com.xunmeng.pinduoduo.mall.b;

import android.support.v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class bc extends PagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final bk f17396a;

    public abstract View e(int i, View view, ViewGroup viewGroup);

    public bc() {
        this(new bk());
    }

    @Override // android.support.v4.view.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        View view = (View) obj;
        viewGroup.removeView(view);
        int n = n(i);
        if (n != -1) {
            this.f17396a.d(view, i, n);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void notifyDataSetChanged() {
        this.f17396a.e();
        super.notifyDataSetChanged();
    }

    bc(bk bkVar) {
        this.f17396a = bkVar;
        bkVar.a(m());
    }

    @Override // android.support.v4.view.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        View view;
        int n = n(i);
        if (n != -1) {
            view = this.f17396a.c(i, n);
        } else {
            view = null;
        }
        View e = e(i, view, viewGroup);
        viewGroup.addView(e);
        return e;
    }

    public int n(int i) {
        return 0;
    }

    public int m() {
        return 1;
    }
}
