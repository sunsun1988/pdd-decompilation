package com.xunmeng.pinduoduo.social.topic.guidance.tipmanager;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.arch.foundation.a.c;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.topic.b.aj;
import com.xunmeng.pinduoduo.social.topic.b.al;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.timeline.guidance.a.d;
import com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.base.TipConfig;

/* compiled from: Pdd */
@TipConfig(priority = 800)
/* loaded from: classes6.dex */
public class TopicLikeTipManager extends AbstractTipManager<com.xunmeng.pinduoduo.social.topic.guidance.a.a> {
    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public boolean isValidPositionV2(View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        int displayHeight = ScreenUtil.getDisplayHeight(NewBaseApplication.getContext());
        int[] iArr = new int[2];
        frameLayout.getLocationOnScreen(iArr);
        if (globalVisibleRect && rect.top > iArr[1] + ScreenUtil.dip2px(41.0f) && rect.bottom < displayHeight) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public boolean validCondition() {
        return !((com.xunmeng.pinduoduo.social.topic.guidance.a.a) this.guideTip).r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object lambda$showTipDirectly$0$TopicLikeTipManager(d dVar) {
        return dVar.t(getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String lambda$showTipDirectly$1$TopicLikeTipManager(d dVar) {
        return dVar.s(getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager
    public void showTipDirectly(d dVar, RecyclerView recyclerView, final View view, ViewGroup viewGroup) {
        final TopicMoment topicMoment;
        super.showTipDirectly(dVar, recyclerView, view, viewGroup);
        Object j = f.c(dVar).h(new c(this) { // from class: com.xunmeng.pinduoduo.social.topic.guidance.tipmanager.a

            /* renamed from: a  reason: collision with root package name */
            private final TopicLikeTipManager f22608a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f22608a.lambda$showTipDirectly$0$TopicLikeTipManager((d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22608a = this;
            }
        }).j(null);
        String str = (String) f.c(dVar).h(new c(this) { // from class: com.xunmeng.pinduoduo.social.topic.guidance.tipmanager.b

            /* renamed from: a  reason: collision with root package name */
            private final TopicLikeTipManager f22609a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f22609a.lambda$showTipDirectly$1$TopicLikeTipManager((d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22609a = this;
            }
        }).j(null);
        if (j instanceof TopicMoment) {
            topicMoment = (TopicMoment) j;
        } else {
            topicMoment = new TopicMoment();
        }
        ((com.xunmeng.pinduoduo.social.topic.guidance.a.a) this.guideTip).f22604a = topicMoment;
        ((com.xunmeng.pinduoduo.social.topic.guidance.a.a) this.guideTip).B(new com.xunmeng.pinduoduo.timeline.guidance.a.a() { // from class: com.xunmeng.pinduoduo.social.topic.guidance.tipmanager.TopicLikeTipManager.1
            @Override // com.xunmeng.pinduoduo.timeline.guidance.a.a
            public void d() {
                aj.a(TimeStamp.getRealLocalTimeV2());
                al.a(view.getContext(), topicMoment).pageElSn(7344886).impr().track();
            }

            @Override // com.xunmeng.pinduoduo.timeline.guidance.a.a
            public void e() {
                com.xunmeng.pinduoduo.timeline.guidance.a.b.a(this);
            }
        });
        ((com.xunmeng.pinduoduo.social.topic.guidance.a.a) this.guideTip).j(this, view, viewGroup, str);
    }

    public TopicLikeTipManager(com.xunmeng.pinduoduo.social.topic.guidance.a.a aVar) {
        super(aVar);
    }
}
