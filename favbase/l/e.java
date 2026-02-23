package com.xunmeng.pinduoduo.favbase.l;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.favbase.holder.az;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends RecyclerView.Adapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15159a;
    private final Context e;
    private final az f;
    private int g = 6;
    private final List<Goods> h = new ArrayList();

    public void d() {
        this.f15159a = false;
        this.f.j();
        notifyDataSetChanged();
    }

    public void b() {
        this.h.clear();
        notifyDataSetChanged();
    }

    public void c(List<Goods> list) {
        if (list == null) {
            return;
        }
        int u = l.u(list);
        int i = this.g;
        if (u > i) {
            list = list.subList(0, i);
        } else {
            this.g = l.u(list);
        }
        this.h.clear();
        this.h.addAll(list);
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            int b = p.b((Integer) V.next());
            int itemViewType = getItemViewType(b);
            if (itemViewType != 1) {
                if (itemViewType == 2) {
                    arrayList.add(new b(1));
                }
            } else {
                arrayList.add(new h((Goods) l.y(this.h, b)));
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.h) + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.f15159a) {
            return 4;
        }
        if (l.u(this.h) == 0) {
            return 3;
        }
        int i2 = this.g;
        if (i < i2) {
            return 1;
        }
        if (i == i2) {
            return 2;
        }
        return super.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        if (viewHolder instanceof f) {
            if (i < l.u(this.h)) {
                f fVar = (f) viewHolder;
                Goods goods = (Goods) l.y(this.h, i);
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                fVar.b(goods, z);
            }
        } else if (viewHolder instanceof c) {
            String d = com.xunmeng.pinduoduo.favbase.n.c.d();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("goods_id", this.f.b);
            } catch (Exception e) {
                PLog.e("SimilarGoodsAdapter", e);
            }
            ((c) viewHolder).bindData(com.xunmeng.pinduoduo.web_url_handler.b.a.h(d, jSONObject));
        } else if (viewHolder instanceof a) {
            ((a) viewHolder).b();
        } else if (viewHolder instanceof i) {
            ((i) viewHolder).c();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater from = LayoutInflater.from(this.e);
        if (i == 1) {
            return f.a(from, viewGroup);
        }
        if (i == 2) {
            return c.c(from, viewGroup);
        }
        if (i == 3) {
            return a.a(from, viewGroup);
        }
        return i.b(from, viewGroup, this);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof b) {
                    ((b) trackable).a(this.e);
                } else if (trackable instanceof h) {
                    ((h) trackable).a(this.e);
                }
            }
        }
    }

    public e(Context context, az azVar) {
        this.e = context;
        this.f = azVar;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
