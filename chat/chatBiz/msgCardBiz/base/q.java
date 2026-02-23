package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import android.arch.lifecycle.ViewModelProviders;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallUserInfoViewModel;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ClickControlLinearLayout;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.NewBubbleConstraintLayout;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.widget.StatusTextView;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MallUserInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.LogisticsMessage;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class q extends k {
    public static com.android.efix.a efixTag;
    protected View alertButton;
    public NewBubbleConstraintLayout bubbleConstraintLayout;
    protected ImageView headImg;
    protected ViewGroup mAttachView;
    private int mCardContentWidth;
    protected FrameLayout mFlTail;
    protected StatusTextView mReadStatus;
    protected ImageView mallImg;
    protected ImageView multiSelector;
    protected View progressBar;
    private final com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar msgBubbleConfig = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar();
    private int mallImgType = 0;
    private boolean mShowReadState = true;
    private Runnable showProgressDelayRunnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.r

        /* renamed from: a  reason: collision with root package name */
        private final q f10406a;

        @Override // java.lang.Runnable
        public void run() {
            this.f10406a.lambda$new$10$MessageViewHolderContainer();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f10406a = this;
        }
    };
    protected View.OnClickListener resendButtonClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.s

        /* renamed from: a  reason: collision with root package name */
        private final q f10407a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10407a.lambda$new$11$MessageViewHolderContainer(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f10407a = this;
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements BaseShareViewHolder.a {
        AnonymousClass2() {
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder.a
        public boolean c() {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(q.this.chat).g(ar.f10382a).g(as.f10383a).c(true)) && q.this.doShow(false)) {
                return true;
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder.a
        public boolean d() {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(q.this.chat).g(at.f10384a).c(true)) && q.this.doShow(false)) {
                return true;
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder.a
        public boolean e() {
            return q.this.doShow(false);
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder.a
        public boolean b() {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_platform_reply_switch_5560", true)) {
                return q.this.doShow(true);
            }
            return q.this.doShow(false);
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder.a
        public boolean g() {
            return com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.s.e(this);
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder.a
        public boolean h() {
            return com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.s.f(this);
        }
    }

    private void click(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 5124).f1422a && this.context != null) {
            NewEventTrackerUtils.with(this.context).pageElSn(i).append("messege_id", this.messageListItem.getMsgId()).append("msg_type", this.messageListItem.getType()).click().track();
        }
    }

    private String getMallAvatarImage(LstMessage lstMessage) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{lstMessage}, this, efixTag, false, 5112);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(lstMessage.getAvatar())) {
            return lstMessage.getAvatar();
        }
        if (!TextUtils.isEmpty(this.chat.getMall_avatar())) {
            return this.chat.getMall_avatar();
        }
        return null;
    }

    private void headImageTrackImpr() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5111).f1422a && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_head_image_track_6020", true) && this.messageListItem != null && com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.f(this.messageListItem.getLstMessage())) {
            EventTrackSafetyUtils.with(this.context).pageElSn(911702).appendSafely("mall_id", this.mProps.mallExtInfo.mallId).appendSafely("type", (Object) Integer.valueOf(this.mallImgType)).impr().track();
        }
    }

    private void inflateLeft() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5103).f1422a) {
            return;
        }
        this.mallImg = (ImageView) this.view.findViewById(R.id.pdd_res_0x7f0909c6);
        LinearLayout linearLayout = (LinearLayout) this.view.findViewById(R.id.pdd_res_0x7f090e2a);
        this.mMsgContentContainer = this.view.findViewById(R.id.pdd_res_0x7f090e2b);
        this.mFlTail = (FrameLayout) this.view.findViewById(R.id.pdd_res_0x7f09073d);
        NewBubbleConstraintLayout newBubbleConstraintLayout = (NewBubbleConstraintLayout) this.view.findViewById(R.id.pdd_res_0x7f0904a6);
        this.bubbleConstraintLayout = newBubbleConstraintLayout;
        newBubbleConstraintLayout.setArrowLocation(NewBubbleConstraintLayout.ArrowLocation.LEFT);
        if (getMsgBubbleConfig().f12423a) {
            this.bubbleConstraintLayout.w(true);
            if (au.b(this.mProps)) {
                this.bubbleConstraintLayout.u(ScreenUtil.dip2px(5.0f), 0, 0, 0);
                this.bubbleConstraintLayout.setBubbleNewStyle(true);
            } else if (getMsgBubbleConfig().c) {
                this.bubbleConstraintLayout.u(ScreenUtil.dip2px(5.0f), 0, 0, 0);
            }
            if (Build.VERSION.SDK_INT >= 23 && getMsgBubbleConfig().b) {
                this.bubbleConstraintLayout.setClickable(true);
                this.bubbleConstraintLayout.setForeground(this.context.getDrawable(R.drawable.pdd_res_0x7f070162));
            }
            if (getMsgBubbleConfig().d != 0) {
                this.bubbleConstraintLayout.setBubbleColor(getMsgBubbleConfig().d);
            }
        } else {
            this.bubbleConstraintLayout.w(false);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.N(this.view.getContext(), getContentResId(), linearLayout);
        setPressedForeground(this.mallImg);
    }

    private void inflateMiddle() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5105).f1422a) {
            return;
        }
        this.mMsgContentContainer = this.view.findViewById(R.id.pdd_res_0x7f090e2b);
        LinearLayout linearLayout = (LinearLayout) this.view.findViewById(R.id.pdd_res_0x7f090e2a);
        if (getMsgBubbleConfig().f12423a) {
            this.mMsgContentContainer.setBackgroundResource(R.drawable.pdd_res_0x7f0704bc);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.N(this.view.getContext(), getContentResId(), linearLayout);
    }

    private void inflateRight() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5104).f1422a) {
            return;
        }
        this.headImg = (ImageView) this.view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.progressBar = this.view.findViewById(R.id.pdd_res_0x7f09113d);
        this.alertButton = this.view.findViewById(R.id.pdd_res_0x7f090b3c);
        this.mReadStatus = (StatusTextView) this.view.findViewById(R.id.pdd_res_0x7f091995);
        this.mMsgContentContainer = this.view.findViewById(R.id.pdd_res_0x7f090e2b);
        LinearLayout linearLayout = (LinearLayout) this.view.findViewById(R.id.pdd_res_0x7f090e2a);
        NewBubbleConstraintLayout newBubbleConstraintLayout = (NewBubbleConstraintLayout) this.view.findViewById(R.id.pdd_res_0x7f0904a6);
        this.bubbleConstraintLayout = newBubbleConstraintLayout;
        newBubbleConstraintLayout.setArrowLocation(NewBubbleConstraintLayout.ArrowLocation.RIGHT);
        if (getMsgBubbleConfig().f12423a) {
            this.bubbleConstraintLayout.w(true);
            if (au.b(this.mProps)) {
                this.bubbleConstraintLayout.u(0, 0, ScreenUtil.dip2px(5.0f), 0);
                this.bubbleConstraintLayout.setBubbleNewStyle(true);
            } else if (getMsgBubbleConfig().c) {
                this.bubbleConstraintLayout.u(0, 0, ScreenUtil.dip2px(5.0f), 0);
            }
            if (Build.VERSION.SDK_INT >= 23 && getMsgBubbleConfig().b) {
                this.bubbleConstraintLayout.setClickable(true);
                this.bubbleConstraintLayout.setForeground(this.context.getDrawable(R.drawable.pdd_res_0x7f070162));
            }
            if (getMsgBubbleConfig().e != 0) {
                this.bubbleConstraintLayout.setBubbleColor(getMsgBubbleConfig().e);
            }
        } else {
            this.bubbleConstraintLayout.w(false);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.N(this.view.getContext(), getContentResId(), linearLayout);
    }

    private void multiSelect(final Message message) {
        if (com.android.efix.d.c(new Object[]{message}, this, efixTag, false, 5109).f1422a) {
            return;
        }
        if (getDirection() == TViewHolder.Direction.MIDDLE) {
            if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().c(this.mProps.fragment)) {
                ((ClickControlLinearLayout) this.mMsgContentContainer).setInterceptClick(true);
            } else {
                ((ClickControlLinearLayout) this.mMsgContentContainer).setInterceptClick(false);
            }
            if (middleMessageShowSelect()) {
                ViewGroup.LayoutParams layoutParams = this.mMsgContentContainer.getLayoutParams();
                layoutParams.width = ScreenUtil.getDisplayWidth(this.mMsgContentContainer.getContext());
                this.mMsgContentContainer.setLayoutParams(layoutParams);
            } else {
                return;
            }
        } else if (getDirection() == TViewHolder.Direction.LEFT) {
            com.xunmeng.pinduoduo.chat.biz.cardAttach.a.a.a(this.mFlTail, this.messageListItem, new com.xunmeng.pinduoduo.chat.api.foundation.c<ClickAction>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q.1
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                /* renamed from: b */
                public void accept(ClickAction clickAction) {
                    if (q.this.eventListener != null) {
                        q.this.eventListener.b(q.this.messageListItem, clickAction);
                    }
                }
            });
        }
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().c(this.mProps.fragment)) {
            ((ClickControlLinearLayout) this.mMsgContentContainer).setInterceptClick(true);
            if (!messageShowSelect()) {
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.multiSelector, 0);
            this.view.setOnClickListener(new View.OnClickListener(this, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.an

                /* renamed from: a  reason: collision with root package name */
                private final q f10378a;
                private final Message b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f10378a.lambda$multiSelect$1$MessageViewHolderContainer(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10378a = this;
                    this.b = message;
                }
            });
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.multiSelector, 8);
            ((ClickControlLinearLayout) this.mMsgContentContainer).setInterceptClick(false);
            this.view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.ao

                /* renamed from: a  reason: collision with root package name */
                private final q f10379a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f10379a.lambda$multiSelect$2$MessageViewHolderContainer(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10379a = this;
                }
            });
        }
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().b(this.mProps.fragment).contains(message.getId())) {
            if (au.b(this.mProps)) {
                this.multiSelector.setImageResource(R.drawable.pdd_res_0x7f07016b);
                return;
            } else {
                this.multiSelector.setImageResource(R.drawable.pdd_res_0x7f07016a);
                return;
            }
        }
        this.multiSelector.setImageResource(R.drawable.pdd_res_0x7f07016c);
    }

    private void refreshLeft(final Message message) {
        if (!com.android.efix.d.c(new Object[]{message}, this, efixTag, false, 5110).f1422a && this.chat != null) {
            this.messageListItem = message;
            final LstMessage lstMessage = this.messageListItem.getLstMessage();
            final boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(lstMessage).g(ap.f10380a).c(false));
            String str = null;
            if (g) {
                if (Build.VERSION.SDK_INT >= 23) {
                    this.mallImg.setForeground(null);
                }
            } else {
                setPressedForeground(this.mallImg);
            }
            this.mallImg.setOnClickListener(new View.OnClickListener(this, g, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.aq

                /* renamed from: a  reason: collision with root package name */
                private final q f10381a;
                private final boolean b;
                private final Message c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f10381a.lambda$refreshLeft$3$MessageViewHolderContainer(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10381a = this;
                    this.b = g;
                    this.c = message;
                }
            });
            this.mallImg.setContentDescription("商家头像");
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(MConversation.getOfficialMallId(), lstMessage.getFrom().getUid()) && !(lstMessage instanceof LogisticsMessage)) {
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_use_new_avatar_5920", true) && lstMessage.getCs_type() > 0 && !com.xunmeng.pinduoduo.chat.foundation.utils.z.d()) {
                    if (lstMessage.getCs_type() == LstMessage.Constant.CS_TYPE_ROBOT) {
                        this.mallImgType = 3;
                        str = "https://img.pddpic.com/a/i/8f85c383-9578-4a61-9791-7ff36b460aaa.png.slim.png";
                    } else {
                        MallUserInfo mallUserInfo = (MallUserInfo) m.b.a(this.mProps).g(t.f10408a).g(u.f10409a).g(v.f10410a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this, lstMessage) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.w

                            /* renamed from: a  reason: collision with root package name */
                            private final q f10414a;
                            private final LstMessage b;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                            public Object apply(Object obj) {
                                return this.f10414a.lambda$refreshLeft$6$MessageViewHolderContainer(this.b, (MallUserInfoViewModel) obj);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f10414a = this;
                                this.b = lstMessage;
                            }
                        }).b();
                        if (mallUserInfo != null) {
                            str = mallUserInfo.getAvatar();
                            if (!TextUtils.isEmpty(str)) {
                                this.mallImgType = 2;
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    str = getMallAvatarImage(lstMessage);
                    this.mallImgType = 1;
                }
                GlideUtils.Builder load = GlideUtils.with(this.mallImg.getContext()).load(str);
                load.cacheConfig(new com.xunmeng.pinduoduo.glide.diskcache.d("mall_" + this.chat.getMall_id())).placeHolder(R.drawable.pdd_res_0x7f0704a5).build().into(this.mallImg);
            } else {
                if (lstMessage.getIdentity() == 2) {
                    if (!TextUtils.isEmpty(lstMessage.getAvatar()) && isEnableOnlineAvatar()) {
                        GlideUtils.Builder load2 = GlideUtils.with(this.mallImg.getContext()).load(lstMessage.getAvatar());
                        load2.cacheConfig(new com.xunmeng.pinduoduo.glide.diskcache.d("mall_" + this.chat.getMall_id())).placeHolder(R.drawable.pdd_res_0x7f0704a5).error(R.drawable.pdd_res_0x7f07056b).build().into(this.mallImg);
                    } else {
                        this.mallImg.setImageResource(R.drawable.pdd_res_0x7f07056b);
                    }
                } else if (!TextUtils.isEmpty(lstMessage.getAvatar()) && AbTest.isTrue("app_chat_official_add_avatar_6790", true)) {
                    GlideUtils.with(this.mallImg.getContext()).load(lstMessage.getAvatar()).placeHolder(R.drawable.pdd_res_0x7f0704a5).error(R.drawable.pdd_res_0x7f07057c).into(this.mallImg);
                } else {
                    this.mallImg.setImageResource(R.drawable.pdd_res_0x7f07057c);
                }
                this.mallImgType = 0;
            }
            refreshMsgBubbleBelow(message);
        }
    }

    private void refreshMiddle(Message message) {
        if (com.android.efix.d.c(new Object[]{message}, this, efixTag, false, 5118).f1422a) {
            return;
        }
        refreshMsgBubbleBelow(message);
    }

    private void refreshMsgBubbleBelow(Message message) {
        int i;
        int dip2px;
        int dip2px2;
        int i2;
        boolean z = true;
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{message}, this, efixTag, false, 5115).f1422a) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "msg_add_bubble_content");
        if ((!com.xunmeng.pinduoduo.chat.foundation.utils.au.a(com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message)) || com.xunmeng.pinduoduo.chat.foundation.utils.au.b(com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message))) && TextUtils.isEmpty(str)) {
            LinearLayout linearLayout = (LinearLayout) this.view.findViewById(R.id.pdd_res_0x7f090f67);
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        LstMessage lstMessage = message.getLstMessage();
        ViewStub viewStub = (ViewStub) this.view.findViewById(R.id.pdd_res_0x7f091e99);
        if (!lstMessage.isShowAuto() && TextUtils.isEmpty(str)) {
            z = false;
        }
        View findViewById = this.view.findViewById(R.id.pdd_res_0x7f0910e6);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, i);
        if (viewStub != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewStub.setVisibility(i2);
        }
        LinearLayout linearLayout2 = (LinearLayout) this.view.findViewById(R.id.pdd_res_0x7f090f67);
        TextView textView = (TextView) this.view.findViewById(R.id.pdd_res_0x7f091b60);
        if (linearLayout2 != null) {
            if (!z) {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
        }
        if (z && textView != null) {
            if (lstMessage.isShowAuto()) {
                str = lstMessage.getShowAutoHint();
                if (TextUtils.isEmpty(str)) {
                    str = ImString.getString((int) R.string.app_chat_robot_reply);
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
            if (getDirection() == TViewHolder.Direction.LEFT && !getMsgBubbleConfig().c) {
                dip2px = ScreenUtil.dip2px(17.0f);
            } else {
                dip2px = ScreenUtil.dip2px(12.0f);
            }
            layoutParams.leftMargin = dip2px;
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
            if (getDirection() == TViewHolder.Direction.RIGHT && !getMsgBubbleConfig().c) {
                dip2px2 = ScreenUtil.dip2px(17.0f);
            } else {
                dip2px2 = ScreenUtil.dip2px(12.0f);
            }
            layoutParams2.rightMargin = dip2px2;
        }
    }

    private void setLLContentWidth() {
        LinearLayout linearLayout;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5107).f1422a || (linearLayout = (LinearLayout) this.view.findViewById(R.id.pdd_res_0x7f090e2a)) == null) {
            return;
        }
        if (getDirection() != TViewHolder.Direction.LEFT && getDirection() != TViewHolder.Direction.RIGHT) {
            if (this.mCardContentWidth != com.xunmeng.pinduoduo.chat.foundation.utils.c.e(this.context)) {
                this.mCardContentWidth = com.xunmeng.pinduoduo.chat.foundation.utils.c.e(this.context);
                com.xunmeng.pinduoduo.chat.foundation.utils.c.c(linearLayout);
            }
        } else if (useDefaultFixWidth() && this.mCardContentWidth != com.xunmeng.pinduoduo.chat.foundation.utils.c.b(this.context)) {
            this.mCardContentWidth = com.xunmeng.pinduoduo.chat.foundation.utils.c.b(this.context);
            com.xunmeng.pinduoduo.chat.foundation.utils.c.a(linearLayout);
        }
    }

    private void setPressedForeground(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (!com.android.efix.d.c(new Object[]{view}, this, efixTag, false, 5116).f1422a && Build.VERSION.SDK_INT >= 23 && (layoutParams = view.getLayoutParams()) != null && layoutParams.width > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(layoutParams.width / 2.0f);
            gradientDrawable.setColor(new ColorStateList(new int[][]{new int[]{16842919}}, new int[]{com.xunmeng.pinduoduo.aop_defensor.h.a("#4c000000")}));
            view.setForeground(gradientDrawable);
        }
    }

    public boolean doShow(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 5120);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.chat != null && (!com.xunmeng.pinduoduo.aop_defensor.l.R(MConversation.getOfficialMallId(), this.mProps.mallExtInfo.mallId) || (z && com.xunmeng.pinduoduo.aop_defensor.l.R(MConversation.getOfficialMallId(), this.mProps.mallExtInfo.mallId))) && 0 == ((MMessage) this.messageListItem).getAnomalousStatus() && !this.messageListItem.getLstMessage().isShowAuto();
    }

    public ViewGroup getAttachView() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5126);
        if (c.f1422a) {
            return (ViewGroup) c.b;
        }
        if (this.mAttachView == null) {
            ViewStub viewStub = (ViewStub) this.view.findViewById(R.id.pdd_res_0x7f091e98);
            if (viewStub != null) {
                viewStub.setVisibility(0);
            }
            this.mAttachView = (ViewGroup) this.view.findViewById(R.id.pdd_res_0x7f090ee5);
        }
        return this.mAttachView;
    }

    public abstract int getContentResId();

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public int getResId() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5106);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass4.f10405a, getDirection().ordinal());
        if (b != 2) {
            if (b != 3) {
                return R.layout.pdd_res_0x7f0c0718;
            }
            return R.layout.pdd_res_0x7f0c071e;
        }
        return R.layout.pdd_res_0x7f0c0722;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public void inflate() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5102).f1422a) {
            return;
        }
        super.inflate();
        setLLContentWidth();
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass4.f10405a, getDirection().ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    inflateMiddle();
                }
            } else {
                inflateRight();
            }
        } else {
            inflateLeft();
        }
        this.multiSelector = (ImageView) this.view.findViewById(R.id.pdd_res_0x7f090b56);
        this.mShowReadState = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(this.mProps).g(ad.f10369a).g(ak.f10375a).g(al.f10376a).c(true));
        onCreate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$longClickItemListInit$12$MessageViewHolderContainer(int i) {
        longClickItemListEventHandler(i, null);
    }

    public void longClickItemListEventHandler(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, efixTag, false, 5123).f1422a) {
            return;
        }
        if (1 == i) {
            this.eventListener.handleEvent(Event.obtain("msg_flow_card_reply_long_click", this.messageListItem));
            click(2183544);
        } else if (i == 0) {
            onMessageCopy(str, this.messageListItem);
            click(5823725);
        } else if (5 == i) {
            this.eventListener.handleEvent(Event.obtain("msg_flow_card_revoke_long_click", this.messageListItem));
            click(5823746);
        } else if (3 == i) {
            this.eventListener.handleEvent(Event.obtain("msg_flow_card_forward_long_click", this.messageListItem));
            click(4584853);
        } else if (4 == i) {
            this.eventListener.handleEvent(Event.obtain("msg_flow_card_multi_select_long_click", this.messageListItem));
            click(5030171);
        }
    }

    public void longClickItemListGenerate(BaseShareViewHolder baseShareViewHolder) {
        if (com.android.efix.d.c(new Object[]{baseShareViewHolder}, this, efixTag, false, 5122).f1422a) {
            return;
        }
        baseShareViewHolder.m.setShowCopy(true).setShowReply(true).setShowRevoke(true).setShowMultiSelect(true).setShowForward(com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_forward_5460", true));
        baseShareViewHolder.l.setShowCopy(shouldShowCopy()).setShowReply(shouldShowReply()).setShowRevoke(shouldShowRevoke()).setShowForward(shouldShowForward()).setShowMultiSelect(shouldShowMultiSelect());
        baseShareViewHolder.n = new AnonymousClass2();
        baseShareViewHolder.o = new BaseShareViewHolder.b() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q.3
            @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder.b
            public void b(int i) {
                NewEventTrackerUtils.with(q.this.context).pageElSn(4584853).append("msg_type", i).impr().track();
            }

            @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder.b
            public void c() {
                NewEventTrackerUtils.with(q.this.context).pageElSn(5030171).impr().track();
            }
        };
    }

    public void longClickItemListInit(BaseShareViewHolder baseShareViewHolder) {
        if (com.android.efix.d.c(new Object[]{baseShareViewHolder}, this, efixTag, false, 5121).f1422a) {
            return;
        }
        baseShareViewHolder.q = new c.a(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.ae
            private final q b;

            @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.a
            public void a(int i) {
                this.b.lambda$longClickItemListInit$12$MessageViewHolderContainer(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        longClickItemListGenerate(baseShareViewHolder);
    }

    public abstract void onBind(Message message);

    public abstract void onCreate();

    public void onMessageCopy(String str, Message message) {
        if (com.android.efix.d.c(new Object[]{str, message}, this, efixTag, false, 5127).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.clipboard.f.g(str, "com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.MessageViewHolderContainer");
        } else {
            com.xunmeng.pinduoduo.clipboard.f.g(message.getLstMessage().getContent(), "com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.MessageViewHolderContainer");
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public void refresh(Message message) {
        if (com.android.efix.d.c(new Object[]{message}, this, efixTag, false, 5108).f1422a) {
            return;
        }
        super.refresh(message);
        setLLContentWidth();
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass4.f10405a, getDirection().ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    refreshMiddle(message);
                }
            } else {
                refreshRight(message);
            }
        } else {
            refreshLeft(message);
        }
        onBind(this.messageListItem);
        setMargin();
        if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
            this.view.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.am

                /* renamed from: a  reason: collision with root package name */
                private final q f10377a;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    return this.f10377a.lambda$refresh$0$MessageViewHolderContainer(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10377a = this;
                }
            });
        }
        multiSelect(message);
    }

    public void refreshRight(Message message) {
        if (com.android.efix.d.c(new Object[]{message}, this, efixTag, false, 5114).f1422a) {
            return;
        }
        int status = this.messageListItem.getStatus();
        long anomalousStatus = ((MMessage) this.messageListItem).getAnomalousStatus();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_use_new_read_status_5960", false)) {
            setReadStatus(status, anomalousStatus);
        } else if (status == 1 && this.messageListItem.getLstMessage() != null && !TextUtils.isEmpty(this.chat.getLastOppositeReadMsgId()) && !TextUtils.isEmpty(this.chat.getMinSupportedMsgId())) {
            if (this.messageListItem.getLstMessage().getMsg_id().compareTo(this.chat.getMinSupportedMsgId()) < 0) {
                this.mReadStatus.setVisibility(8);
            } else {
                this.mReadStatus.setVisibility(0);
                if (this.messageListItem.getLstMessage().getMsg_id().compareTo(this.chat.getLastOppositeReadMsgId()) <= 0) {
                    if (0 == anomalousStatus) {
                        this.mReadStatus.setRead(true);
                    } else if (1 == anomalousStatus) {
                        this.mReadStatus.setRead(false);
                    }
                } else {
                    this.mReadStatus.setRead(false);
                }
            }
        } else {
            this.mReadStatus.setVisibility(8);
        }
        com.xunmeng.pinduoduo.deprecated.chat.b.b.b(this.messageListItem.getStatus(), this.progressBar, this.alertButton);
        if (!com.xunmeng.pinduoduo.deprecated.chat.b.b.c(this.messageListItem.getType()) && this.messageListItem.getStatus() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.progressBar, 4);
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "MessageViewHolderContainer#refreshRight", this.showProgressDelayRunnable, 200L);
        }
        this.alertButton.setOnClickListener(this.resendButtonClickListener);
        String p = com.aimi.android.common.auth.b.p();
        if (!TextUtils.isEmpty(p)) {
            GlideUtils.with(this.headImg.getContext()).load(p).placeHolder(R.drawable.pdd_res_0x7f0704a5).build().into(this.headImg);
        } else {
            this.headImg.setImageResource(R.drawable.pdd_res_0x7f0704a5);
        }
        refreshMsgBubbleBelow(message);
    }

    public void setCardClickListener(View.OnClickListener onClickListener) {
        View findViewById;
        if (!com.android.efix.d.c(new Object[]{onClickListener}, this, efixTag, false, 5117).f1422a && (findViewById = this.view.findViewById(R.id.pdd_res_0x7f090e2a)) != null && onClickListener != null) {
            findViewById.setOnClickListener(onClickListener);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k
    public void setMargin() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5119).f1422a) {
            return;
        }
        super.setMargin();
    }

    public void setReadStatus(int i, long j) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Long(j)}, this, efixTag, false, 5113).f1422a) {
            return;
        }
        String str = (String) m.b.a(this.mProps).g(x.f10415a).g(y.f10416a).g(z.f10417a).g(aa.f10366a).g(ab.f10367a).g(ac.f10368a).c(com.pushsdk.a.d);
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        if (i == 1 && this.mShowReadState) {
            this.mReadStatus.setVisibility(0);
            if (this.messageListItem.getLstMessage().getMsg_id().compareTo(str) <= 0) {
                if (0 == j) {
                    this.mReadStatus.setRead(true);
                    return;
                } else if (1 == j) {
                    this.mReadStatus.setRead(false);
                    return;
                } else {
                    return;
                }
            }
            this.mReadStatus.setRead(false);
            return;
        }
        this.mReadStatus.setVisibility(8);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k
    public void trackImpr() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5125).f1422a) {
            return;
        }
        headImageTrackImpr();
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(this.messageListItem).g(af.f10370a).g(ag.f10371a).g(ah.f10372a).c(0));
        if (b == 0) {
            return;
        }
        final EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(this.context).pageElSn(b).append("peer_id", this.messageListItem.getLstMessage().getPeerId()).append("msg_id", this.messageListItem.getMsgId()).append("template_name", this.messageListItem.getLstMessage().getTemplateName()).append("source_id", this.messageListItem.getLstMessage().getSourceId()).append("sub_state", this.messageListItem.getLstMessage().getSubState());
        m.b.a(this.messageListItem.getLstMessage().getTraceContext()).g(ai.f10373a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(append) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.aj

            /* renamed from: a  reason: collision with root package name */
            private final EventTrackSafetyUtils.Builder f10374a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10374a.append("context", (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10374a = append;
            }
        });
        append.impr().track();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10405a;

        static {
            int[] iArr = new int[TViewHolder.Direction.values().length];
            f10405a = iArr;
            try {
                iArr[TViewHolder.Direction.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10405a[TViewHolder.Direction.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10405a[TViewHolder.Direction.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$multiSelect$2$MessageViewHolderContainer(View view) {
        this.eventListener.handleEvent(Event.obtain("msg_flow_card_empty_area_click", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$10$MessageViewHolderContainer() {
        if (this.messageListItem != null && this.messageListItem.getStatus() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.progressBar, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean lambda$refresh$0$MessageViewHolderContainer(View view) {
        com.xunmeng.pinduoduo.chat.api.debug.a.b(this.context, (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(this.messageListItem.getLstMessage()), JsonObject.class));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$refreshLeft$3$MessageViewHolderContainer(boolean z, Message message, View view) {
        if (!z && this.eventListener != null && !com.xunmeng.pinduoduo.util.aa.a()) {
            this.eventListener.cG(view, message, this.mallImgType);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ MallUserInfo lambda$refreshLeft$6$MessageViewHolderContainer(LstMessage lstMessage, MallUserInfoViewModel mallUserInfoViewModel) {
        return mallUserInfoViewModel.c(this.mProps.mallExtInfo.mallId, lstMessage.getFrom().getCs_uid());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallUserInfoViewModel lambda$refreshLeft$5$MessageViewHolderContainer(FragmentActivity fragmentActivity) {
        return (MallUserInfoViewModel) ViewModelProviders.of(fragmentActivity).get(MallUserInfoViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel lambda$setReadStatus$8$MessageViewHolderContainer(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String lambda$setReadStatus$9$MessageViewHolderContainer(Conversation conversation) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "last_Opposite_Read_MsgId");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$multiSelect$1$MessageViewHolderContainer(Message message, View view) {
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().b(this.mProps.fragment).contains(message.getId())) {
            this.multiSelector.setImageResource(R.drawable.pdd_res_0x7f07016c);
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().b(this.mProps.fragment).remove(message.getId());
        } else if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().b(this.mProps.fragment).size() >= 100) {
            if (this.context instanceof FragmentActivity) {
                DialogHelper.showContentWithBottomBtn((FragmentActivity) this.context, ImString.get(R.string.app_chat_multi_select_max), ImString.get(R.string.app_chat_i_see), null, null, null);
            }
        } else {
            if (au.b(this.mProps)) {
                this.multiSelector.setImageResource(R.drawable.pdd_res_0x7f07016b);
            } else {
                this.multiSelector.setImageResource(R.drawable.pdd_res_0x7f07016a);
            }
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().b(this.mProps.fragment).add(message.getId());
        }
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().b(this.mProps.fragment).size() == 0) {
            this.eventListener.handleEvent(Event.obtain("multi_select_bottom_selected_list_null", true));
        } else {
            this.eventListener.handleEvent(Event.obtain("multi_select_bottom_selected_list_null", false));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$11$MessageViewHolderContainer(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.eventListener != null) {
            this.eventListener.aI(this.messageListItem);
        }
    }

    private boolean isEnableOnlineAvatar() {
        return true;
    }

    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar getMsgBubbleConfig() {
        return this.msgBubbleConfig;
    }

    public boolean messageShowSelect() {
        return true;
    }

    public boolean middleMessageShowSelect() {
        return true;
    }

    public void onRecycled() {
    }

    public boolean shouldShowCopy() {
        return false;
    }

    public boolean shouldShowForward() {
        return false;
    }

    public boolean shouldShowMultiSelect() {
        return true;
    }

    public boolean shouldShowReply() {
        return true;
    }

    public boolean shouldShowRevoke() {
        return true;
    }

    public boolean useDefaultFixWidth() {
        return true;
    }
}
