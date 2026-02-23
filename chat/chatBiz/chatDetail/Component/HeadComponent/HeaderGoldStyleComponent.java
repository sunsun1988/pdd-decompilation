package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent;

import android.os.Build;
import android.support.v4.app.Fragment;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.utils.z;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HeaderGoldStyleComponent extends HeaderComponent {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent.HeaderComponent
    public void initHeader(Fragment fragment, View view) {
        boolean z;
        this.mRootView = view;
        ((ViewStub) view.findViewById(R.id.pdd_res_0x7f091e95)).inflate();
        this.mTitleTag = view.findViewById(R.id.pdd_res_0x7f090b2a);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090953);
        if (Build.VERSION.SDK_INT >= 21) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.height = ScreenUtil.dip2px(40.0f) + ScreenUtil.getStatusBarHeight(view.getContext());
            imageView.setLayoutParams(layoutParams);
        }
        GlideUtils.with(view.getContext()).cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.d.f()).load("https://commimg.pddpic.com/upload/pinxiaoquan/all/gold_back_image.png.slim.png").into(imageView);
        int i = 0;
        if (z.h()) {
            z = true;
            IconView iconView = (IconView) view.findViewById(R.id.pdd_res_0x7f090bfe);
            iconView.setVisibility(0);
            iconView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent.m

                /* renamed from: a  reason: collision with root package name */
                private final HeaderGoldStyleComponent f9794a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f9794a.lambda$initHeader$0$HeaderGoldStyleComponent(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9794a = this;
                }
            });
        } else {
            z = false;
        }
        this.tvTitle = (TextView) view.findViewById(R.id.tv_title);
        this.syncStatusView = (TextView) view.findViewById(R.id.pdd_res_0x7f091bd1);
        this.mBottomDivider = view.findViewById(R.id.pdd_res_0x7f091cae);
        this.flBack = view.findViewById(R.id.pdd_res_0x7f090728);
        this.flBack.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent.n

            /* renamed from: a  reason: collision with root package name */
            private final HeaderGoldStyleComponent f9795a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f9795a.lambda$initHeader$1$HeaderGoldStyleComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9795a = this;
            }
        });
        this.mTvUnreadCount = (TextView) view.findViewById(R.id.pdd_res_0x7f091c2e);
        this.mBtnRight = view.findViewById(R.id.pdd_res_0x7f09140e);
        this.mBtnRight.setContentDescription("进入店铺");
        this.mBtnRight.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent.o

            /* renamed from: a  reason: collision with root package name */
            private final HeaderGoldStyleComponent f9796a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f9796a.lambda$initHeader$2$HeaderGoldStyleComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9796a = this;
            }
        });
        if (z) {
            this.mBtnRight.setPadding(0, 0, 0, 0);
            view.findViewById(R.id.pdd_res_0x7f091af1).setPadding(0, 0, ScreenUtil.dip2px(12.0f), 0);
        }
        if (this.mPageProps.mallExtInfo.chatEntity != null) {
            Integer value = com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().f12869a.a().getValue();
            if (value != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.p.b(value);
            }
            updateTitle(i, this.mPageProps.mallExtInfo.chatEntity);
        }
        this.tvTitle.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent.p

            /* renamed from: a  reason: collision with root package name */
            private final HeaderGoldStyleComponent f9797a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f9797a.lambda$initHeader$3$HeaderGoldStyleComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9797a = this;
            }
        });
        setUnreadCountView();
        observeSyncState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initHeader$1$HeaderGoldStyleComponent(View view) {
        broadcastEvent(Event.obtain("fragment_back_pressed", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initHeader$0$HeaderGoldStyleComponent(View view) {
        if (aa.a()) {
            return;
        }
        goMallChatSettingPage();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initHeader$2$HeaderGoldStyleComponent(View view) {
        if (aa.a()) {
            return;
        }
        dispatchSingleEvent(Event.obtain("msg_head_right_click", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initHeader$3$HeaderGoldStyleComponent(View view) {
        com.xunmeng.pinduoduo.chat.foundation.utils.d.t(getContext(), this.mPageProps.mallExtInfo.mallId);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent.HeaderComponent
    public void setUnreadCountView() {
    }
}
