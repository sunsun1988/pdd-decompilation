package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreAdapter;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class w extends SeeMoreAdapter implements TagCloudLayout.TagItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    protected LayoutInflater f17430a;
    protected Context b;
    protected View c;
    protected final List<String> d = new ArrayList();
    protected com.xunmeng.pinduoduo.mall.a.m e;

    protected abstract View j();

    protected abstract View k(int i, View view);

    public void g(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.d.clear();
            this.d.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.d);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreAdapter
    public View getSeeMoreView() {
        if (this.c == null) {
            this.c = j();
        }
        return this.c;
    }

    public void h() {
        if (!this.d.isEmpty()) {
            this.d.clear();
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: i */
    public String getItem(int i) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i);
    }

    public w(Context context) {
        this.b = context;
        this.f17430a = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return k(i, view);
    }

    public void f(com.xunmeng.pinduoduo.mall.a.m mVar) {
        this.e = mVar;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    protected void l(int i) {
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
    public void onItemClick(int i) {
        l(i);
    }
}
