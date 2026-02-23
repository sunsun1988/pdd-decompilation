package com.xunmeng.pinduoduo.sku_checkout.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.sku.oldForNew.a;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.sku_checkout.view.a.b f21040a;
    private Context e;
    private List<a.C0860a> f;
    public int b = -1;
    private boolean g = false;
    private int h = 14;

    private void i(a aVar, a.C0860a c0860a) {
        int i = c0860a.f20983a;
        if (!this.g && c0860a.e == 1 && this.b == -1) {
            this.g = true;
            this.b = c0860a.f20983a;
            com.xunmeng.pinduoduo.sku_checkout.view.a.b bVar = this.f21040a;
            if (bVar != null) {
                bVar.by(true, c0860a);
            }
        }
        if (i == this.b) {
            com.xunmeng.pinduoduo.sku_checkout.view.a.b bVar2 = this.f21040a;
            if (bVar2 != null) {
                bVar2.by(true, c0860a);
            }
            aVar.f21042a.setEnabled(true);
            aVar.f21042a.setSelected(true);
            return;
        }
        aVar.f21042a.setEnabled(true);
        aVar.f21042a.setSelected(false);
    }

    public void c(int i, List<a.C0860a> list) {
        this.f = list;
        this.h = i;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                a.C0860a c0860a = (a.C0860a) V.next();
                if (c0860a.f) {
                    this.b = -1;
                    this.g = false;
                    c0860a.f = false;
                    break;
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: d */
    public a.C0860a getItem(int i) {
        List<a.C0860a> list = this.f;
        if (list != null) {
            return (a.C0860a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<a.C0860a> list = this.f;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = LayoutInflater.from(this.e).inflate(R.layout.pdd_res_0x7f0c0516, (ViewGroup) null);
            aVar = new a();
            aVar.f21042a = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f7);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        final a.C0860a item = getItem(i);
        if (item == null) {
            return view;
        }
        if (aVar.f21042a != null) {
            aVar.f21042a.setTextSize(1, this.h);
            com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.f21042a, item.b);
            aVar.f21042a.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (item.f20983a != b.this.b) {
                        b.this.b = item.f20983a;
                        if (b.this.f21040a != null) {
                            b.this.f21040a.by(true, item);
                        }
                    } else {
                        b.this.b = -1;
                        if (b.this.f21040a != null) {
                            b.this.f21040a.by(false, item);
                        }
                    }
                    b.this.notifyDataSetChanged();
                }
            });
        }
        i(aVar, item);
        return view;
    }

    public b(Context context, com.xunmeng.pinduoduo.sku_checkout.view.a.b bVar) {
        this.e = context;
        this.f21040a = bVar;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public TextView f21042a;

        private a() {
        }
    }
}
