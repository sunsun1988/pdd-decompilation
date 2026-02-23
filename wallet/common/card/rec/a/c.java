package com.xunmeng.pinduoduo.wallet.common.card.rec.a;

import android.app.PddActivityThread;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.util.f;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class c<T> extends BaseAdapter {
    protected final List<T> d = new ArrayList();
    public int e = 0;
    protected final LayoutInflater f = LayoutInflater.from(PddActivityThread.getApplication());

    protected abstract void c(View view, int i);

    public void b(List<T> list, int i) {
        this.e = i;
        this.d.clear();
        if (list != null && !list.isEmpty()) {
            this.d.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return l.u(this.d);
    }

    @Override // android.widget.Adapter
    public T getItem(int i) {
        return (T) f.a(this.d, i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return this.e;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f.inflate(g(), viewGroup, false);
        }
        c(view, i);
        return view;
    }

    protected int g() {
        return R.layout.pdd_res_0x7f0c092e;
    }
}
