package com.xunmeng.pinduoduo.app_search_common.filter.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.d;
import com.xunmeng.pinduoduo.app_search_common.g.m;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends BaseAdapter {
    private final List<d> d;
    private final LayoutInflater e;
    private int f;

    private boolean h(int i) {
        if (i >= 0 && i < l.u(this.d)) {
            return true;
        }
        return false;
    }

    public void a(List<d> list) {
        if (list == null) {
            return;
        }
        this.d.clear();
        this.d.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public d getItem(int i) {
        if (i >= 0 && i < l.u(this.d)) {
            return (d) l.y(this.d, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return l.u(this.d);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.e.inflate(R.layout.pdd_res_0x7f0c047f, viewGroup, false);
            aVar = new a();
            aVar.f7793a = (TextView) view.findViewById(R.id.pdd_res_0x7f090072);
        } else {
            aVar = (a) view.getTag();
        }
        view.setBackgroundResource(this.f);
        if (aVar.f7793a != null) {
            l.O(aVar.f7793a, g(i));
        }
        aVar.b = i;
        return view;
    }

    public c(Context context) {
        this(context, LayoutInflater.from(context));
    }

    public c(Context context, LayoutInflater layoutInflater) {
        this.d = new ArrayList();
        this.f = R.drawable.pdd_res_0x7f0703bf;
        this.e = layoutInflater;
    }

    private String g(int i) {
        d item;
        if (!h(i) || (item = getItem(i)) == null) {
            return com.pushsdk.a.d;
        }
        return m.e(item);
    }

    public void b(int i) {
        if (h(i)) {
            this.d.remove(i);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        TextView f7793a;
        int b;

        private a() {
        }
    }
}
