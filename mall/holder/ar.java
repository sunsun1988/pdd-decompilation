package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ar extends RecyclerView.ViewHolder {
    private Context e;
    private LayoutInflater f;
    private TextView g;
    private RecyclerView h;
    private ao i;
    private com.xunmeng.pinduoduo.mall.a.n j;
    private int k;
    private ImpressionTracker l;

    public void a(final GoodsCategoryEntity goodsCategoryEntity) {
        if (goodsCategoryEntity != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, goodsCategoryEntity.getName());
            this.i.b(goodsCategoryEntity);
            this.itemView.setOnClickListener(new View.OnClickListener(this, goodsCategoryEntity) { // from class: com.xunmeng.pinduoduo.mall.holder.as

                /* renamed from: a  reason: collision with root package name */
                private final ar f17659a;
                private final GoodsCategoryEntity b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17659a.d(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17659a = this;
                    this.b = goodsCategoryEntity;
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, com.pushsdk.a.d);
    }

    public void b() {
        ImpressionTracker impressionTracker = this.l;
        if (impressionTracker != null) {
            impressionTracker.startTracking();
        }
    }

    public void c() {
        ImpressionTracker impressionTracker = this.l;
        if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(GoodsCategoryEntity goodsCategoryEntity, View view) {
        int i;
        com.xunmeng.pinduoduo.mall.a.n nVar = this.j;
        if (nVar != null) {
            if (goodsCategoryEntity.isSecondLevel()) {
                i = 2;
            } else {
                i = 1;
            }
            nVar.a(goodsCategoryEntity, 31223, i);
        }
    }

    public ar(Context context, int i, View view, LayoutInflater layoutInflater, com.xunmeng.pinduoduo.mall.a.n nVar) {
        super(view);
        this.e = context;
        this.f = layoutInflater;
        this.j = nVar;
        this.k = i;
        m(view);
    }

    private void m(View view) {
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0914df);
        this.h = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091384);
        ao aoVar = new ao(this.e, this.k, this.f, this.j);
        this.i = aoVar;
        this.h.addItemDecoration(aoVar.c());
        this.h.setAdapter(this.i);
        RecyclerView recyclerView = this.h;
        ao aoVar2 = this.i;
        this.l = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, aoVar2, aoVar2));
    }
}
