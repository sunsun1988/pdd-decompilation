package com.xunmeng.pinduoduo.chat.daren.plugin.headBanner;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HeaderBannerComponent extends AbsUIComponent<MsgPageProps> {
    private View followLayout;
    private c mPresenter;
    private View mRootView;
    private boolean isFollowInflated = false;
    private boolean isFollowExposed = false;

    private void exposeLog() {
        if (this.isFollowExposed) {
            return;
        }
        this.isFollowExposed = true;
        NewEventTrackerUtils.with(this.followLayout.getContext()).pageElSn(2011931).impr().track();
    }

    private void inflate() {
        if (this.isFollowInflated) {
            return;
        }
        this.isFollowInflated = true;
        ((ViewStub) this.mRootView.findViewById(R.id.pdd_res_0x7f090197)).inflate();
        this.followLayout = this.mRootView.findViewById(R.id.pdd_res_0x7f090192);
    }

    private void start() {
        c cVar = new c(this, getProps());
        this.mPresenter = cVar;
        cVar.a();
    }

    public void hideFollowView() {
        if (this.isFollowInflated) {
            l.T(this.followLayout, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showFollowView$0$HeaderBannerComponent(View view) {
        this.mPresenter.c();
        clickLog(this.mRootView.getContext(), 2011931);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showFollowView$1$HeaderBannerComponent(View view) {
        l.T(this.followLayout, 8);
    }

    public void refreshFollowLayout(boolean z) {
        if (z) {
            hideFollowView();
            return;
        }
        showFollowView();
        dispatchSingleEvent(Event.obtain("msg_flow_sroll_to_bottom_if_lastitemvisible", null));
    }

    private void clickLog(Context context, int i) {
        NewEventTrackerUtils.with(context).pageElSn(i).click().track();
    }

    private void showFollowView() {
        inflate();
        l.T(this.followLayout, 0);
        l.O((TextView) this.followLayout.findViewById(R.id.pdd_res_0x7f090194), "关注对方，及时掌握对方动态");
        TextView textView = (TextView) this.followLayout.findViewById(R.id.pdd_res_0x7f090195);
        l.O(textView, "立即关注");
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.daren.plugin.headBanner.a

            /* renamed from: a  reason: collision with root package name */
            private final HeaderBannerComponent f10726a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f10726a.lambda$showFollowView$0$HeaderBannerComponent(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10726a = this;
            }
        });
        this.followLayout.findViewById(R.id.pdd_res_0x7f090193).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.daren.plugin.headBanner.b

            /* renamed from: a  reason: collision with root package name */
            private final HeaderBannerComponent f10727a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f10727a.lambda$showFollowView$1$HeaderBannerComponent(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10727a = this;
            }
        });
        exposeLog();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.mRootView = l.N(context, R.layout.pdd_res_0x7f0c00e9, (ViewGroup) view);
        start();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentResume() {
        super.onComponentResume();
        this.mPresenter.b();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "HeaderBannerComponent";
    }
}
