package com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.e;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    public e.a f21463a;
    private List<String> f;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ViewHolder {
        private final TextView b;
        private final View c;

        public void a(String str, boolean z) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str);
            int i = 0;
            this.b.setVisibility(0);
            View view = this.c;
            if (!z) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }

        public a(View view) {
            super(view);
            this.c = view.findViewById(R.id.pdd_res_0x7f091cd2);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091ac3);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0539, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public void onBindViewHolder(a aVar, int i) {
        final String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i);
        boolean z = true;
        if (i >= getItemCount() - 1) {
            z = false;
        }
        aVar.a(str, z);
        aVar.itemView.setOnClickListener(new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.c

            /* renamed from: a  reason: collision with root package name */
            private final b f21464a;
            private final String b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21464a.e(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21464a = this;
                this.b = str;
            }
        });
    }

    public void d(List<String> list) {
        this.f = list;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(String str, View view) {
        e.a aVar = this.f21463a;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
    }
}
