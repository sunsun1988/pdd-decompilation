package com.xunmeng.pinduoduo.chat.timeline.refactor.headerBelow;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.foundation.utils.j;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao.MomentsChatUserInfo;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.diskcache.d;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsHeaderBelowComponent extends AbsUIComponent<MsgPageProps> {
    private View container;
    private ImageView imageView;
    private IconSVGView isvIcon;
    private View llPxqEntrance;
    private MomentsHeaderBelowPresenter presenter;
    private View rootView;
    private TextView tvForward;
    private TextView tvText;
    private boolean isInflated = false;
    private boolean isClose = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showPxqEntrance$0$MomentsHeaderBelowComponent(View view) {
        this.isClose = true;
        exposeClick(true);
        this.presenter.a(view.getContext());
        l.T(this.container, 8);
    }

    private void inflate() {
        if (this.isInflated) {
            return;
        }
        this.isInflated = true;
        ((ViewStub) this.rootView.findViewById(R.id.pdd_res_0x7f091eac)).inflate();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        return this.presenter.b(event);
    }

    private void exposeClick(boolean z) {
        if (getProps() == null) {
            return;
        }
        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(getContext()).pageElSn(4979809).append("peer_scid", getProps().uid);
        if (z) {
            append.click().track();
        } else {
            append.impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.rootView = l.N(context, R.layout.pdd_res_0x7f0c0626, (ViewGroup) view);
        this.presenter = new MomentsHeaderBelowPresenter(msgPageProps, this);
    }

    public void showPxqEntrance(MomentsChatUserInfo momentsChatUserInfo) {
        inflate();
        PLog.logI("MomentsHeaderBelowComponent", "show pxq entrance, userInfo: " + momentsChatUserInfo, "0");
        this.container = this.rootView.findViewById(R.id.pdd_res_0x7f090e27);
        this.llPxqEntrance = this.rootView.findViewById(R.id.pdd_res_0x7f090f26);
        this.imageView = (ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f091396);
        this.tvText = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091bdc);
        this.tvForward = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f09189d);
        this.isvIcon = (IconSVGView) this.rootView.findViewById(R.id.pdd_res_0x7f09096c);
        l.T(this.container, 0);
        v.c(this.llPxqEntrance, -1, j.a("#F4F4F4"), ScreenUtil.dip2px(8.0f));
        if (!TextUtils.isEmpty(momentsChatUserInfo.getNewBroadcastText())) {
            l.O(this.tvText, momentsChatUserInfo.getNewBroadcastText());
        }
        if (!TextUtils.isEmpty(momentsChatUserInfo.getNewBroadcastJumpText())) {
            l.O(this.tvForward, momentsChatUserInfo.getNewBroadcastJumpText());
        }
        if (!TextUtils.isEmpty(momentsChatUserInfo.getAvatar())) {
            GlideUtils.with(getContext()).load(momentsChatUserInfo.getAvatar()).diskCache(DiskCacheStrategy.RESULT).cacheConfig(d.f()).into(this.imageView);
        }
        exposeClick(false);
        this.llPxqEntrance.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.refactor.headerBelow.a

            /* renamed from: a  reason: collision with root package name */
            private final MomentsHeaderBelowComponent f12995a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f12995a.lambda$showPxqEntrance$0$MomentsHeaderBelowComponent(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12995a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "MomentsHeaderBelowComponent";
    }
}
