package com.xunmeng.pinduoduo.search.filter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.r.v;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends RecyclerView.Adapter<b> implements ITrack {
    private Context j;
    private List<com.xunmeng.pinduoduo.search.filter.b.a> k = new ArrayList();
    private int l = 0;
    private a m;
    private final MainSearchViewModel n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public TextView f20165a;
        public View b;

        void c(String str) {
            TextView textView = this.f20165a;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            }
        }

        public b(View view, MainSearchViewModel mainSearchViewModel) {
            super(view);
            this.f20165a = (TextView) view.findViewById(R.id.pdd_res_0x7f090ce4);
            this.b = view.findViewById(R.id.pdd_res_0x7f090ce3);
            if (this.f20165a != null) {
                if (mainSearchViewModel.a()) {
                    this.f20165a.setTextSize(1, 16.0f);
                } else {
                    this.f20165a.setTextSize(1, 14.0f);
                }
            }
        }

        public TextView d() {
            return this.f20165a;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: a */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(this.j).inflate(R.layout.pdd_res_0x7f0c04ac, viewGroup, false), this.n);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void onBindViewHolder(b bVar, final int i) {
        String str;
        boolean z;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) != 0 && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k)) {
            com.xunmeng.pinduoduo.search.filter.b.a aVar = (com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i);
            if (aVar != null && ((com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i)).d() == 0) {
                bVar.c(ImString.get(R.string.app_search_price_filter_left_title));
            } else {
                if (aVar != null) {
                    str = aVar.getDisplayText();
                } else {
                    str = com.pushsdk.a.d;
                }
                bVar.c(str);
            }
            if (this.m != null) {
                bVar.itemView.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.search.filter.j

                    /* renamed from: a  reason: collision with root package name */
                    private final i f20166a;
                    private final int b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f20166a.i(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20166a = this;
                        this.b = i;
                    }
                });
            }
            if (aVar != null && aVar.d() == 0) {
                e(bVar, ((com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i)).b());
            } else {
                e(bVar, ((com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i)).isSelected());
            }
            if (this.l == i) {
                z = true;
            } else {
                z = false;
            }
            f(bVar, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(List<com.xunmeng.pinduoduo.search.filter.b.a> list, boolean z) {
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.search.filter.b.a aVar = (com.xunmeng.pinduoduo.search.filter.b.a) V.next();
                aVar.setTemporarySelected(false);
                aVar.commitSelected(true);
                List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> c = aVar.c();
                int d = aVar.d();
                if (d != 0) {
                    if (d == 3) {
                        c = aVar.f().getItems();
                    }
                } else {
                    c = aVar.c();
                }
                if (c != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(c);
                    while (true) {
                        if (!V2.hasNext()) {
                            break;
                        } else if (((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V2.next()).isSelected()) {
                            aVar.setTemporarySelected(true);
                            aVar.commitSelected(true);
                            break;
                        }
                    }
                }
            }
            d(list);
            this.k.clear();
            this.k.addAll(list);
            notifyDataSetChanged();
        }
    }

    void d(List<com.xunmeng.pinduoduo.search.filter.b.a> list) {
        if (list != null) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.k);
            int i = this.l;
            if (u > i && i >= 0) {
                com.xunmeng.pinduoduo.search.filter.b.a aVar = (com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i);
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i2++) {
                    com.xunmeng.pinduoduo.search.filter.b.a aVar2 = (com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                    if (aVar2 != null && aVar != null && com.xunmeng.pinduoduo.aop_defensor.l.R(aVar2.getDisplayText(), aVar.getDisplayText())) {
                        this.l = i2;
                        return;
                    }
                }
            }
        }
    }

    void e(b bVar, boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.b, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.b, 8);
        }
    }

    void f(b bVar, boolean z) {
        if (z) {
            bVar.itemView.setBackgroundColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#FFFFFF"));
            if (bVar.d() != null) {
                bVar.d().setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24"));
                return;
            }
            return;
        }
        bVar.itemView.setBackgroundColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#F8F8F8"));
        if (bVar.d() != null) {
            bVar.d().setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#58595B"));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.xunmeng.pinduoduo.search.filter.b.a aVar;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (b2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) && (aVar = (com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, b2)) != null) {
                    arrayList.add(new v(aVar, b2));
                }
            }
            return arrayList;
        }
        return null;
    }

    public void g(int i) {
        if (i < 0) {
            this.l = 0;
            notifyDataSetChanged();
            return;
        }
        this.l = i;
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i, View view) {
        String str;
        SearchFilterProperty f;
        a aVar = this.m;
        if (aVar != null) {
            aVar.a(i);
        }
        g(i);
        com.xunmeng.pinduoduo.search.filter.b.a aVar2 = (com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i);
        if (aVar2 != null && aVar2.d() == 3 && (f = aVar2.f()) != null) {
            str = f.getId();
        } else {
            str = com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.with(this.j).append("prop_type_idx", i).append("prop_type_id", str).pageElSn(3423664).click().track();
    }

    public i(Context context) {
        this.n = z.c(context);
        this.j = context;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof v) {
                ((v) trackable).a(this.j);
            }
        }
    }

    public void h(a aVar) {
        this.m = aVar;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
