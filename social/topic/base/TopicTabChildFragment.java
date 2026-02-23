package com.xunmeng.pinduoduo.social.topic.base;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.social.topic.base.j;
import com.xunmeng.pinduoduo.social.topic.viewmodel.BaseTopicViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class TopicTabChildFragment<DR extends j, VM extends BaseTopicViewModel<DR>> extends BaseTopicFragment<DR, VM> implements com.xunmeng.pinduoduo.social.topic.interfaces.b {
    private com.xunmeng.pinduoduo.social.topic.interfaces.c i;
    private boolean j;

    protected boolean c() {
        com.xunmeng.pinduoduo.social.topic.interfaces.c cVar = this.i;
        if (cVar != null && cVar.d(this)) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.b
    public void d() {
        PLog.logI("TopicTabChildFragment", toString() + " onCurrent", "0");
        onBecomeVisible(true, VisibleType.onTabChange);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.b
    public void e() {
        PLog.logI("TopicTabChildFragment", toString() + " onLeave", "0");
        onBecomeVisible(false, VisibleType.onTabChange);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.b
    public void g(boolean z) {
        onBecomeVisible(!z, VisibleType.onParentHiddenChange);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public final void visibilityChangeOnResume() {
        if (this.j) {
            this.j = false;
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "TopicTabChildFragment#visibilityChangeOnResume", new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.topic.base.h

                /* renamed from: a  reason: collision with root package name */
                private final TopicTabChildFragment f22405a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22405a.h();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22405a = this;
                }
            }, 50L);
            return;
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void h() {
        Fragment parentFragment = getParentFragment();
        if ((parentFragment == null || !parentFragment.isHidden()) && c() && !isHidden()) {
            onBecomeVisible(true, VisibleType.onResumeChange);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.b
    public String f() {
        return getTag();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseTopicFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected void visibilityChangeOnPause() {
        Fragment parentFragment = getParentFragment();
        if ((parentFragment == null || !parentFragment.isHidden()) && c() && !isHidden()) {
            onBecomeVisible(false, VisibleType.onResumeChange);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.b
    public void a(com.xunmeng.pinduoduo.social.topic.interfaces.c cVar) {
        this.i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void registerEpvTracker() {
    }
}
