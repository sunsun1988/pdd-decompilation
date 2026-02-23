package com.xunmeng.pinduoduo.favbase.j;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.favbase.entity.b;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends SimpleHolder<String> {
    private final a c;

    public static b a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0256, viewGroup, false));
    }

    public void b(com.xunmeng.pinduoduo.favbase.entity.b bVar) {
        if (bVar == null) {
            this.c.a(new ArrayList());
            l.T(this.itemView, 8);
            return;
        }
        List<b.a> list = bVar.f15056a;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                b.a aVar = (b.a) V.next();
                if (aVar != null && aVar.f15057a != null) {
                    arrayList.add(aVar);
                }
            }
            if (!arrayList.isEmpty()) {
                l.T(this.itemView, 0);
                this.c.a(arrayList);
                return;
            }
            return;
        }
        this.c.a(new ArrayList());
        l.T(this.itemView, 8);
    }

    public b(View view) {
        super(view);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091277);
        a aVar = new a(view.getContext());
        this.c = aVar;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
            recyclerView.setAdapter(aVar);
        }
    }
}
