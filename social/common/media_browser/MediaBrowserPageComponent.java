package com.xunmeng.pinduoduo.social.common.media_browser;

import android.app.Activity;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.media_browser.service.PxqMediaBrowserService;
import com.xunmeng.router.Router;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MediaBrowserPageComponent extends AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> {
    private AbsUiComponent backComponent;
    private AbsUiComponent bottomCommentComponent;
    private AbsUiComponent danMuComponent;
    private AbsUiComponent entranceComponent;
    private AbsUiComponent expandTextComponent;
    private AbsUiComponent goodsCardComponent;
    public com.xunmeng.pinduoduo.social.common.component.a iEventHandler;
    private IndicatorComponent indicatorComponent;
    public View rootView;
    private AbsUiComponent shareComponent;
    private AbsUiComponent shareProgressComponent;
    private ThumbUpAnimationComponent thumbUpAnimationComponent;
    private AbsUiComponent thumbUpComponent;
    private ThumbUpGuideComponent thumbUpGuideComponent;
    private AbsUiComponent userInfoComponent;

    private void addBackComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar.m).h(du.f21953a).j(new BackComponent());
        this.backComponent = absUiComponent;
        if (absUiComponent != null) {
            addChildComponent(this.backComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091216), aVar);
        }
    }

    private void addDanMuComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar.m).h(cw.f21934a).j(null);
        this.danMuComponent = absUiComponent;
        if (absUiComponent != null) {
            addChildComponent(this.danMuComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091219), aVar);
        }
    }

    private void addExpandTextComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        this.expandTextComponent = new ExpandTextComponent();
        addChildComponent(this.expandTextComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09121a), aVar);
    }

    private void addIndicatorComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        this.indicatorComponent = new IndicatorComponent();
        ConstraintLayout constraintLayout = (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09121d);
        if (aVar.p) {
            android.support.constraint.a aVar2 = new android.support.constraint.a();
            aVar2.a((ConstraintLayout) this.rootView);
            aVar2.g(constraintLayout.getId(), 7);
            aVar2.f(constraintLayout.getId(), 6, 0, 6);
            aVar2.f(constraintLayout.getId(), 7, 0, 7);
            aVar2.c((ConstraintLayout) this.rootView);
        } else if (isMall()) {
            android.support.constraint.a aVar3 = new android.support.constraint.a();
            aVar3.a((ConstraintLayout) this.rootView);
            aVar3.g(constraintLayout.getId(), 7);
            aVar3.e(constraintLayout.getId(), 7, 0, 7, ScreenUtil.dip2px(12.0f));
            aVar3.c((ConstraintLayout) this.rootView);
        }
        addChildComponent(this.indicatorComponent, this.mContext, constraintLayout, aVar);
    }

    private void addShareComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar.m).h(dw.f21955a).j(null);
        this.shareComponent = absUiComponent;
        if (absUiComponent != null) {
            addChildComponent(this.shareComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091220), aVar);
        }
    }

    private void addThumbUpAnimationComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        this.thumbUpAnimationComponent = new ThumbUpAnimationComponent();
        addChildComponent(this.thumbUpAnimationComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091222), aVar);
    }

    private void addThumbUpGuideComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        if (aVar.f21888a != null && TextUtils.equals(aVar.f21888a, "xqq_media_browser")) {
            if (!com.xunmeng.pinduoduo.social.common.util.y.m("app_pxg_topic_video") && !com.xunmeng.pinduoduo.social.common.util.y.m(aVar.f21888a)) {
                ThumbUpGuideComponent thumbUpGuideComponent = new ThumbUpGuideComponent();
                this.thumbUpGuideComponent = thumbUpGuideComponent;
                addChildComponent(thumbUpGuideComponent, this.mContext, this.rootView, aVar);
                com.xunmeng.pinduoduo.social.common.util.y.l("app_pxg_topic_video");
                com.xunmeng.pinduoduo.social.common.util.y.l(aVar.f21888a);
                return;
            }
            return;
        }
        PxqMediaBrowserService pxqMediaBrowserService = (PxqMediaBrowserService) Router.build("app_route_pxq_media_browser_service").getModuleService(PxqMediaBrowserService.class);
        if (!pxqMediaBrowserService.isMomentsPhotoBrowseDoubleUpGuide() && !com.xunmeng.pinduoduo.social.common.util.y.m(aVar.f21888a)) {
            ThumbUpGuideComponent thumbUpGuideComponent2 = new ThumbUpGuideComponent();
            this.thumbUpGuideComponent = thumbUpGuideComponent2;
            addChildComponent(thumbUpGuideComponent2, this.mContext, this.rootView, aVar);
            pxqMediaBrowserService.updateMomentsPhotoBrowseDoubleUpGuide();
            com.xunmeng.pinduoduo.social.common.util.y.l(aVar.f21888a);
        }
    }

    private void addUserInfoComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar.m).h(dv.f21954a).j(null);
        this.userInfoComponent = absUiComponent;
        if (absUiComponent != null) {
            addChildComponent(this.userInfoComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091223), aVar);
        }
    }

    private void handleTopMaskView() {
        int l;
        View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f091ee1);
        Activity activity = getActivity();
        if (activity != null) {
            if (com.xunmeng.pinduoduo.basekit.c.e.c(activity)) {
                l = 0;
            } else {
                l = BarUtils.l(activity);
            }
            PLog.logI("MediaBrowserPageComponent", "handleTopMaskView: statusBarHeight = " + l, "0");
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            layoutParams.height = ScreenUtil.dip2px(54.0f) + l;
            findViewById.setLayoutParams(layoutParams);
            ConstraintLayout constraintLayout = (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091216);
            if (constraintLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) constraintLayout.getLayoutParams();
                marginLayoutParams.topMargin = l + ScreenUtil.dip2px(13.0f);
                constraintLayout.setLayoutParams(marginLayoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Boolean lambda$handleBroadcastEvent$3$MediaBrowserPageComponent(PhotoBrowserItemConfig photoBrowserItemConfig) {
        boolean z;
        if (photoBrowserItemConfig != null && !TextUtils.isEmpty(photoBrowserItemConfig.getVideoUrl())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleBroadcastEvent$6$MediaBrowserPageComponent(boolean z, View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        float f;
        if (z) {
            f = 54.0f;
        } else {
            f = 52.0f;
        }
        marginLayoutParams.bottomMargin = ScreenUtil.dip2px(f);
        view.setLayoutParams(marginLayoutParams);
        view.requestLayout();
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    protected void handleBroadcastEvent(Event event) {
        if (TextUtils.equals(event.name, "event_page_select")) {
            final int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.object).g(cs.f21930a).h(ct.f21931a).j(0));
            final boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().j).h(de.f21942a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(b) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.dp

                /* renamed from: a  reason: collision with root package name */
                private final int f21950a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return MediaBrowserPageComponent.lambda$handleBroadcastEvent$2$MediaBrowserPageComponent(this.f21950a, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21950a = b;
                }
            }).h(dr.f21951a).j(false));
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.mUiView).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(g) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.ds
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    MediaBrowserPageComponent.lambda$handleBroadcastEvent$7$MediaBrowserPageComponent(this.b, (View) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = g;
                }
            });
        } else if (TextUtils.equals(event.name, "event_expand_text_click")) {
            com.xunmeng.pinduoduo.social.common.h.a.b(new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.dt

                /* renamed from: a  reason: collision with root package name */
                private final MediaBrowserPageComponent f21952a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f21952a.lambda$handleBroadcastEvent$13$MediaBrowserPageComponent();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21952a = this;
                }
            }, "MediaBrowserPageComponent#EVENT_EXPAND_TEXT_CLICK");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public boolean handleSingleEvent(Event event) {
        com.xunmeng.pinduoduo.social.common.component.a aVar = this.iEventHandler;
        if (aVar != null && aVar.a(event)) {
            return true;
        }
        return false;
    }

    private void addBottomCommentComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(dd.f21941a).h(df.f21943a).j(null);
        this.bottomCommentComponent = absUiComponent;
        if (absUiComponent != null) {
            addChildComponent(this.bottomCommentComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091218), aVar);
        }
    }

    private void addEntranceComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(cx.f21935a).h(cy.f21936a).j(null);
        this.entranceComponent = absUiComponent;
        if (absUiComponent != null) {
            addChildComponent(this.entranceComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09121b), aVar);
        }
    }

    private void addGoodsCardComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(cu.f21932a).h(cv.f21933a).j(null);
        this.goodsCardComponent = absUiComponent;
        if (absUiComponent != null) {
            addChildComponent(this.goodsCardComponent, this.mContext, (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09121e), aVar);
        }
    }

    private void addShareProgressComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(db.f21939a).h(dc.f21940a).j(null);
        this.shareProgressComponent = absUiComponent;
        if (absUiComponent != null) {
            addChildComponent(absUiComponent, this.mContext, this.rootView, aVar);
        }
    }

    private void addThumbUpComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(cz.f21937a).h(da.f21938a).j(null);
        this.thumbUpComponent = absUiComponent;
        if (absUiComponent != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091221);
            if (isMall()) {
                android.support.constraint.a aVar2 = new android.support.constraint.a();
                aVar2.a((ConstraintLayout) this.rootView);
                aVar2.g(constraintLayout.getId(), 4);
                aVar2.e(constraintLayout.getId(), 4, 0, 4, ScreenUtil.dip2px(50.0f));
                aVar2.c((ConstraintLayout) this.rootView);
            }
            addChildComponent(this.thumbUpComponent, this.mContext, constraintLayout, aVar);
        }
    }

    private boolean isMall() {
        return TextUtils.equals(getProps().b, "pxq_mall_update");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleBroadcastEvent$10$MediaBrowserPageComponent(TextView textView, ViewGroup.MarginLayoutParams marginLayoutParams, View view, TextView textView2) {
        marginLayoutParams.height = textView.getHeight() + ScreenUtil.dip2px(30.0f);
        view.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleBroadcastEvent$11$MediaBrowserPageComponent(View view, final View view2, final ViewGroup.MarginLayoutParams marginLayoutParams) {
        final TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09185a);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(textView).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(textView, marginLayoutParams, view2) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.dl
            private final TextView b;
            private final ViewGroup.MarginLayoutParams c;
            private final View d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                MediaBrowserPageComponent.lambda$handleBroadcastEvent$10$MediaBrowserPageComponent(this.b, this.c, this.d, (TextView) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = textView;
                this.c = marginLayoutParams;
                this.d = view2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleBroadcastEvent$12$MediaBrowserPageComponent(final View view) {
        final View findViewById = view.findViewById(R.id.pdd_res_0x7f091df7);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(findViewById).h(dh.f21944a).g(di.f21945a).h(dj.f21946a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view, findViewById) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.dk
            private final View b;
            private final View c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                MediaBrowserPageComponent.lambda$handleBroadcastEvent$11$MediaBrowserPageComponent(this.b, this.c, (ViewGroup.MarginLayoutParams) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = view;
                this.c = findViewById;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ PhotoBrowserItemConfig lambda$handleBroadcastEvent$2$MediaBrowserPageComponent(int i, List list) {
        return (PhotoBrowserItemConfig) com.xunmeng.pinduoduo.social.common.util.a.h(list, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleBroadcastEvent$7$MediaBrowserPageComponent(final boolean z, View view) {
        final View findViewById = view.findViewById(R.id.pdd_res_0x7f091df7);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(findViewById).h(dm.f21947a).g(dn.f21948a).h(Cdo.f21949a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(z, findViewById) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.dq
            private final boolean b;
            private final View c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                MediaBrowserPageComponent.lambda$handleBroadcastEvent$6$MediaBrowserPageComponent(this.b, this.c, (ViewGroup.MarginLayoutParams) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = z;
                this.c = findViewById;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$handleBroadcastEvent$13$MediaBrowserPageComponent() {
        if (isContextValid()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.mUiView).f(dg.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        super.onComponentCreate(context, view, (View) aVar);
        this.rootView = view.findViewById(R.id.pdd_res_0x7f09045e);
        handleTopMaskView();
        addBackComponent(aVar);
        addIndicatorComponent(aVar);
        if (!aVar.p) {
            addUserInfoComponent(aVar);
            addShareComponent(aVar);
            addExpandTextComponent(aVar);
            addGoodsCardComponent(aVar);
            addDanMuComponent(aVar);
            addEntranceComponent(aVar);
            addThumbUpComponent(aVar);
            addBottomCommentComponent(aVar);
            addThumbUpAnimationComponent(aVar);
            addThumbUpGuideComponent(aVar);
            addShareProgressComponent(aVar);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091df7), 0);
        }
        this.mUiView = this.rootView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$0$MediaBrowserPageComponent(Object obj) {
        return obj instanceof Integer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Integer lambda$handleBroadcastEvent$1$MediaBrowserPageComponent(Object obj) {
        return (Integer) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$4$MediaBrowserPageComponent(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ViewGroup.MarginLayoutParams lambda$handleBroadcastEvent$5$MediaBrowserPageComponent(ViewGroup.LayoutParams layoutParams) {
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$8$MediaBrowserPageComponent(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ViewGroup.MarginLayoutParams lambda$handleBroadcastEvent$9$MediaBrowserPageComponent(ViewGroup.LayoutParams layoutParams) {
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "MediaBrowserComponent";
    }

    public int getResLayoutId() {
        return R.layout.pdd_res_0x7f0c0564;
    }
}
