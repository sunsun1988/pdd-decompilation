package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.view.MallUpdateHorizontalGoodsView;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.NestedOnScreenCalculator;
import com.xunmeng.pinduoduo.util.impr.NestedRecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class gs extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.t> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24039a;
    private final RecyclerView g;
    private final MallUpdateHorizontalGoodsView h;
    private final TextView l;
    private final com.xunmeng.pinduoduo.timeline.c.al m;
    private final GridLayoutManager n;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.t tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, f24039a, false, 23721).f1422a) {
            return;
        }
        Moment moment = (Moment) com.xunmeng.pinduoduo.arch.foundation.b.f.c(tVar).h(gt.f24040a).j(null);
        List<Moment.Goods> list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(gu.f24041a).j(null);
        if (list != null && !com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            z(true);
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(tVar).h(gv.f24042a).h(gw.f24043a).j(com.pushsdk.a.d);
            if (TextUtils.isEmpty(str)) {
                this.l.setVisibility(8);
            } else {
                this.l.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, str);
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            if (u == 1) {
                this.g.setVisibility(8);
                this.h.setVisibility(0);
                Moment.Goods goods = (Moment.Goods) com.xunmeng.pinduoduo.social.common.util.a.h(list, 0);
                if (goods != null) {
                    this.h.b(moment, goods, this.x);
                    return;
                } else {
                    z(false);
                    return;
                }
            }
            this.g.setVisibility(0);
            this.h.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
            if (u != 2 && u != 4) {
                this.n.setSpanCount(3);
                int displayWidth = (ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(62.0f)) - ScreenUtil.dip2px(12.0f);
                layoutParams.width = displayWidth;
                int dip2px = (displayWidth - ScreenUtil.dip2px(8.0f)) / 3;
                double d = dip2px * 1.2142857f;
                Double.isNaN(d);
                this.m.c(moment, list, dip2px, (int) (d + 0.5d));
                return;
            }
            this.n.setSpanCount(2);
            layoutParams.width = (ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(62.0f)) - ScreenUtil.dip2px(12.0f);
            int dip2px2 = (layoutParams.width - ScreenUtil.dip2px(4.0f)) >> 1;
            double d2 = dip2px2 * 1.1333333f;
            Double.isNaN(d2);
            this.m.c(moment, list, dip2px2, (int) (d2 + 0.5d));
            return;
        }
        z(false);
    }

    public gs(View view) {
        super(view);
        RecyclerView al;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09145e);
        this.g = recyclerView;
        this.h = (MallUpdateHorizontalGoodsView) view.findViewById(R.id.pdd_res_0x7f0913dc);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f091843);
        com.xunmeng.pinduoduo.timeline.c.al alVar = new com.xunmeng.pinduoduo.timeline.c.al(view.getContext());
        this.m = alVar;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 2);
        this.n = gridLayoutManager;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.addItemDecoration(new com.xunmeng.pinduoduo.widget.f(ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(4.0f)));
        recyclerView.setAdapter(alVar);
        NestedRecyclerViewTrackableManager nestedRecyclerViewTrackableManager = new NestedRecyclerViewTrackableManager(recyclerView, alVar, alVar);
        nestedRecyclerViewTrackableManager.setTrackEndEnabled(true);
        ImpressionTracker impressionTracker = new ImpressionTracker(nestedRecyclerViewTrackableManager);
        com.xunmeng.pinduoduo.social.common.t.a aVar = new com.xunmeng.pinduoduo.social.common.t.a();
        if ((this.v instanceof BaseSocialFragment) && (al = ((BaseSocialFragment) this.v).al()) != null) {
            nestedRecyclerViewTrackableManager.setOuterVisibleContainer(al);
            nestedRecyclerViewTrackableManager.setOnScreenCalculator(new NestedOnScreenCalculator(nestedRecyclerViewTrackableManager));
            aVar.h(impressionTracker, nestedRecyclerViewTrackableManager, recyclerView, al, this.v);
        }
    }
}
