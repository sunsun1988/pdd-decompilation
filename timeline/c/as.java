package com.xunmeng.pinduoduo.timeline.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class as extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f23043a;
    public int b;
    private com.xunmeng.pinduoduo.social.common.g.d i;
    private Moment k;
    private final Context l;
    private final ItemFlex m;
    private String j = "-1";
    public final List<Moment.Goods> c = new ArrayList();

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return com.xunmeng.pinduoduo.timeline.h.b.e(viewGroup);
        }
        return com.xunmeng.pinduoduo.timeline.h.o.a(viewGroup, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.c.au

            /* renamed from: a  reason: collision with root package name */
            private final as f23045a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23045a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23045a = this;
            }
        });
    }

    private void n() {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
        int i = this.b;
        if (u > i) {
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
                Moment.Goods goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
                if (goods != null) {
                    com.xunmeng.pinduoduo.social.common.util.h.a(this.l, this.k).pageElSn(4022638).append("goods_id", goods.getGoodsId()).append("goods_position", goods.getPosition()).impr().track();
                }
                i++;
            }
        }
    }

    public void d(com.xunmeng.pinduoduo.social.common.g.d dVar, Moment moment, String str) {
        List<Moment.Goods> goodsList;
        this.i = dVar;
        this.j = str;
        if (moment != null) {
            this.k = moment;
            this.c.clear();
            this.b = moment.getFoldLimitCount();
            boolean z = false;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(moment.getGoodsList()) > moment.getShowLimitCount()) {
                goodsList = moment.getGoodsList().subList(0, moment.getShowLimitCount());
            } else {
                goodsList = moment.getGoodsList();
            }
            if (moment.isHasListDataMore()) {
                this.f23043a = false;
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) > moment.getFoldLimitCount()) {
                    z = true;
                }
                this.f23043a = z;
            }
            this.c.addAll(goodsList);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i, RecyclerView.ViewHolder viewHolder) {
        boolean z;
        boolean z2;
        Moment.Goods goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
        if (goods != null) {
            goods.setPosition(i);
        }
        com.xunmeng.pinduoduo.timeline.h.b bVar = (com.xunmeng.pinduoduo.timeline.h.b) viewHolder;
        com.xunmeng.pinduoduo.social.common.g.d dVar = this.i;
        Moment moment = this.k;
        String str = this.j;
        if (!this.f23043a ? i == com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) - 1 : i == 2) {
            z = true;
        } else {
            z = false;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bVar.f(dVar, moment, goods, str, z, u, z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.c.aw
            private final as b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.g();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("Timeline.MomentNov11ShareGoodsInnerAdapter");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        Moment moment = this.k;
        if (moment != null) {
            moment.setHasListDataMore(true);
            this.f23043a = false;
            notifyDataSetChanged();
            n();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.m.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.m.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, final int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.h.b) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, i, viewHolder) { // from class: com.xunmeng.pinduoduo.timeline.c.av
                private final as b;
                private final int c;
                private final RecyclerView.ViewHolder d;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.e(this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = i;
                    this.d = viewHolder;
                }
            }).c("Timeline.MomentNov11ShareGoodsInnerAdapter");
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.h.o) {
            ((com.xunmeng.pinduoduo.timeline.h.o) viewHolder).e(this.k);
        }
    }

    public as(Context context) {
        ItemFlex itemFlex = new ItemFlex();
        this.m = itemFlex;
        itemFlex.add(1, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.timeline.c.as.1
            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                if (as.this.f23043a) {
                    return as.this.b;
                }
                return com.xunmeng.pinduoduo.aop_defensor.l.u(as.this.c);
            }
        }).add(2, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.c.at

            /* renamed from: a  reason: collision with root package name */
            private final as f23044a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23044a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23044a = this;
            }
        }).build();
        this.l = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean h() {
        return this.f23043a;
    }
}
