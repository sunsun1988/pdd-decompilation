package com.xunmeng.pinduoduo.favbase.e;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.favbase.view.MaxHeightRecyclerView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.CommonListIdProvider;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends SimpleHolder<List<com.xunmeng.pinduoduo.favbase.entity.d>> {

    /* renamed from: a  reason: collision with root package name */
    public final MaxHeightRecyclerView f15042a;
    public com.xunmeng.pinduoduo.favbase.entity.d b;
    public c c;
    int d;
    public ListIdProvider e;
    private final View k;
    private a l;
    private final View m;
    private GridLayoutManager n;
    private ImpressionTracker o;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends com.xunmeng.pinduoduo.app_search_common.a.a<com.xunmeng.pinduoduo.favbase.entity.d, C0639b> implements ITrack {
        private b q;

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public List<Trackable> findTrackables(List<Integer> list) {
            com.xunmeng.pinduoduo.favbase.entity.d f;
            ArrayList arrayList = new ArrayList();
            int itemCount = getItemCount();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b = p.b((Integer) V.next());
                if (b >= 0 && b < itemCount && (f = f(b)) != null) {
                    arrayList.add(new d(f, this.q.e.getListId()));
                }
            }
            return arrayList;
        }

        public a(Context context, b bVar) {
            super(context);
            this.q = bVar;
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.a.a
        /* renamed from: n */
        public C0639b k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
            return new C0639b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01e8, viewGroup, false));
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
        /* renamed from: o */
        public void onBindViewHolder(C0639b c0639b, int i) {
            super.onBindViewHolder(c0639b, i);
            c0639b.bindData(f(i));
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.a.a
        /* renamed from: p */
        public void l(int i, com.xunmeng.pinduoduo.favbase.entity.d dVar) {
            super.l(i, dVar);
            if (aa.a() || this.q.b == dVar) {
                return;
            }
            this.q.b.e = false;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.q.f15042a.findViewHolderForAdapterPosition(this.f7772a.indexOf(this.q.b));
            if (findViewHolderForAdapterPosition instanceof C0639b) {
                ((C0639b) findViewHolderForAdapterPosition).c();
            } else {
                notifyItemChanged(i);
            }
            dVar.e = true;
            this.q.b = dVar;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = this.q.f15042a.findViewHolderForAdapterPosition(i);
            if (findViewHolderForAdapterPosition2 instanceof C0639b) {
                ((C0639b) findViewHolderForAdapterPosition2).c();
            } else {
                notifyItemChanged(i);
            }
            NewEventTrackerUtils.with(this.q.itemView.getContext()).click().appendSafely("opt_id", dVar.f15060a).pageElSn(7084550).track();
            this.q.c.c(dVar);
            this.q.i(false);
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void track(List<Trackable> list) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if ((trackable instanceof d) && (trackable.t instanceof com.xunmeng.pinduoduo.favbase.entity.d)) {
                    NewEventTrackerUtils.with(this.q.itemView.getContext()).impr().appendSafely("opt_id", ((com.xunmeng.pinduoduo.favbase.entity.d) trackable.t).f15060a).pageElSn(7084550).track();
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void trackEnd(List list) {
            com.xunmeng.pinduoduo.util.impr.b.a(this, list);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.favbase.e.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0639b extends SimpleHolder<com.xunmeng.pinduoduo.favbase.entity.d> {

        /* renamed from: a  reason: collision with root package name */
        TextView f15046a;
        private com.xunmeng.pinduoduo.favbase.entity.d d;

        public void c() {
            com.xunmeng.pinduoduo.favbase.entity.d dVar = this.d;
            if (dVar == null) {
                return;
            }
            l.O(this.f15046a, dVar.c);
            if (this.d.e) {
                this.f15046a.setTextColor(-2085340);
                this.f15046a.setSelected(true);
                return;
            }
            this.f15046a.setTextColor(-10987173);
            this.f15046a.setSelected(false);
        }

        public C0639b(View view) {
            super(view);
            this.f15046a = (TextView) view.findViewById(R.id.pdd_res_0x7f090072);
        }

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: b */
        public void bindData(com.xunmeng.pinduoduo.favbase.entity.d dVar) {
            super.bindData(dVar);
            this.d = dVar;
            c();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface c {
        void c(com.xunmeng.pinduoduo.favbase.entity.d dVar);

        void d();

        void e();
    }

    public void f() {
        this.f15042a.setVisibility(8);
        l.T(this.k, 0);
    }

    public boolean h() {
        if (this.itemView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void i(boolean z) {
        if (z) {
            l.T(this.itemView, 0);
            this.c.e();
            return;
        }
        l.T(this.itemView, 8);
        this.c.d();
        this.o.stopTracking();
    }

    public void j() {
        if (com.xunmeng.pinduoduo.favbase.entity.d.g(this.b)) {
            return;
        }
        Iterator V = l.V(this.l.g());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.favbase.entity.d dVar = (com.xunmeng.pinduoduo.favbase.entity.d) V.next();
            if (dVar != null) {
                dVar.e = com.xunmeng.pinduoduo.favbase.entity.d.g(dVar);
                if (dVar.e) {
                    this.b = dVar;
                }
            }
        }
        this.l.notifyDataSetChanged();
    }

    public b(View view, c cVar) {
        super(view);
        this.d = 3;
        this.e = new CommonListIdProvider();
        view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.favbase.e.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
            }
        });
        this.c = cVar;
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) findById(R.id.category_list);
        this.f15042a = maxHeightRecyclerView;
        View findById = findById(R.id.pdd_res_0x7f0903f9);
        this.m = findById;
        View findById2 = findById(R.id.error_layout);
        this.k = findById2;
        l.T(findById2, 8);
        this.b = com.xunmeng.pinduoduo.favbase.entity.d.f();
        this.l = new a(view.getContext(), this);
        this.n = new GridLayoutManager(maxHeightRecyclerView.getContext(), this.d);
        maxHeightRecyclerView.setPadding(ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(4.0f), 0);
        maxHeightRecyclerView.setLayoutManager(this.n);
        maxHeightRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.favbase.e.b.2
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView, RecyclerView.State state) {
                super.getItemOffsets(rect, view2, recyclerView, state);
                RecyclerView.ViewHolder findContainingViewHolder = recyclerView.findContainingViewHolder(view2);
                if (findContainingViewHolder != null && findContainingViewHolder.getAdapterPosition() < b.this.d) {
                    rect.top = com.xunmeng.pinduoduo.favbase.f.a.l;
                }
                rect.bottom = com.xunmeng.pinduoduo.favbase.f.a.l;
            }
        });
        maxHeightRecyclerView.setAdapter(this.l);
        findById.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.favbase.e.b.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                b.this.i(false);
            }
        });
        a aVar = this.l;
        this.o = new ImpressionTracker(new RecyclerViewTrackableManager(maxHeightRecyclerView, aVar, aVar));
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: g */
    public void bindData(List<com.xunmeng.pinduoduo.favbase.entity.d> list) {
        super.bindData(list);
        if ((list == null || list.isEmpty()) && !com.xunmeng.pinduoduo.favbase.entity.d.g(this.b)) {
            list = new ArrayList<>();
            list.add(com.xunmeng.pinduoduo.favbase.entity.d.f());
            list.add(this.b);
        }
        if (list != null && !list.isEmpty()) {
            this.e.generateListId();
            Iterator V = l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                com.xunmeng.pinduoduo.favbase.entity.d dVar = (com.xunmeng.pinduoduo.favbase.entity.d) V.next();
                if (dVar != null && dVar.equals(this.b)) {
                    dVar.e = true;
                    this.b = dVar;
                    break;
                }
            }
            int u = l.u(list);
            if (u != 2 && u != 4) {
                this.d = 3;
            } else {
                this.d = 2;
            }
            ViewGroup.LayoutParams layoutParams = this.f15042a.getLayoutParams();
            if (u > 18) {
                this.f15042a.setMaxHeight(ScreenUtil.dip2px(284.0f));
            } else {
                this.f15042a.setMaxHeight(0);
            }
            this.f15042a.setLayoutParams(layoutParams);
            this.n.setSpanCount(this.d);
            this.l.h(list);
            this.f15042a.setVisibility(0);
            l.T(this.k, 8);
            this.o.startTracking();
            return;
        }
        f();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d extends Trackable<com.xunmeng.pinduoduo.favbase.entity.d> {
        public d(com.xunmeng.pinduoduo.favbase.entity.d dVar, String str) {
            super(dVar, str);
        }
    }
}
