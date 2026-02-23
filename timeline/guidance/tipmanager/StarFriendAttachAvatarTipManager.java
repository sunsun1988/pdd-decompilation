package com.xunmeng.pinduoduo.timeline.guidance.tipmanager;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.b.bj;
import com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.base.TipConfig;
import com.xunmeng.pinduoduo.timeline.service.di;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@TipConfig(priority = -1, showOnceOnPage = false)
/* loaded from: classes6.dex */
public class StarFriendAttachAvatarTipManager extends AbstractTipManager<com.xunmeng.pinduoduo.timeline.guidance.b.g> {
    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public boolean isValidPositionV2(View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        if (view.getLocalVisibleRect(rect) && rect.height() > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$findTipsInHolderManuallyInternalV2$0$StarFriendAttachAvatarTipManager(View view, FrameLayout frameLayout, int i, int i2) {
        String str;
        com.xunmeng.pinduoduo.timeline.guidance.b.g gVar = (com.xunmeng.pinduoduo.timeline.guidance.b.g) this.guideTip;
        Object[] objArr = new Object[1];
        if (i2 == 1) {
            str = ImString.get(R.string.app_timeline_male);
        } else {
            str = ImString.get(R.string.app_timeline_female);
        }
        objArr[0] = str;
        gVar.j(this, view, frameLayout, ImString.getString(i, objArr));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public void findTipsInHolderManuallyInternalV2(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar, RecyclerView recyclerView, final FrameLayout frameLayout) {
        final View p;
        super.findTipsInHolderManuallyInternalV2(dVar, recyclerView, frameLayout);
        if (!((com.xunmeng.pinduoduo.timeline.guidance.b.g) this.guideTip).r && dVar != null && (p = dVar.p(getClass().getCanonicalName())) != null && p.getVisibility() == 0 && frameLayout != null) {
            Object t = dVar.t(getClass().getCanonicalName());
            if (!(t instanceof Moment)) {
                return;
            }
            Moment moment = (Moment) t;
            final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(d.f23328a).h(e.f23329a).j(com.pushsdk.a.d);
            if (bj.k(str, 0) && isValidPositionV2(p, frameLayout)) {
                this.distinctTag = dVar.r(getClass().getCanonicalName());
                this.showingTipCellItem = dVar;
                ((com.xunmeng.pinduoduo.timeline.guidance.b.g) this.guideTip).g(recyclerView);
                ((com.xunmeng.pinduoduo.timeline.guidance.b.g) this.guideTip).i = moment;
                ((com.xunmeng.pinduoduo.timeline.guidance.b.g) this.guideTip).B(new com.xunmeng.pinduoduo.timeline.guidance.a.a() { // from class: com.xunmeng.pinduoduo.timeline.guidance.tipmanager.StarFriendAttachAvatarTipManager.1
                    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.a
                    public void d() {
                        di.R(str, true);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.a
                    public void e() {
                    }
                });
                final int b = p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getUser()).h(f.f23330a).j(0));
                ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "PXQGuidance.StarFriendAttachAvatarTipManager#showPopup", new Runnable(this, p, frameLayout, R.string.app_timeline_star_friends_add_friends_add_tip_text_moments, b) { // from class: com.xunmeng.pinduoduo.timeline.guidance.tipmanager.g

                    /* renamed from: a  reason: collision with root package name */
                    private final StarFriendAttachAvatarTipManager f23331a;
                    private final View b;
                    private final FrameLayout c;
                    private final int d;
                    private final int e;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f23331a.lambda$findTipsInHolderManuallyInternalV2$0$StarFriendAttachAvatarTipManager(this.b, this.c, this.d, this.e);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23331a = this;
                        this.b = p;
                        this.c = frameLayout;
                        this.d = r4;
                        this.e = b;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public void showTipDirectly(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar, RecyclerView recyclerView, View view, ViewGroup viewGroup) {
        super.showTipDirectly(dVar, recyclerView, view, viewGroup);
    }

    public StarFriendAttachAvatarTipManager(com.xunmeng.pinduoduo.timeline.guidance.b.g gVar) {
        super(gVar);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public boolean validCondition() {
        return false;
    }
}
