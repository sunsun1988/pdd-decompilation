package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v7.widget.LinearLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ct extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.g> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23952a;
    private final com.xunmeng.pinduoduo.timeline.c.as g;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.g gVar) {
        Moment moment;
        String str;
        if (com.android.efix.d.c(new Object[]{gVar}, this, f23952a, false, 23638).f1422a || (moment = gVar.f22316a) == null) {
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
        this.g.d(this.x, moment, str);
    }

    public ct(View view) {
        super(view);
        float f;
        com.xunmeng.pinduoduo.timeline.c.as asVar = new com.xunmeng.pinduoduo.timeline.c.as(view.getContext());
        this.g = asVar;
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f09145f);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.findViewById(R.id.pdd_res_0x7f090714).getLayoutParams();
        if (com.xunmeng.pinduoduo.timeline.b.ap.au()) {
            f = 10.0f;
        } else {
            f = 8.0f;
        }
        marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
        if (pDDRecyclerView != null) {
            pDDRecyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
            pDDRecyclerView.setAdapter(asVar);
        }
    }
}
