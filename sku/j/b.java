package com.xunmeng.pinduoduo.sku.j;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.entity.SkuSrvItem;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends BaseAdapter {
    private Context d;
    private List<SkuSrvItem> e = new ArrayList();
    private a f;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void b(SkuSrvItem skuSrvItem);
    }

    public void a(List<SkuSrvItem> list) {
        this.e = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: b */
    public SkuSrvItem getItem(int i) {
        List<SkuSrvItem> list = this.e;
        if (list != null) {
            return (SkuSrvItem) l.y(list, i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(SkuSrvItem skuSrvItem, View view) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.b(skuSrvItem);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<SkuSrvItem> list = this.e;
        if (list == null) {
            return 0;
        }
        return l.u(list);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C0857b c0857b;
        if (view == null) {
            view = LayoutInflater.from(this.d).inflate(R.layout.pdd_res_0x7f0c0547, (ViewGroup) null);
            c0857b = new C0857b();
            c0857b.f20928a = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f7);
            view.setTag(c0857b);
        } else {
            c0857b = (C0857b) view.getTag();
        }
        final SkuSrvItem item = getItem(i);
        l.O(c0857b.f20928a, item.getDesc());
        int status = getItem(i).getStatus();
        if (status != 0) {
            if (status == 1) {
                c0857b.f20928a.setEnabled(true);
                c0857b.f20928a.setSelected(true);
            }
        } else {
            c0857b.f20928a.setEnabled(true);
            c0857b.f20928a.setSelected(false);
        }
        c0857b.f20928a.setOnClickListener(new View.OnClickListener(this, item) { // from class: com.xunmeng.pinduoduo.sku.j.c

            /* renamed from: a  reason: collision with root package name */
            private final b f20929a;
            private final SkuSrvItem b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20929a.c(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20929a = this;
                this.b = item;
            }
        });
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, a aVar) {
        this.d = context;
        this.f = aVar;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku.j.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0857b {

        /* renamed from: a  reason: collision with root package name */
        public TextView f20928a;

        private C0857b() {
        }
    }
}
