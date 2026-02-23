package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.NestedOnScreenCalculator;
import com.xunmeng.pinduoduo.util.impr.NestedRecyclerViewTrackableManager;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class iy extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.aa> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24090a;
    private final com.xunmeng.pinduoduo.timeline.c.ax g;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.aa aaVar) {
        Moment moment;
        String str;
        if (com.android.efix.d.c(new Object[]{aaVar}, this, f24090a, false, 23748).f1422a || (moment = aaVar.f22316a) == null) {
            return;
        }
        if (this.y != null) {
            str = this.y.g();
        } else {
            str = "-1";
        }
        if (!com.xunmeng.pinduoduo.util.x.c(this.v)) {
            return;
        }
        this.g.d(moment, str);
    }

    public iy(View view) {
        super(view);
        float f;
        RecyclerView al;
        com.xunmeng.pinduoduo.timeline.c.ax axVar = new com.xunmeng.pinduoduo.timeline.c.ax(view.getContext());
        this.g = axVar;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.findViewById(R.id.pdd_res_0x7f090714).getLayoutParams();
        if (com.xunmeng.pinduoduo.timeline.b.ap.au()) {
            f = 10.0f;
        } else {
            f = 8.0f;
        }
        marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f091483);
        if (pDDRecyclerView != null) {
            pDDRecyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
            pDDRecyclerView.setAdapter(axVar);
            NestedRecyclerViewTrackableManager nestedRecyclerViewTrackableManager = new NestedRecyclerViewTrackableManager(pDDRecyclerView, axVar, axVar);
            ImpressionTracker impressionTracker = new ImpressionTracker(nestedRecyclerViewTrackableManager);
            com.xunmeng.pinduoduo.social.common.t.a aVar = new com.xunmeng.pinduoduo.social.common.t.a();
            if ((this.v instanceof BaseSocialFragment) && (al = ((BaseSocialFragment) this.v).al()) != null) {
                nestedRecyclerViewTrackableManager.setOuterVisibleContainer(al);
                nestedRecyclerViewTrackableManager.setOnScreenCalculator(new NestedOnScreenCalculator(nestedRecyclerViewTrackableManager));
                aVar.h(impressionTracker, nestedRecyclerViewTrackableManager, pDDRecyclerView, al, this.v);
            }
        }
    }
}
