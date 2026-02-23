package com.xunmeng.pinduoduo.chat.newChat.base.msglist.header;

import android.app.Activity;
import android.arch.lifecycle.Observer;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.HeaderBean;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class HeaderComponent extends AbsUIComponent<MsgPageProps> {
    private ImageView earphone;
    private View flBack;
    private View headerDivider;
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.a mBadgeChangeListener;
    private View mBtnRight;
    private Context mContext;
    private View mHeaderBannerTrigger;
    private IconView mIvArrow;
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.h mPresenter;
    private MsgPageProps mProps;
    private View mRootView;
    private String mTitleStr;
    private TextView mTvStatus;
    private TextView mTvUnreadCount;
    private ImageView titleIcon;
    private TextView tvCancelMultiSelect;
    private TextView tvRight;
    private TextView tvTitle;
    private Runnable removeInputtingMessageRunnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a

        /* renamed from: a  reason: collision with root package name */
        private final HeaderComponent f12068a;

        @Override // java.lang.Runnable
        public void run() {
            this.f12068a.lambda$new$0$HeaderComponent();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f12068a = this;
        }
    };
    private Pair<Boolean, Boolean> mComponentShowState = new Pair<>(false, false);
    boolean arrowTriggered = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$getCancelIconView$9$HeaderComponent() {
        broadcastEvent(Event.obtain("change_multi_select_mode", false));
    }

    private void adjustComponentWidth(Boolean bool, Boolean bool2, Boolean bool3) {
        final int dip2px;
        if (bool == null) {
            bool = (Boolean) this.mComponentShowState.first;
        }
        if (bool2 == null) {
            bool2 = (Boolean) this.mComponentShowState.second;
        }
        this.mComponentShowState = new Pair<>(bool, bool2);
        if ((bool3 == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(bool3)) && !com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) this.mComponentShowState.first) && !com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) this.mComponentShowState.second)) {
            dip2px = ScreenUtil.dip2px(46.0f);
        } else {
            dip2px = ScreenUtil.dip2px(82.0f);
        }
        m.b.a(this.mBtnRight).g(w.f12128a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(dip2px) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.y

            /* renamed from: a  reason: collision with root package name */
            private final int f12130a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return HeaderComponent.lambda$adjustComponentWidth$11$HeaderComponent(this.f12130a, (ViewGroup.LayoutParams) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12130a = dip2px;
            }
        });
        m.b.a(this.flBack).g(z.f12131a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(dip2px) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.aa

            /* renamed from: a  reason: collision with root package name */
            private final int f12074a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return HeaderComponent.lambda$adjustComponentWidth$12$HeaderComponent(this.f12074a, (ViewGroup.LayoutParams) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12074a = dip2px;
            }
        });
    }

    private View getCancelIconView() {
        if (this.tvCancelMultiSelect == null) {
            TextView textView = new TextView(getContext());
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.b(textView, this.mRootView.getContext().getResources().getColor(R.color.pdd_res_0x7f060362), this.mRootView.getContext().getResources().getColor(R.color.pdd_res_0x7f060361));
            textView.setTextSize(1, 15.0f);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_chat_cancel));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.v

                /* renamed from: a  reason: collision with root package name */
                private final HeaderComponent f12127a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f12127a.lambda$getCancelIconView$10$HeaderComponent(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12127a = this;
                }
            });
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            layoutParams.leftMargin = ScreenUtil.dip2px(14.0f);
            ((ViewGroup) this.flBack).addView(textView, layoutParams);
            textView.setPadding(ScreenUtil.dip2px(10.0f), ScreenUtil.dip2px(10.0f), ScreenUtil.dip2px(10.0f), ScreenUtil.dip2px(10.0f));
            this.tvCancelMultiSelect = textView;
        }
        return this.tvCancelMultiSelect;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Integer lambda$adjustComponentWidth$11$HeaderComponent(int i, ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = i;
        return Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Integer lambda$adjustComponentWidth$12$HeaderComponent(int i, ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = i;
        return Integer.valueOf(i);
    }

    private void setHeadUnreadCountListener() {
        boolean z = false;
        if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(this.mProps).g(q.f12122a).g(r.f12123a).g(s.f12124a).c(false)) && com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().l("chat_list.html")) {
            final WeakReference weakReference = new WeakReference(this.mTvUnreadCount);
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.a aVar = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.a(this.mProps.identifier, this.mProps.uid, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, weakReference) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.t

                /* renamed from: a  reason: collision with root package name */
                private final HeaderComponent f12125a;
                private final WeakReference b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12125a.lambda$setHeadUnreadCountListener$7$HeaderComponent(this.b, (Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12125a = this;
                    this.b = weakReference;
                }
            });
            this.mBadgeChangeListener = aVar;
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.d.a(aVar, (1 == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.mProps.identifier) || 6 == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.mProps.identifier)) ? true : true);
        }
    }

    private void start() {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.h hVar = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.h(this, getProps());
        this.mPresenter = hVar;
        hVar.a();
    }

    public Activity getActivity() {
        return (FragmentActivity) this.mContext;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("change_multi_select_mode", event.name)) {
            changeMultiSelectMode(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_head_toggle_head_earphone_icon", event.name)) {
            T t = event.object;
            if (t != 0 && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) t)) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.earphone, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.earphone, 8);
            }
            return true;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_head_switch_head_bottom_divider_visibility", event.name)) {
            View view = this.headerDivider;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object));
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_head_show_header_right_component", event.name)) {
            adjustComponentWidth(null, true, null);
        }
        return this.mPresenter.d(event);
    }

    /* renamed from: hideTyping */
    public void lambda$new$0$HeaderComponent() {
        updateTitle(this.mProps.userInfo.nickname);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initTitle$2$HeaderComponent(View view) {
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.ae

            /* renamed from: a  reason: collision with root package name */
            private final HeaderComponent f12078a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f12078a.lambda$initTitle$1$HeaderComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12078a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initTitle$3$HeaderComponent(View view) {
        broadcastEvent(Event.obtain("fragment_back_pressed", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initTitle$4$HeaderComponent(View view) {
        broadcastEvent(Event.obtain("msg_head_banner_trigger_click", this.mIvArrow.getTag()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$observeSyncState$8$HeaderComponent(Integer num) {
        if (num != null) {
            updateTitle(this.mTitleStr);
        }
    }

    public void showGroupMember(String str) {
        TextView textView = (TextView) this.mRootView.findViewById(R.id.pdd_res_0x7f091bef);
        if (!TextUtils.isEmpty(str)) {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            return;
        }
        textView.setVisibility(8);
    }

    public void showHeadDivider(boolean z) {
        int i;
        View view = this.headerDivider;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
    }

    public void showHeaderBannerTrigger(boolean z, String str, int i) {
        String str2;
        if (this.mHeaderBannerTrigger.getVisibility() != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mHeaderBannerTrigger, 0);
            ((ConstraintLayout.LayoutParams) this.tvTitle.getLayoutParams()).verticalBias = 1.0f;
        }
        if (!this.arrowTriggered) {
            IconView iconView = this.mIvArrow;
            if (z) {
                str2 = "\ue61a";
            } else {
                str2 = "\ue616";
            }
            iconView.setText(str2);
            this.mIvArrow.setTag(Boolean.valueOf(z));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.mTvStatus, str);
        if (i != 0) {
            this.mTvStatus.setTextColor(i);
        }
    }

    public void showRightIcon(boolean z) {
        int i;
        View view = this.mBtnRight;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
    }

    public void toggleBannerTrigger(boolean z) {
        String str;
        IconView iconView = this.mIvArrow;
        if (z) {
            str = "\ue61a";
        } else {
            str = "\ue616";
        }
        iconView.setText(str);
        this.mIvArrow.setTag(Boolean.valueOf(z));
        this.arrowTriggered = true;
    }

    public void updateShieldState(boolean z) {
        View findViewById = this.mRootView.findViewById(R.id.pdd_res_0x7f090b5f);
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
        }
    }

    public void updateTitle(String str) {
        int i;
        this.mTitleStr = str;
        Integer value = com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().f12869a.a().getValue();
        TextView textView = this.tvTitle;
        TextView textView2 = (TextView) this.mRootView.findViewById(R.id.pdd_res_0x7f091bd1);
        if (value != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(value);
        } else {
            i = 0;
        }
        com.xunmeng.pinduoduo.chat.api.a.a.k(textView, textView2, i, str);
        this.tvTitle.setEllipsize(TextUtils.TruncateAt.END);
    }

    private void addBannerPlugin(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(f.f12107a).g(g.f12108a).g(h.f12109a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.mRootView.findViewById(R.id.pdd_res_0x7f090191), msgPageProps);
        }
    }

    private void addHeadBelowAboveMsgListComponent(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(ai.f12082a).g(aj.f12083a).g(ak.f12084a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.mRootView.findViewById(R.id.pdd_res_0x7f0901a2), msgPageProps);
        }
    }

    private void addHeadBelowFirstComponent(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(b.f12086a).g(m.f12114a).g(x.f12129a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.mRootView.findViewById(R.id.pdd_res_0x7f0901a3), msgPageProps);
        }
    }

    private void addHeaderRight(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(c.f12088a).g(d.f12105a).g(e.f12106a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.mRootView.findViewById(R.id.pdd_res_0x7f09088a), msgPageProps);
        }
    }

    private void addTopHeaderComponent(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(af.f12079a).g(ag.f12080a).g(ah.f12081a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.mRootView.findViewById(R.id.pdd_res_0x7f090f04), msgPageProps);
        }
    }

    private void changeMultiSelectMode(boolean z) {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.a aVar;
        adjustComponentWidth(null, null, Boolean.valueOf(z));
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mRootView.findViewById(R.id.pdd_res_0x7f0909d9), 8);
            this.mTvUnreadCount.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mRootView.findViewById(R.id.pdd_res_0x7f091af1), 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(getCancelIconView(), 0);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_fix_multi_select_6200", true) && (aVar = this.mBadgeChangeListener) != null) {
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.d.c(aVar);
                return;
            }
            return;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_fix_multi_select_6200", true)) {
            setHeadUnreadCountListener();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mRootView.findViewById(R.id.pdd_res_0x7f0909d9), 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mRootView.findViewById(R.id.pdd_res_0x7f091af1), 0);
        if (!TextUtils.isEmpty(this.mTvUnreadCount.getText())) {
            this.mTvUnreadCount.setVisibility(0);
        }
        TextView textView = this.tvCancelMultiSelect;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void initTitle(View view) {
        if (com.xunmeng.pinduoduo.chat.foundation.utils.ab.g()) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.mRootView.findViewById(R.id.pdd_res_0x7f090461), new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.i

                /* renamed from: a  reason: collision with root package name */
                private final HeaderComponent f12110a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12110a.lambda$initTitle$2$HeaderComponent((View) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12110a = this;
                }
            });
        }
        this.tvTitle = (TextView) view.findViewById(R.id.tv_title);
        this.headerDivider = this.mRootView.findViewById(R.id.pdd_res_0x7f091cae);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090728);
        this.flBack = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.j

            /* renamed from: a  reason: collision with root package name */
            private final HeaderComponent f12111a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f12111a.lambda$initTitle$3$HeaderComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12111a = this;
            }
        });
        this.mTvUnreadCount = (TextView) view.findViewById(R.id.pdd_res_0x7f091c2e);
        this.mHeaderBannerTrigger = view.findViewById(R.id.pdd_res_0x7f090f20);
        IconView iconView = (IconView) view.findViewById(R.id.pdd_res_0x7f0909be);
        this.mIvArrow = iconView;
        if (iconView != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#9C9C9C"));
            this.mIvArrow.setBackgroundDrawable(gradientDrawable);
        }
        this.earphone = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a5a);
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().c == 2) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.earphone, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.earphone, 8);
        }
        this.mTvStatus = (TextView) view.findViewById(R.id.pdd_res_0x7f0917a7);
        this.mHeaderBannerTrigger.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.k

            /* renamed from: a  reason: collision with root package name */
            private final HeaderComponent f12112a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f12112a.lambda$initTitle$4$HeaderComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12112a = this;
            }
        });
        showRightIcon(view);
        setHeadUnreadCountListener();
        observeSyncState();
        adjustComponentWidth(null, null, null);
        NewEventTrackerUtils.with(this.mContext).pageElSn(2012074).impr().track();
    }

    private void observeSyncState() {
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().f12869a.a().observe(this.mProps.fragment, new Observer(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.u

            /* renamed from: a  reason: collision with root package name */
            private final HeaderComponent f12126a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f12126a.lambda$observeSyncState$8$HeaderComponent((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12126a = this;
            }
        });
    }

    private void showRightIcon(View view) {
        this.mBtnRight = view.findViewById(R.id.pdd_res_0x7f09140e);
        HeaderBean.RightBean rightBean = (HeaderBean.RightBean) m.b.a(this.mProps).g(l.f12113a).g(n.f12115a).g(o.f12120a).b();
        if (rightBean != null) {
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091af1);
            this.tvRight = textView;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, rightBean.iconFont);
            this.mBtnRight.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.p

                /* renamed from: a  reason: collision with root package name */
                private final HeaderComponent f12121a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f12121a.lambda$showRightIcon$5$HeaderComponent(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12121a = this;
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mBtnRight, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$getCancelIconView$10$HeaderComponent(View view) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "change multi", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.ab

            /* renamed from: a  reason: collision with root package name */
            private final HeaderComponent f12075a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12075a.lambda$getCancelIconView$9$HeaderComponent();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12075a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initTitle$1$HeaderComponent(View view) {
        if (com.xunmeng.pinduoduo.chat.base.c.c.a(view)) {
            return;
        }
        dispatchSingleEvent(Event.obtain("msg_head_title_click", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$setHeadUnreadCountListener$6$HeaderComponent(Integer num, TextView textView) {
        boolean z = false;
        if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) > 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) > 99) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_chat_unread_max_text));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, String.valueOf(num));
            }
            textView.setVisibility(0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.pushsdk.a.d);
            textView.setVisibility(8);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) > 0) {
            z = true;
        }
        adjustComponentWidth(Boolean.valueOf(z), null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$setHeadUnreadCountListener$7$HeaderComponent(WeakReference weakReference, final Integer num) {
        m.b.a(weakReference).g(ac.f12076a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, num) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.ad

            /* renamed from: a  reason: collision with root package name */
            private final HeaderComponent f12077a;
            private final Integer b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12077a.lambda$setHeadUnreadCountListener$6$HeaderComponent(this.b, (TextView) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12077a = this;
                this.b = num;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showRightIcon$5$HeaderComponent(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        dispatchSingleEvent(Event.obtain("msg_head_right_click", null));
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.mContext = context;
        this.mProps = msgPageProps;
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c00e8, (ViewGroup) view);
        this.mRootView = N;
        initTitle(N);
        addBannerPlugin(msgPageProps);
        addHeaderRight(msgPageProps);
        addHeadBelowFirstComponent(msgPageProps);
        addTopHeaderComponent(msgPageProps);
        addHeadBelowAboveMsgListComponent(msgPageProps);
        this.mUIView = this.mRootView;
        start();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        this.mPresenter.c();
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.a aVar = this.mBadgeChangeListener;
        if (aVar != null) {
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.d.c(aVar);
        }
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().f12869a.a().removeObservers(this.mProps.fragment);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentResume() {
        super.onComponentResume();
        this.mPresenter.b();
    }

    public void showTyping() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.removeInputtingMessageRunnable);
        updateTitle(ImString.getString((int) R.string.app_chat_other_side_typing));
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("HeaderComponent#showTyping", this.removeInputtingMessageRunnable, 12000L);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "HeaderComponent";
    }
}
