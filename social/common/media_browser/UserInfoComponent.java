package com.xunmeng.pinduoduo.social.common.media_browser;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.User;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UserInfoComponent extends AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> {
    protected ConstraintLayout clUserInfoContainer;
    protected FlexibleConstraintLayout fclAvatarArea;
    protected ImageView ivAvatar;
    protected ImageView ivMallTag;
    private View rootView;
    private TextView tvFriendLabel;
    private TextView tvMediaHint;
    private TextView tvUserName;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$1$UserInfoComponent(com.xunmeng.pinduoduo.social.common.media_browser.b.b bVar) {
        int i;
        int i2;
        int i3;
        int i4 = 8;
        if (!TextUtils.isEmpty(bVar.b)) {
            if (isMall()) {
                this.tvMediaHint.setPadding(ScreenUtil.dip2px(3.0f), 0, ScreenUtil.dip2px(3.0f), 0);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvMediaHint, bVar.b);
        } else {
            this.tvMediaHint.setVisibility(8);
        }
        final User user = bVar.f21889a;
        if (user != null) {
            if (!TextUtils.isEmpty(user.getAvatar())) {
                if (isMall()) {
                    this.fclAvatarArea.setPadding(0, ScreenUtil.dip2px(2.0f), 0, 0);
                    i3 = -1;
                } else {
                    i3 = 167772160;
                }
                GlideUtils.with(this.mContext).load(user.getAvatar()).transform(new CircleAvatarTransform(this.mContext, ScreenUtil.dip2px(0.5f), i3, ScreenUtil.dip2px(0.5f), -1)).into(this.ivAvatar);
            }
            if (!TextUtils.isEmpty(user.getTag())) {
                GlideUtils.with(this.mContext).load(user.getTag()).transform(new CircleAvatarTransform(this.mContext, ScreenUtil.dip2px(0.0f), 0, ScreenUtil.dip2px(1.0f), -1)).into(this.ivMallTag);
            }
            if (!TextUtils.isEmpty(user.getDisplayName())) {
                TextView textView = this.tvUserName;
                int displayWidth = ScreenUtil.getDisplayWidth(this.mContext);
                if (user.isFriend) {
                    i = 31;
                } else {
                    i = 0;
                }
                int i5 = i + 205;
                if (isMall()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                textView.setMaxWidth(displayWidth - ScreenUtil.dip2px(i5 - i2));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvUserName, user.getDisplayName());
            }
            if (TextUtils.equals(getProps().f21888a, "xqq_media_browser")) {
                TextView textView2 = this.tvFriendLabel;
                if (user.isFriend) {
                    i4 = 0;
                }
                textView2.setVisibility(i4);
            } else {
                this.tvFriendLabel.setVisibility(8);
            }
            com.xunmeng.pinduoduo.social.common.view.q qVar = new com.xunmeng.pinduoduo.social.common.view.q(this, user) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fp
                private final UserInfoComponent b;
                private final User c;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.lambda$initView$0$UserInfoComponent(this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = user;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                }
            };
            this.ivAvatar.setOnClickListener(qVar);
            this.tvUserName.setOnClickListener(qVar);
        }
    }

    private void initView(View view) {
        this.clUserInfoContainer = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904d6);
        this.fclAvatarArea = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090656);
        this.ivAvatar = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.ivMallTag = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b26);
        this.tvUserName = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.tvMediaHint = (TextView) view.findViewById(R.id.pdd_res_0x7f091992);
        this.tvFriendLabel = (TextView) view.findViewById(R.id.pdd_res_0x7f09189f);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().f).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fo
            private final UserInfoComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$initView$1$UserInfoComponent((com.xunmeng.pinduoduo.social.common.media_browser.b.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private boolean isMall() {
        return TextUtils.equals(getProps().b, "pxq_mall_update");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$0$UserInfoComponent(User user, View view) {
        if (TextUtils.isEmpty(user.getLinkUrl())) {
            com.xunmeng.pinduoduo.social.common.b.e(this.mContext, user.getScid(), user.getDisplayName(), user.getAvatar());
        } else {
            RouterService.getInstance().builder(this.mContext, user.getLinkUrl()).r();
        }
        dispatchSingleEvent(Event.obtain("event_to_hide_input", null));
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        super.onComponentCreate(context, view, (View) aVar);
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0567, (ViewGroup) view);
        this.rootView = N;
        initView(N);
        this.mUiView = this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "UserInfoComponent";
    }
}
