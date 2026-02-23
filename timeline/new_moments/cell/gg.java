package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.view.MallUpdateBriefView;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class gg extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.s> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24027a;
    private static final int h = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(74.0f);
    private final MallUpdateBriefView l;
    private final FlexibleView m;

    private void n() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, f24027a, false, 23710).f1422a) {
            return;
        }
        Moment moment = (Moment) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.new_moments.a.s) this.i).h(gi.f24029a).j(null);
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(gk.f24031a).j(null);
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(gl.f24032a).j(0));
        MallUpdateInfo mallUpdateInfo = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(gm.f24033a).j(null);
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mallUpdateInfo).h(gn.f24034a).j(0L));
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mallUpdateInfo).h(go.f24035a).j(null);
        if (list != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        } else {
            i = 0;
        }
        if (i == 0) {
            return;
        }
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).h(gp.f24036a).j(null);
        Map<String, String> track = com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment).pageElSn(8074943).appendSafely("goods_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).h(gq.f24037a).j(null)).click().track();
        if (1 == i) {
            if (com.xunmeng.pinduoduo.util.x.a(this.itemView.getContext()) && !TextUtils.isEmpty(str2)) {
                RouterService.getInstance().builder(this.itemView.getContext(), str2).t(track).r();
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.ar.v(com.xunmeng.pinduoduo.social.common.util.au.a(this.itemView.getContext()), list, str, b, c);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.s sVar) {
        if (com.android.efix.d.c(new Object[]{sVar}, this, f24027a, false, 23714).f1422a) {
            return;
        }
        MallUpdateInfo mallUpdateInfo = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(sVar.f22316a).h(gr.f24038a).j(null);
        List<Moment.Goods> list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mallUpdateInfo).h(gj.f24030a).j(null);
        if (mallUpdateInfo != null && list != null && !list.isEmpty()) {
            this.l.setVisibility(0);
            this.l.a(list, h);
            return;
        }
        this.l.setVisibility(8);
    }

    public gg(View view) {
        super(view);
        this.l = (MallUpdateBriefView) view.findViewById(R.id.pdd_res_0x7f09068b);
        this.m = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ed9);
        view.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.gh

            /* renamed from: a  reason: collision with root package name */
            private final gg f24028a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f24028a.g(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24028a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean g(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.m.setVisibility(8);
                }
            } else {
                n();
                this.m.setVisibility(8);
            }
        } else {
            this.m.setVisibility(0);
        }
        return true;
    }
}
