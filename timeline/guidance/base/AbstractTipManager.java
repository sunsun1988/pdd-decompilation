package com.xunmeng.pinduoduo.timeline.guidance.base;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.timeline.guidance.PXQPageTipMediatorV2;
import com.xunmeng.pinduoduo.timeline.guidance.base.c;
import com.xunmeng.pinduoduo.util.x;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class AbstractTipManager<T extends c> implements DefaultLifecycleObserver, Comparable<AbstractTipManager<?>> {
    public Object distinctTag;
    protected T guideTip;
    public boolean hideTemporarily;
    public boolean onList;
    public int priority;
    public boolean showOnResume;
    public boolean showOnceOnPage;
    public com.xunmeng.pinduoduo.timeline.guidance.a.d showingTipCellItem;
    public PXQPageTipMediatorV2 tipMediatorV2;
    public String TAG = "PXQGuidance.AbstractTipManager";
    public boolean globalLayoutValid = true;
    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: com.xunmeng.pinduoduo.timeline.guidance.base.a

        /* renamed from: a  reason: collision with root package name */
        private final AbstractTipManager f23304a;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f23304a.lambda$new$0$AbstractTipManager();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f23304a = this;
        }
    };

    public void hidePopupOnListLayoutChanged() {
        this.hideTemporarily = true;
        this.guideTip.E(this);
    }

    public abstract boolean isValidPositionV2(View view, FrameLayout frameLayout);

    public void reset() {
        this.onGlobalLayoutListener = null;
    }

    public abstract boolean validCondition();

    @Override // java.lang.Comparable
    public int compareTo(AbstractTipManager<?> abstractTipManager) {
        if (abstractTipManager != null) {
            return abstractTipManager.priority - this.priority;
        }
        return 1;
    }

    public void findTipsInHolder(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar, RecyclerView recyclerView, ViewGroup viewGroup) {
        View p;
        PXQPageTipMediatorV2 pXQPageTipMediatorV2 = this.tipMediatorV2;
        if (pXQPageTipMediatorV2 == null || pXQPageTipMediatorV2.isHigherPriorityTipShowing(this)) {
            return;
        }
        if (dVar != null && (p = dVar.p(getClass().getCanonicalName())) != null) {
            if (isShowingTip()) {
                PLog.logI(this.TAG, "\u0005\u00075dn", "0");
                com.xunmeng.pinduoduo.timeline.extension.cmt.a.a("tipMediator", "isShowingTip").o();
                return;
            }
            showTipDirectly(dVar, recyclerView, p, viewGroup);
            return;
        }
        PLog.logI(this.TAG, "\u0005\u00075dm", "0");
        com.xunmeng.pinduoduo.timeline.extension.cmt.a.a("tipMediator", "tipCellItemInvalidData").o();
    }

    public Object getData() {
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.showingTipCellItem).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.guidance.base.b

            /* renamed from: a  reason: collision with root package name */
            private final AbstractTipManager f23305a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23305a.lambda$getData$1$AbstractTipManager((com.xunmeng.pinduoduo.timeline.guidance.a.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23305a = this;
            }
        }).j(null);
    }

    public void hidePopup() {
        this.guideTip.C();
    }

    public boolean isShowingTip() {
        return this.guideTip.s;
    }

    public boolean isShownTip() {
        return this.guideTip.r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$AbstractTipManager() {
        com.xunmeng.pinduoduo.timeline.guidance.a.d dVar;
        if (this.globalLayoutValid && this.guideTip.p != null && this.guideTip.o != null && x.a(this.guideTip.o.getContext()) && isShowingTip() && this.distinctTag != null && (dVar = this.showingTipCellItem) != null && com.xunmeng.pinduoduo.basekit.util.q.a(dVar.r(getClass().getCanonicalName()), this.distinctTag)) {
            T t = this.guideTip;
            int a2 = t.a(t.p);
            T t2 = this.guideTip;
            int f = t2.f(t2.p);
            String str = this.TAG;
            PLog.logI(str, "onGlobalLayout: x = " + a2 + ",y = " + f, "0");
            if (f > 0) {
                this.guideTip.o.setTranslationY(f);
            }
        }
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        PLog.logD(this.TAG, "\u0005\u00071nm", "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showTipDirectly(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar, RecyclerView recyclerView, View view, ViewGroup viewGroup) {
        this.guideTip.g(recyclerView);
        this.distinctTag = dVar.r(getClass().getCanonicalName());
        this.showingTipCellItem = dVar;
    }

    public void showTipOnListDataChanged(View view) {
        this.guideTip.D(this, view);
    }

    public AbstractTipManager(T t) {
        this.guideTip = t;
    }

    public void findTipsInHolderManually(RecyclerView.ViewHolder viewHolder, RecyclerView recyclerView, boolean z) {
        PXQPageTipMediatorV2 pXQPageTipMediatorV2;
        if (!isShowingTip() && (pXQPageTipMediatorV2 = this.tipMediatorV2) != null) {
            if (z) {
                pXQPageTipMediatorV2.hideAllPopup();
            } else if (pXQPageTipMediatorV2.isHigherPriorityTipShowing(this)) {
                return;
            }
            if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.guidance.a.d) {
                findTipsInHolderManuallyInternalV2((com.xunmeng.pinduoduo.timeline.guidance.a.d) viewHolder, recyclerView, this.tipMediatorV2.getContainer());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object lambda$getData$1$AbstractTipManager(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar) {
        return dVar.t(getClass().getCanonicalName());
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.a(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        reset();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        hidePopup();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.b(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.e(this, lifecycleOwner);
    }

    public void setTag(String str) {
        this.TAG = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void findTipsInHolderManuallyInternalV2(com.xunmeng.pinduoduo.timeline.guidance.a.d dVar, RecyclerView recyclerView, FrameLayout frameLayout) {
    }
}
