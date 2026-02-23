package com.xunmeng.pinduoduo.timeline.guidance.tipmanager;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.base.TipConfig;
import com.xunmeng.pinduoduo.timeline.service.di;

/* compiled from: Pdd */
@TipConfig(priority = 900)
/* loaded from: classes6.dex */
public class MomentsUgcLikeEnterTLTipManager extends AbstractTipManager<com.xunmeng.pinduoduo.timeline.guidance.b.a> {
    private static final int POPUP_SHOW_LIMIT_CNT = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.like_guide_tip_show_daily", "1"), 1);
    protected int curUserShowCnt;
    protected boolean isExceedShowCntLimit;
    protected boolean isSameDay;

    public String getShowingMomentSN() {
        if (((com.xunmeng.pinduoduo.timeline.guidance.b.a) this.guideTip).s) {
            return ((com.xunmeng.pinduoduo.timeline.guidance.b.a) this.guideTip).f23299a;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public boolean isValidPositionV2(View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        int displayHeight = ScreenUtil.getDisplayHeight(NewBaseApplication.getContext());
        if (globalVisibleRect && rect.top > ScreenUtil.getStatusBarHeight(view.getContext()) + ScreenUtil.dip2px(108.0f) && rect.bottom < displayHeight) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public boolean validCondition() {
        boolean z;
        if (this.curUserShowCnt >= POPUP_SHOW_LIMIT_CNT) {
            z = true;
        } else {
            z = false;
        }
        if ((!this.isSameDay || !z) && !((com.xunmeng.pinduoduo.timeline.guidance.b.a) this.guideTip).r) {
            return true;
        }
        return false;
    }

    public MomentsUgcLikeEnterTLTipManager(com.xunmeng.pinduoduo.timeline.guidance.b.a aVar) {
        super(aVar);
        this.isSameDay = DateUtil.isSameDay2(di.K(), p.c(TimeStamp.getRealLocalTime()));
        int M = di.M();
        this.curUserShowCnt = M;
        if (!this.isSameDay && M != 0) {
            this.curUserShowCnt = 0;
        }
        this.isExceedShowCntLimit = this.curUserShowCnt >= POPUP_SHOW_LIMIT_CNT;
    }

    public void hidePopup(String str) {
        if (isShowingTip() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(((com.xunmeng.pinduoduo.timeline.guidance.b.a) this.guideTip).f23299a) && TextUtils.equals(str, ((com.xunmeng.pinduoduo.timeline.guidance.b.a) this.guideTip).f23299a)) {
            super.hidePopup();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String lambda$showTipDirectly$0$MomentsUgcLikeEnterTLTipManager(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar) {
        return dVar.s(getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object lambda$showTipDirectly$1$MomentsUgcLikeEnterTLTipManager(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar) {
        return dVar.t(getClass().getCanonicalName());
    }

    protected void recordPopupCount() {
        di.L(p.c(TimeStamp.getRealLocalTime()));
        int i = this.curUserShowCnt + 1;
        this.curUserShowCnt = i;
        di.N(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public void showTipDirectly(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar, RecyclerView recyclerView, final View view, ViewGroup viewGroup) {
        final Moment moment;
        super.showTipDirectly(dVar, recyclerView, view, viewGroup);
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(dVar).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.guidance.tipmanager.b

            /* renamed from: a  reason: collision with root package name */
            private final MomentsUgcLikeEnterTLTipManager f23326a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23326a.lambda$showTipDirectly$0$MomentsUgcLikeEnterTLTipManager((com.xunmeng.pinduoduo.timeline.guidance.a.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23326a = this;
            }
        }).j(null);
        Object j = com.xunmeng.pinduoduo.arch.foundation.b.f.c(dVar).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.guidance.tipmanager.c

            /* renamed from: a  reason: collision with root package name */
            private final MomentsUgcLikeEnterTLTipManager f23327a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23327a.lambda$showTipDirectly$1$MomentsUgcLikeEnterTLTipManager((com.xunmeng.pinduoduo.timeline.guidance.a.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23327a = this;
            }
        }).j(null);
        if (j instanceof Moment) {
            moment = (Moment) j;
        } else {
            moment = new Moment();
        }
        String str2 = this.TAG;
        PLog.logI(str2, "findTipsInHolderInternalV2: broadcastSn = " + moment.getBroadcastSn(), "0");
        ((com.xunmeng.pinduoduo.timeline.guidance.b.a) this.guideTip).f23299a = moment.getBroadcastSn();
        ((com.xunmeng.pinduoduo.timeline.guidance.b.a) this.guideTip).B(new com.xunmeng.pinduoduo.timeline.guidance.a.a() { // from class: com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsUgcLikeEnterTLTipManager.1
            @Override // com.xunmeng.pinduoduo.timeline.guidance.a.a
            public void d() {
                MomentsUgcLikeEnterTLTipManager.this.recordPopupCount();
                int tipCode = moment.getTipCode();
                String str3 = MomentsUgcLikeEnterTLTipManager.this.TAG;
                PLog.logI(str3, "leadingLikeWord: " + tipCode, "0");
                com.xunmeng.pinduoduo.social.common.util.h.a(view.getContext(), moment).pageElSn(5371984).append("leading_like_word", tipCode).impr().track();
            }

            @Override // com.xunmeng.pinduoduo.timeline.guidance.a.a
            public void e() {
                com.xunmeng.pinduoduo.timeline.guidance.a.b.a(this);
            }
        });
        ((com.xunmeng.pinduoduo.timeline.guidance.b.a) this.guideTip).j(this, view, viewGroup, str);
    }
}
