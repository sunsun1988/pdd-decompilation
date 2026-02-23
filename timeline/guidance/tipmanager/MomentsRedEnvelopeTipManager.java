package com.xunmeng.pinduoduo.timeline.guidance.tipmanager;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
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
@TipConfig(priority = 1100)
/* loaded from: classes6.dex */
public class MomentsRedEnvelopeTipManager extends AbstractTipManager<com.xunmeng.pinduoduo.timeline.guidance.b.c> {
    public static final int GUIDANCE_TIP_HEIGHT = ScreenUtil.dip2px(45.0f);
    public int curUserShowCnt;
    private boolean isExceedShowCntLimit;
    private final boolean isSameDay;

    static /* synthetic */ int access$012(MomentsRedEnvelopeTipManager momentsRedEnvelopeTipManager, int i) {
        int i2 = momentsRedEnvelopeTipManager.curUserShowCnt + i;
        momentsRedEnvelopeTipManager.curUserShowCnt = i2;
        return i2;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public boolean isValidPositionV2(View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        boolean localVisibleRect = view.getLocalVisibleRect(rect);
        int displayHeight = ScreenUtil.getDisplayHeight(NewBaseApplication.getContext());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int dip2px = ScreenUtil.dip2px(46.0f) + ScreenUtil.getStatusBarHeight(NewBaseApplication.getContext());
        if (!localVisibleRect || rect.height() <= 0 || displayHeight <= 0) {
            return false;
        }
        if (l.b(iArr, 1) < displayHeight / 2 && (l.b(iArr, 1) <= dip2px || dip2px + GUIDANCE_TIP_HEIGHT > l.b(iArr, 1))) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public boolean validCondition() {
        boolean z;
        if (this.curUserShowCnt >= 3) {
            z = true;
        } else {
            z = false;
        }
        this.isExceedShowCntLimit = z;
        if ((!this.isSameDay || !z) && !((com.xunmeng.pinduoduo.timeline.guidance.b.c) this.guideTip).r) {
            return true;
        }
        return false;
    }

    public MomentsRedEnvelopeTipManager(com.xunmeng.pinduoduo.timeline.guidance.b.c cVar) {
        super(cVar);
        boolean isSameDay2 = DateUtil.isSameDay2(di.r(), p.c(TimeStamp.getRealLocalTime()));
        this.isSameDay = isSameDay2;
        int t = di.t();
        this.curUserShowCnt = t;
        if (!isSameDay2 && t != 0) {
            this.curUserShowCnt = 0;
        }
        this.isExceedShowCntLimit = this.curUserShowCnt >= 3;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public void hidePopup() {
        super.hidePopup();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dj", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String lambda$showTipDirectly$0$MomentsRedEnvelopeTipManager(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar) {
        return dVar.s(getClass().getCanonicalName());
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    protected void showTipDirectly(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar, RecyclerView recyclerView, final View view, ViewGroup viewGroup) {
        super.showTipDirectly(dVar, recyclerView, view, viewGroup);
        final Object t = dVar.t(getClass().getCanonicalName());
        ((com.xunmeng.pinduoduo.timeline.guidance.b.c) this.guideTip).B(new com.xunmeng.pinduoduo.timeline.guidance.a.a() { // from class: com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsRedEnvelopeTipManager.1
            @Override // com.xunmeng.pinduoduo.timeline.guidance.a.a
            public void d() {
                Moment moment;
                Context context = view.getContext();
                Object obj = t;
                if (obj instanceof Moment) {
                    moment = (Moment) obj;
                } else {
                    moment = null;
                }
                com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(2633647).impr().track();
                di.s(p.c(TimeStamp.getRealLocalTime()));
                MomentsRedEnvelopeTipManager.access$012(MomentsRedEnvelopeTipManager.this, 1);
                di.u(MomentsRedEnvelopeTipManager.this.curUserShowCnt);
            }

            @Override // com.xunmeng.pinduoduo.timeline.guidance.a.a
            public void e() {
            }
        });
        ((com.xunmeng.pinduoduo.timeline.guidance.b.c) this.guideTip).j(this, view, viewGroup, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(dVar).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.guidance.tipmanager.a

            /* renamed from: a  reason: collision with root package name */
            private final MomentsRedEnvelopeTipManager f23325a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23325a.lambda$showTipDirectly$0$MomentsRedEnvelopeTipManager((com.xunmeng.pinduoduo.timeline.guidance.a.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23325a = this;
            }
        }).j(null));
    }
}
