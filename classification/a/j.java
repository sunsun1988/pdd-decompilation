package com.xunmeng.pinduoduo.classification.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.classification.entity.PrimaryClassification;
import com.xunmeng.pinduoduo.classification.i.k;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends com.xunmeng.pinduoduo.app_search_common.a.a<PrimaryClassification, SimpleHolder<PrimaryClassification>> implements ITrack {
    public com.xunmeng.pinduoduo.classification.f.f n;
    private int p;
    private ListIdProvider q;
    private RecyclerView r;
    private final WeakReference<PDDFragment> s;
    private View.OnClickListener t;

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            int b = p.b((Integer) V.next());
            arrayList.add(new k(f(b), b, this.q.getListId()));
        }
        return arrayList;
    }

    public void o(int i) {
        int i2;
        if (i >= 0 && i <= getItemCount() && (i2 = this.p) != i) {
            this.p = i;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.r.findViewHolderForAdapterPosition(i2);
            if (findViewHolderForAdapterPosition instanceof SimpleHolder) {
                u(i2, (SimpleHolder) findViewHolderForAdapterPosition);
            } else {
                notifyItemChanged(i2);
            }
            RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = this.r.findViewHolderForAdapterPosition(i);
            if (findViewHolderForAdapterPosition2 instanceof SimpleHolder) {
                u(i, (SimpleHolder) findViewHolderForAdapterPosition2);
            } else {
                notifyItemChanged(i);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list == null) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof k) {
                k kVar = (k) trackable;
                PDDFragment pDDFragment = this.s.get();
                if (pDDFragment != null && kVar.t != 0) {
                    com.xunmeng.pinduoduo.classification.i.l.l(pDDFragment, kVar.a(), (PrimaryClassification) kVar.t);
                }
            }
        }
    }

    public j(Context context, RecyclerView recyclerView, ListIdProvider listIdProvider, com.xunmeng.pinduoduo.classification.f.f fVar, PDDFragment pDDFragment) {
        super(context);
        this.p = 0;
        this.t = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.classification.a.j.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getTag() instanceof Integer) {
                    int b = p.b((Integer) view.getTag());
                    j.this.n.a(b, j.this.f(b));
                    j.this.o(b);
                }
            }
        };
        this.r = recyclerView;
        this.q = listIdProvider;
        this.n = fVar;
        this.s = new WeakReference<>(pDDFragment);
    }

    private void u(int i, SimpleHolder<PrimaryClassification> simpleHolder) {
        boolean z;
        PrimaryClassification f = f(i);
        View findById = simpleHolder.findById(R.id.pdd_res_0x7f090956);
        TextView textView = (TextView) simpleHolder.findById(R.id.pdd_res_0x7f091a0c);
        if (simpleHolder.getAdapterPosition() == this.p) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            simpleHolder.itemView.setBackgroundColor(-1);
            textView.setTextColor(-2085340);
            l.T(findById, 0);
        } else {
            simpleHolder.itemView.setBackgroundColor(0);
            textView.setTextColor(-16777216);
            l.T(findById, 8);
        }
        l.O(textView, f.getOptName());
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(SimpleHolder<PrimaryClassification> simpleHolder, int i) {
        super.onBindViewHolder(simpleHolder, i);
        simpleHolder.itemView.setTag(Integer.valueOf(i));
        simpleHolder.itemView.setOnClickListener(this.t);
        u(i, simpleHolder);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    public SimpleHolder<PrimaryClassification> k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return new SimpleHolder<>(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0181, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
