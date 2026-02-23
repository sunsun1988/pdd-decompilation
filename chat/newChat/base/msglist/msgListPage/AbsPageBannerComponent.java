package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.chatBiz.view.utils.ViewWrapper;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MsgFlowComponent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class AbsPageBannerComponent extends AbsUIComponent<MsgPageProps> {
    private long addBannerTime;
    public boolean isOnAnimation;
    private MsgFlowComponent msgFlowComponent;
    private View pageRootView;
    public boolean showing;
    private View bannerView = null;
    private View bannerParent = null;
    private boolean hasFixPosition = false;

    public void dispatchAfterShowing(int i) {
        dispatchSingleEvent(Event.obtain("msg_head_update_banner_trigger_only_arrow", true));
        dispatchSingleEvent(Event.obtain("msg_set_recycler_header_offset", Integer.valueOf(i)));
    }

    public abstract View getBannerView();

    public abstract int getHeight();

    private boolean calculateIfNeedCoverListView() {
        MsgFlowComponent msgFlowComponent = this.msgFlowComponent;
        if (msgFlowComponent != null && msgFlowComponent.couldCoverWithPageBanner(getHeight())) {
            return true;
        }
        return false;
    }

    private void setCoverOverList() {
        ((ConstraintLayout.LayoutParams) this.bannerParent.getLayoutParams()).topToTop = R.id.pdd_res_0x7f09058b;
    }

    private void setUpList() {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.bannerParent.getLayoutParams();
        if (this.pageRootView == null) {
            this.pageRootView = findComponent("MsgListPageComponent").mUIView;
        }
        View view = this.pageRootView;
        if (view == null) {
            layoutParams.topToTop = R.id.pdd_res_0x7f09058b;
            return;
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09058b);
        ((ConstraintLayout.LayoutParams) findViewById.getLayoutParams()).topToBottom = this.bannerParent.getId();
        layoutParams.topToTop = -1;
        layoutParams.topToBottom = R.id.pdd_res_0x7f090589;
        layoutParams.bottomToTop = findViewById.getId();
    }

    private void show(boolean z) {
        View view = this.bannerView;
        if (view == null || this.showing) {
            return;
        }
        if (view.getVisibility() != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.bannerView, 0);
        }
        if (!z) {
            new ViewWrapper(this.bannerView).setHeight(getHeight());
            this.showing = true;
            dispatchAfterShowing(getHeight());
        } else if (this.isOnAnimation) {
        } else {
            this.isOnAnimation = true;
            final int height = getHeight();
            final ViewWrapper viewWrapper = new ViewWrapper(this.bannerView);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(viewWrapper, "height", 0, height);
            ofInt.setDuration(300L);
            ofInt.addListener(new ah() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent.1
                @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    AbsPageBannerComponent.this.showing = true;
                    AbsPageBannerComponent.this.isOnAnimation = false;
                    AbsPageBannerComponent.this.confirmTargetHeight(viewWrapper, height, "show");
                    AbsPageBannerComponent.this.dispatchAfterShowing(height);
                    AbsPageBannerComponent.this.onDownEnd();
                }
            });
            onDownStart();
            ofInt.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: showBanner */
    public void bridge$lambda$0$AbsPageBannerComponent() {
        if (this.bannerView != null && this.bannerParent != null) {
            if (!this.hasFixPosition) {
                this.msgFlowComponent.mUIView.post(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.b

                    /* renamed from: a  reason: collision with root package name */
                    private final AbsPageBannerComponent f12639a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12639a.lambda$showBanner$0$AbsPageBannerComponent();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12639a = this;
                    }
                });
            } else {
                show(true);
            }
        }
    }

    public void confirmTargetHeight(ViewWrapper viewWrapper, int i, String str) {
        if (viewWrapper != null && viewWrapper.getHeight() != i) {
            viewWrapper.setHeight(i);
        }
    }

    public void dismiss() {
        if (!this.showing || this.isOnAnimation) {
            return;
        }
        this.isOnAnimation = true;
        final ViewWrapper viewWrapper = new ViewWrapper(this.bannerView);
        ObjectAnimator ofInt = ObjectAnimator.ofInt(viewWrapper, "height", this.bannerView.getHeight(), 0);
        ofInt.setDuration(300L);
        ofInt.addListener(new ah() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent.2
            @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AbsPageBannerComponent.this.showing = false;
                AbsPageBannerComponent.this.isOnAnimation = false;
                AbsPageBannerComponent.this.dispatchSingleEvent(Event.obtain("msg_head_update_banner_trigger_only_arrow", false));
                AbsPageBannerComponent.this.confirmTargetHeight(viewWrapper, 0, "dismiss");
                AbsPageBannerComponent.this.dispatchSingleEvent(Event.obtain("msg_set_recycler_header_offset", 0));
                AbsPageBannerComponent.this.onUpEnd();
            }
        });
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.c

            /* renamed from: a  reason: collision with root package name */
            private final AbsPageBannerComponent f12640a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f12640a.lambda$dismiss$1$AbsPageBannerComponent(valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12640a = this;
            }
        });
        ofInt.start();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_inputpanel_keyboard_show", event.name)) {
            dismiss();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_head_banner_trigger_click", event.name) && (event.object instanceof Boolean)) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object)) {
                dismiss();
            } else {
                show(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$dismiss$1$AbsPageBannerComponent(ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue("height");
        if (animatedValue instanceof Integer) {
            com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) animatedValue);
            dispatchSingleEvent(Event.obtain("msg_reduce_recycler_header_to_height", animatedValue));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void tryShowBanner(boolean z) {
        if (this.bannerView == null) {
            this.bannerView = getBannerView();
            View view = this.bannerParent;
            if (view == null || !(view.getParent() instanceof ConstraintLayout)) {
                PLog.logW(com.pushsdk.a.d, "\u0005\u000731A", "0");
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731N", "0");
        com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.c c = ab.a().c(getProps().uid);
        if (c != null) {
            if (c.b) {
                setCoverOverList();
            } else {
                setUpList();
            }
            if (!c.f9566a) {
                show(false);
            } else {
                dispatchSingleEvent(Event.obtain("msg_head_update_banner_trigger_only_arrow", false));
            }
        } else if (z) {
        } else {
            long currentTimeMillis = 500 - (System.currentTimeMillis() - this.addBannerTime);
            if (currentTimeMillis > 0) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("AbsPageBannerComponent#showBanner", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.a

                    /* renamed from: a  reason: collision with root package name */
                    private final AbsPageBannerComponent f12631a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12631a.bridge$lambda$0$AbsPageBannerComponent();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12631a = this;
                    }
                }, currentTimeMillis);
            } else {
                bridge$lambda$0$AbsPageBannerComponent();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showBanner$0$AbsPageBannerComponent() {
        if (calculateIfNeedCoverListView()) {
            setCoverOverList();
        } else {
            setUpList();
        }
        show(true);
        this.hasFixPosition = true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.pageRootView = ((MsgListPageComponent) findComponent("MsgListPageComponent")).mUIView;
        AbsUIComponent findComponent = findComponent("MsgFlowComponent");
        if (findComponent instanceof MsgFlowComponent) {
            this.msgFlowComponent = (MsgFlowComponent) findComponent;
        }
        this.addBannerTime = System.currentTimeMillis();
        this.bannerParent = view;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentStop() {
        super.onComponentStop();
        if (this.bannerView != null && cacheEnable()) {
            com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.c cVar = new com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.c();
            cVar.b = calculateIfNeedCoverListView();
            cVar.f9566a = !this.showing;
            ab.a().b(getProps().uid, cVar);
        }
    }

    protected boolean cacheEnable() {
        return true;
    }

    protected void onDownEnd() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onDownStart() {
    }

    protected void onUpEnd() {
    }
}
