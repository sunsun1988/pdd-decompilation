package com.xunmeng.pinduoduo.timeline.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.location_api.PoiData;
import com.xunmeng.pinduoduo.timeline.c.cd;
import com.xunmeng.pinduoduo.timeline.entity.PoiTrackable;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class cd extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {
    public static String b;

    /* renamed from: a  reason: collision with root package name */
    public boolean f23057a;
    private List<PoiData> e = new ArrayList();
    private Context f;
    private com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> g;
    private ItemFlex h;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class a extends RecyclerView.ViewHolder {
        private TextView d;
        private TextView e;
        private com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> f;

        public void b(final PoiData poiData) {
            if (poiData != null) {
                this.e.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, poiData.getTitle());
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, poiData.getAddress());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, "不显示位置");
                this.e.setVisibility(8);
            }
            this.itemView.setOnClickListener(new View.OnClickListener(this, poiData) { // from class: com.xunmeng.pinduoduo.timeline.c.ch

                /* renamed from: a  reason: collision with root package name */
                private final cd.a f23061a;
                private final PoiData b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f23061a.c(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23061a = this;
                    this.b = poiData;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(PoiData poiData, View view) {
            boolean z;
            com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> aVar = this.f;
            if (aVar != null) {
                aVar.a(poiData);
            }
            EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(view.getContext()).pageElSn(2377449);
            if (poiData != null) {
                z = true;
            } else {
                z = false;
            }
            pageElSn.append("address_item_type", z).append("poi_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(poiData).h(ci.f23062a).j(com.pushsdk.a.d)).append("outer_poi_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(poiData).h(cj.f23063a).j(com.pushsdk.a.d)).append("list_id", cd.b).click().track();
        }

        public a(View view, com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> aVar) {
            super(view);
            this.f = aVar;
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0916c0);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0916be);
        }

        public static a a(ViewGroup viewGroup, com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> aVar) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c065c, viewGroup, false), aVar);
        }
    }

    public void c(List<PoiData> list, String str) {
        if (list != null) {
            b = str;
            this.e.clear();
            this.e.addAll(list);
            CollectionUtils.removeNull(list);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int d() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.e);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int positionStart;
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (getItemViewType(b2) == 1 && (positionStart = b2 - this.h.getPositionStart(1)) >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.e)) {
                    arrayList.add(new PoiTrackable((PoiData) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, positionStart)));
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.h.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.h.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return a.a(viewGroup, this.g);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        boolean z;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof PoiTrackable) {
                    PoiData poiData = (PoiData) ((PoiTrackable) trackable).t;
                    EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.f).pageElSn(2377449);
                    if (poiData != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pageElSn.append("address_item_type", z).append("poi_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(poiData).h(cf.f23059a).j(com.pushsdk.a.d)).append("outer_poi_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(poiData).h(cg.f23060a).j(com.pushsdk.a.d)).append("list_id", b).impr().track();
                }
            }
        }
    }

    public cd(Context context, com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> aVar) {
        ItemFlex itemFlex = new ItemFlex();
        this.h = itemFlex;
        itemFlex.add(1, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.timeline.c.ce
            private final cd b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(2, new ICondition() { // from class: com.xunmeng.pinduoduo.timeline.c.cd.1
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return cd.this.f23057a;
            }
        }).build();
        this.f = context;
        this.g = aVar;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 1) {
            ((a) viewHolder).b((PoiData) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i));
        } else if (itemViewType == 2) {
            ((a) viewHolder).b(null);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
