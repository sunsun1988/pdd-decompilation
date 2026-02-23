package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.view.MallLotteryView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class fy extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.p> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24023a;
    private static final int l = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(74.0f);
    private final MallLotteryView m;

    private void n() {
        Moment moment;
        if (com.android.efix.d.c(new Object[0], this, f24023a, false, 23693).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iu", "0");
        if (this.i != 0 && (moment = ((com.xunmeng.pinduoduo.social.new_moments.a.p) this.i).f22316a) != null && !TextUtils.isEmpty(moment.getRouteUrl())) {
            RouterService.getInstance().builder(this.itemView.getContext(), moment.getRouteUrl()).t(com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment).pageElSn(8258365).click().track()).r();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.p pVar) {
        if (com.android.efix.d.c(new Object[]{pVar}, this, f24023a, false, 23706).f1422a) {
            return;
        }
        Moment moment = pVar.f22316a;
        if (moment != null && moment.getGoods() != null) {
            z(true);
            this.m.a(moment.getGoods(), l);
            return;
        }
        z(false);
    }

    public void g() {
        MallLotteryView mallLotteryView;
        if (!com.android.efix.d.c(new Object[0], this, f24023a, false, 17083).f1422a && (mallLotteryView = this.m) != null) {
            mallLotteryView.b();
        }
    }

    public fy(View view) {
        super(view);
        MallLotteryView mallLotteryView = (MallLotteryView) view.findViewById(R.id.pdd_res_0x7f091022);
        this.m = mallLotteryView;
        mallLotteryView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fz
            private final fy b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.h(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        n();
    }
}
