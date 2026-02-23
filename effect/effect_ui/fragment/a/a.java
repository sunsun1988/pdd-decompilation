package com.xunmeng.pinduoduo.effect.effect_ui.fragment.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    public int f14457a = -1;
    public final ArrayList<Integer> b = new ArrayList<>();
    public com.xunmeng.pinduoduo.effect.effect_ui.fragment.b.b c;
    private final Context k;

    public void d(List<Integer> list) {
        if (list != null && l.u(list) != 0) {
            this.b.clear();
            this.b.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: g */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(this.k).inflate(R.layout.pdd_res_0x7f0c0814, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.v(this.b);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: h */
    public void onBindViewHolder(b bVar, final int i) {
        boolean z;
        int b = p.b((Integer) l.z(this.b, i));
        if (i == this.f14457a) {
            z = true;
        } else {
            z = false;
        }
        bVar.c(b, z);
        bVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.effect.effect_ui.fragment.a.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                o LOG = d.a().LOG();
                LOG.e("TAG", "onClick() called with: v = [" + view + "]");
                a.this.f14457a = i;
                a.this.notifyDataSetChanged();
                if (a.this.c != null) {
                    a.this.c.a(p.b((Integer) l.z(a.this.b, a.this.f14457a)));
                }
            }
        });
    }

    public void j(int i) {
        this.f14457a = i;
        notifyDataSetChanged();
    }

    public a(Context context) {
        this.k = context;
    }

    public void f(com.xunmeng.pinduoduo.effect.effect_ui.fragment.b.b bVar) {
        this.c = bVar;
    }

    public List<Integer> e() {
        return this.b;
    }

    public int i() {
        return this.f14457a;
    }
}
