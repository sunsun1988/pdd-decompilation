package com.xunmeng.pinduoduo.chat.timeline.group.base;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Switch;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.chat.chatBiz.view.a.a;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.timeline.group.a.a;
import com.xunmeng.pinduoduo.chat.timeline.group.view.RecycleviewItem;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class MomentsBaseSettingFragment extends PDDFragment {
    private com.xunmeng.pinduoduo.chat.timeline.group.view.a A;
    private n B;
    private LoadingViewHolder b = new LoadingViewHolder();
    private a.C0562a e;
    private PDDRecyclerView f;
    protected View g;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Switch f12943a;

        AnonymousClass1(Switch r2) {
            this.f12943a = r2;
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: c */
        public void e(final Boolean bool) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Chat;
            final Switch r3 = this.f12943a;
            threadPool.uiTask(threadBiz, "PDDFragment#setShieldSwitch", new Runnable(r3, bool) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.l

                /* renamed from: a  reason: collision with root package name */
                private final Switch f12956a;
                private final Boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12956a.setChecked(com.xunmeng.pinduoduo.aop_defensor.p.g(this.b));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12956a = r3;
                    this.b = bool;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Switch f12944a;

        AnonymousClass2(Switch r2) {
            this.f12944a = r2;
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: c */
        public void e(final Boolean bool) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Chat;
            final Switch r3 = this.f12944a;
            threadPool.uiTask(threadBiz, "PDDFragment#setTopSwitch", new Runnable(r3, bool) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.m

                /* renamed from: a  reason: collision with root package name */
                private final Switch f12957a;
                private final Boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12957a.setChecked(com.xunmeng.pinduoduo.aop_defensor.p.g(this.b));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12957a = r3;
                    this.b = bool;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
        }
    }

    protected abstract void d(RecycleviewItem recycleviewItem);

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        n nVar = new n(this, h());
        this.B = nVar;
        nVar.b();
    }

    public void i(boolean z) {
        final Switch r0 = (Switch) this.g.findViewById(R.id.pdd_res_0x7f0901bb);
        r0.setChecked(z);
        r0.setOnClickListener(new View.OnClickListener(this, r0) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.b

            /* renamed from: a  reason: collision with root package name */
            private final MomentsBaseSettingFragment f12946a;
            private final Switch b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f12946a.y(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12946a = this;
                this.b = r0;
            }
        });
    }

    public void j(boolean z) {
        final Switch r0 = (Switch) this.rootView.findViewById(R.id.pdd_res_0x7f0901be);
        r0.setChecked(z);
        r0.setOnClickListener(new View.OnClickListener(this, r0) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.d

            /* renamed from: a  reason: collision with root package name */
            private final MomentsBaseSettingFragment f12948a;
            private final Switch b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f12948a.x(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12948a = this;
                this.b = r0;
            }
        });
    }

    public void l(List<RecycleviewItem> list) {
        this.A.d(list);
        this.A.c = new a.b<RecycleviewItem>() { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment.3
            @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.a.a.b
            /* renamed from: d */
            public void a(int i, RecycleviewItem recycleviewItem) {
                MomentsBaseSettingFragment.this.d(recycleviewItem);
            }

            @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.a.a.b
            /* renamed from: e */
            public void b(int i, RecycleviewItem recycleviewItem) {
            }
        };
        E(this.g);
    }

    public void n() {
        this.b.showLoading(this.g, com.pushsdk.a.d, LoadingType.BLACK);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (this.pageContext.isEmpty()) {
            getPageContext();
        }
        super.statPV(this.pageContext);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u() {
        this.b.hideLoading();
    }

    private void C() {
        ForwardProps forwardProps;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            this.e = new a.C0562a();
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(forwardProps.getProps(), JsonObject.class);
            this.e.f12940a = jsonObject.get("userId").getAsString();
            if (jsonObject.has(GroupMemberFTSPO.GROUP_ID)) {
                this.e.b = jsonObject.get(GroupMemberFTSPO.GROUP_ID).getAsString();
            } else if (jsonObject.has(GroupMemberFTSPO.UID)) {
                this.e.b = jsonObject.get(GroupMemberFTSPO.UID).getAsString();
            }
            this.e.c = jsonObject.get("identifier").getAsString();
        }
        if (!TextUtils.isEmpty(this.e.c)) {
            com.xunmeng.pinduoduo.chat.datasdk.sync.b.e(this.e.c);
        }
    }

    private void D(View view) {
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.tv_title), "聊天信息");
        ((TextView) view.findViewById(R.id.pdd_res_0x7f091af1)).setVisibility(4);
        view.findViewById(R.id.pdd_res_0x7f090728).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.a

            /* renamed from: a  reason: collision with root package name */
            private final MomentsBaseSettingFragment f12945a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f12945a.z(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12945a = this;
            }
        });
    }

    private void E(View view) {
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0901a9);
        if (Build.VERSION.SDK_INT >= 23) {
            findViewById.setForeground(findViewById.getContext().getDrawable(R.drawable.pdd_res_0x7f07014c));
        }
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.e

            /* renamed from: a  reason: collision with root package name */
            private final MomentsBaseSettingFragment f12949a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f12949a.w(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12949a = this;
            }
        });
    }

    private void F() {
        AlertDialogHelper.showStandardDialog(getContext(), true, ImString.getString((int) R.string.app_chat_group_setting_clear_group_msg), com.pushsdk.a.d, "清空聊天记录", "取消", new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.h

            /* renamed from: a  reason: collision with root package name */
            private final MomentsBaseSettingFragment f12952a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f12952a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12952a = this;
            }
        }, i.f12953a, j.f12954a, k.f12955a);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0118, viewGroup, false);
        this.g = inflate;
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) inflate.findViewById(R.id.pdd_res_0x7f0901b9);
        this.f = pDDRecyclerView;
        pDDRecyclerView.setNestedScrollingEnabled(false);
        this.A = new com.xunmeng.pinduoduo.chat.timeline.group.view.a(getContext());
        PDDRecyclerView pDDRecyclerView2 = this.f;
        pDDRecyclerView2.setLayoutManager(new GridLayoutManager(pDDRecyclerView2.getContext(), 5));
        this.f.setAdapter(this.A);
        C();
        D(this.g);
        a();
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k(View view, final String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_disable_group_complait_5460", false)) {
            return;
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0901ab);
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        if (Build.VERSION.SDK_INT >= 23) {
            findViewById.setForeground(findViewById.getContext().getDrawable(R.drawable.pdd_res_0x7f07014c));
        }
        findViewById.setOnClickListener(new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.f

            /* renamed from: a  reason: collision with root package name */
            private final MomentsBaseSettingFragment f12950a;
            private final String b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f12950a.v(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12950a = this;
                this.b = str;
            }
        });
    }

    public void o() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MomentsBaseSettingFragment#hideLoadingView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.g

            /* renamed from: a  reason: collision with root package name */
            private final MomentsBaseSettingFragment f12951a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12951a.u();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12951a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        com.xunmeng.pinduoduo.chat.newChat.init.g.a();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        if (getActivity() != null && (window = getActivity().getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MomentsBaseSettingFragment#showMsgCleanDialog", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.c

            /* renamed from: a  reason: collision with root package name */
            private final MomentsBaseSettingFragment f12947a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12947a.t();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12947a = this;
            }
        });
        NewEventTrackerUtils.with(this).pageElSn(4372587).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t() {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.e.c).u(h().b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(Switch r3, View view) {
        boolean isChecked = r3.isChecked();
        NewEventTrackerUtils.with(this).pageElSn(4451018).click().track();
        this.B.d(isChecked, new AnonymousClass2(r3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(Switch r3, View view) {
        boolean isChecked = r3.isChecked();
        NewEventTrackerUtils.with(this).pageElSn(4451019).click().track();
        this.B.c(isChecked, new AnonymousClass1(r3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(View view) {
        getActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void q(DialogInterface dialogInterface) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void r(View view) {
    }

    protected void c(String str) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(View view) {
        F();
    }

    public a.C0562a h() {
        return this.e;
    }

    protected void m() {
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(String str, View view) {
        c(str);
    }
}
