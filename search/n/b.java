package com.xunmeng.pinduoduo.search.n;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.search.entity.l;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends BaseAdapter {
    private final List<l> c = new ArrayList();
    private LayoutInflater d;
    private boolean e;

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.d.inflate(R.layout.pdd_res_0x7f0c04cc, viewGroup, false);
            aVar = new a();
            aVar.f20354a = (TextView) view.findViewById(R.id.pdd_res_0x7f090072);
        } else {
            aVar = (a) view.getTag();
        }
        if (aVar == null) {
            return view;
        }
        String item = getItem(i);
        if (aVar.f20354a != null) {
            if (!TextUtils.isEmpty(item)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.f20354a, item);
                aVar.f20354a.setVisibility(0);
            } else {
                aVar.f20354a.setVisibility(8);
            }
        }
        if (i == 0 && this.e) {
            view.getLayoutParams().width = com.xunmeng.pinduoduo.app_search_common.b.a.R;
            aVar.f20354a.setBackgroundColor(0);
        } else {
            view.getLayoutParams().width = Integer.MIN_VALUE;
            aVar.f20354a.setBackgroundResource(R.drawable.pdd_res_0x7f0703bf);
        }
        return view;
    }

    public void a(List<l> list) {
        if (list == null) {
            return;
        }
        this.c.clear();
        if (this.e) {
            com.xunmeng.pinduoduo.aop_defensor.l.C(this.c, 0, new l());
        }
        this.c.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: b */
    public String getItem(int i) {
        return ((l) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i)).a();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    public b(LayoutInflater layoutInflater, boolean z) {
        this.d = layoutInflater;
        this.e = z;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        public TextView f20354a;

        a() {
        }
    }
}
