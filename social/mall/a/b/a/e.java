package com.xunmeng.pinduoduo.social.mall.a.b.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.social.mall.a.b.a.e;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import com.xunmeng.pinduoduo.social.mall.view.PriceDownGoodsCardView;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends RecyclerView.Adapter<a> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22258a;
    protected static final int b = (ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(30.0f)) / 3;
    private final Context f;
    private MallMoment g;
    private final com.xunmeng.pinduoduo.social.mall.a.e.c h;
    private final List<Moment.Goods> i = new ArrayList(0);

    public void c(MallMoment mallMoment, List<Moment.Goods> list) {
        if (com.android.efix.d.c(new Object[]{mallMoment, list}, this, f22258a, false, 14118).f1422a) {
            return;
        }
        this.g = mallMoment;
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f22258a, false, 14121);
        if (c.f1422a) {
            return (a) c.b;
        }
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0598, viewGroup, false), this.h);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(a aVar, int i) {
        if (!com.android.efix.d.c(new Object[]{aVar, new Integer(i)}, this, f22258a, false, 14124).f1422a && i >= 0 && i < l.u(this.i)) {
            aVar.b(this.g, (Moment.Goods) l.y(this.i, i));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f22258a, false, 14126);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Integer num = (Integer) V.next();
            if (num != null && p.b(num) >= 0 && p.b(num) < l.u(this.i)) {
                arrayList.add(new com.xunmeng.pinduoduo.social.mall.entity.a.a((Moment.Goods) l.y(this.i, p.b(num))));
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22258a, false, 14125);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return l.u(this.i);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Moment.Goods goods;
        if (com.android.efix.d.c(new Object[]{list}, this, f22258a, false, 14127).f1422a) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if ((trackable instanceof com.xunmeng.pinduoduo.social.mall.entity.a.a) && (goods = (Moment.Goods) ((com.xunmeng.pinduoduo.social.mall.entity.a.a) trackable).t) != null) {
                com.xunmeng.pinduoduo.social.mall.c.c.a(this.f, this.g, this.h).append("goods_id", goods.getGoodsId()).pageElSn(8542271).impr().track();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f22258a, false, 14128).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22259a;
        private final PriceDownGoodsCardView d;
        private MallMoment e;
        private Moment.Goods f;
        private final com.xunmeng.pinduoduo.social.mall.a.e.c g;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public void c(View view) {
            if (!com.android.efix.d.c(new Object[]{view}, this, f22259a, false, 14115).f1422a && this.f != null) {
                PLog.logI("Mall.MultiPriceDownGoodsAdapter", "jumpGoodsPage goodsId = " + this.f.getGoodsId(), "0");
                RouterService.getInstance().builder(this.itemView.getContext(), this.f.getGoodsLinkUrl()).t(com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.e, this.g).append("goods_id", this.f.getGoodsId()).pageElSn(8542271).click().track()).r();
            }
        }

        public void b(MallMoment mallMoment, Moment.Goods goods) {
            if (com.android.efix.d.c(new Object[]{mallMoment, goods}, this, f22259a, false, 14112).f1422a) {
                return;
            }
            this.e = mallMoment;
            this.f = goods;
            this.d.c(goods, e.b);
        }

        public a(View view, com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
            super(view);
            this.d = (PriceDownGoodsCardView) view.findViewById(R.id.pdd_res_0x7f090820);
            view.setOnClickListener(new q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.a.f
                private final e.a b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.c(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view2) {
                    r.a(this, view2);
                }
            });
            this.g = cVar;
        }
    }

    public e(Context context, com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
        this.f = context;
        this.h = cVar;
    }
}
