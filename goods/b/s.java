package com.xunmeng.pinduoduo.goods.b;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class s extends RecyclerView.Adapter implements ITrack {
    private final Context b;
    private List<Goods> c = new ArrayList();
    private LayoutInflater d;
    private String e;
    private String f;
    private int g;
    private int h;

    private int i() {
        if (this.h == 0) {
            this.h = com.xunmeng.pinduoduo.goods.holder.n.b(ScreenUtil.getDisplayWidth(this.b));
        }
        return this.h;
    }

    public void a(int i, List<Goods> list, String str, String str2) {
        if (list != null && !list.isEmpty()) {
            this.g = i;
            this.c.clear();
            this.c.addAll(list);
            this.e = str;
            this.f = str2;
            notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                arrayList.add(new com.xunmeng.pinduoduo.goods.z.p(this.g, (Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, b), b, this.f));
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        if (viewHolder instanceof com.xunmeng.pinduoduo.goods.holder.o) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            layoutParams.width = i();
            layoutParams.height = i();
            viewHolder.itemView.setLayoutParams(layoutParams);
            com.xunmeng.pinduoduo.goods.holder.o oVar = (com.xunmeng.pinduoduo.goods.holder.o) viewHolder;
            if (i == com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) - 1) {
                str = this.e;
            } else {
                str = com.pushsdk.a.d;
            }
            oVar.a(this.g, (Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i), i, str, this.f);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (this.d == null) {
            this.d = LayoutInflater.from(viewGroup.getContext());
        }
        return new com.xunmeng.pinduoduo.goods.holder.o(this.d.inflate(R.layout.pdd_res_0x7f0c076f, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.goods.z.l) {
                    ((com.xunmeng.pinduoduo.goods.z.l) trackable).d(this.b);
                }
            }
        }
    }

    public s(Context context) {
        this.b = context;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
