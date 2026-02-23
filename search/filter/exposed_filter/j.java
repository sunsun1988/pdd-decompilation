package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.search.sort.x;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends RecyclerView.Adapter<k> implements ITrack {
    private final Context d;
    private final LayoutInflater e;
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> f = new ArrayList();
    private final RecyclerView g;
    private x h;
    private com.xunmeng.pinduoduo.app_search_common.filter.c i;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: a */
    public k onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new k(this.e.inflate(R.layout.pdd_res_0x7f0c04c2, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void onBindViewHolder(k kVar, int i) {
        kVar.a(this.f, this.g, i, this.h, this, this.i);
    }

    public void c(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, List<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> list, x xVar) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            this.i = cVar;
            this.h = xVar;
            this.f.clear();
            this.f.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (b < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f)) {
                    arrayList.add(new com.xunmeng.pinduoduo.search.r.o((com.xunmeng.pinduoduo.app_search_common.filter.entity.c) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, b), b));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.search.r.o) {
                    ((com.xunmeng.pinduoduo.search.r.o) trackable).a(this.d);
                }
            }
        }
    }

    public j(Context context, RecyclerView recyclerView) {
        this.d = context;
        this.e = LayoutInflater.from(context);
        this.g = recyclerView;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
