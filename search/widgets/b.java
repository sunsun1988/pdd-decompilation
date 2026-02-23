package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends BaseAdapter {
    private List<String> b;
    private LayoutInflater c;

    @Override // android.widget.Adapter
    /* renamed from: a */
    public String getItem(int i) {
        return (String) l.y(this.b, i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return l.u(this.b);
    }

    public b(Context context) {
        this.b = new ArrayList();
        this.c = LayoutInflater.from(context);
    }

    public b(Context context, List<String> list) {
        this(context);
        this.b = list;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        SimpleHolder simpleHolder;
        if (view == null) {
            view = this.c.inflate(R.layout.pdd_res_0x7f0c0462, viewGroup, false);
            simpleHolder = new SimpleHolder(view);
            view.setTag(R.id.pdd_res_0x7f09036a, simpleHolder);
        } else {
            simpleHolder = (SimpleHolder) view.getTag(R.id.pdd_res_0x7f09036a);
        }
        TextView textView = (TextView) simpleHolder.findById(R.id.tv_content);
        l.O(textView, (CharSequence) l.y(this.b, i));
        textView.setMinWidth(com.xunmeng.pinduoduo.app_search_common.b.a.q);
        textView.setMaxWidth(com.xunmeng.pinduoduo.app_search_common.b.a.X);
        return view;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }
}
