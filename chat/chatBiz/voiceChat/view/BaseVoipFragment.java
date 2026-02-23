package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.al;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class BaseVoipFragment extends PDDFragment implements h {

    /* renamed from: a  reason: collision with root package name */
    protected r f10672a;
    private String y;

    protected abstract View b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    protected abstract boolean c();

    private void z() {
        r rVar = new r();
        this.f10672a = rVar;
        rVar.c(getContext(), this);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h
    public void i() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072XB", "0");
        r rVar = this.f10672a;
        if (rVar != null) {
            rVar.j();
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("BaseVoipFragment#onRoomDisconnect", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.d

            /* renamed from: a  reason: collision with root package name */
            private final BaseVoipFragment f10678a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10678a.r();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10678a = this;
            }
        }, 1000L);
    }

    public final void n() {
        String str;
        if (com.xunmeng.pinduoduo.basekit.util.n.f8803a) {
            str = "语音通话最小化需要您开启悬浮窗权限，请点击“去设置”-“打开允许后台弹出界面”-“打开允许显示悬浮窗";
        } else {
            str = "语音通话最小化需要您开启悬浮窗权限，请点击“去设置”-“打开允许显示悬浮窗";
        }
        AlertDialogHelper.build(getContext()).title(ImString.get(R.string.app_chat_voice_float_window_permission_title)).cancel().content(str).confirm(ImString.get(R.string.app_chat_voice_float_window_permission_confirm)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.g

            /* renamed from: a  reason: collision with root package name */
            private final BaseVoipFragment f10681a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f10681a.o(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10681a = this;
            }
        }).cancelable(false).canceledOnTouchOutside(false).showCloseBtn(true).show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072XO", "0");
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().K();
        com.aimi.android.hybrid.j.a.a().openFloatPermission(getContext());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (this.pageContext.isEmpty()) {
            getPageContext();
        }
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i c = com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().c();
        if (c.q == 2) {
            String str = "1";
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, "pxq", "1");
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, "chat_type", "1");
            Map<String, String> map = this.pageContext;
            if (c.n) {
                str = "2";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "role", str);
        }
        super.statPV(this.pageContext);
    }

    public void e(String str) {
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.a.a().b(com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().c().q).b(getContext(), str, null);
    }

    public void f(String str, Map<String, String> map) {
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.a.a().b(com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().c().q).b(getContext(), str, map);
    }

    public void g(String str) {
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.a.a().b(com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().c().q).c(getContext(), str, null);
    }

    public boolean h() {
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i c = com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().c();
        if (!TextUtils.isEmpty(c.h) && TextUtils.equals(this.y, c.h) && c.f10654a > 0) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View b = b(layoutInflater, viewGroup, bundle);
        z();
        return b;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h
    public void j(final String str, final int i) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("BaseVoipFragment#toast", new Runnable(this, str, i) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.e

            /* renamed from: a  reason: collision with root package name */
            private final BaseVoipFragment f10679a;
            private final String b;
            private final int c;

            @Override // java.lang.Runnable
            public void run() {
                this.f10679a.q(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10679a = this;
                this.b = str;
                this.c = i;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h
    public void k() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("BaseVoipFragment#cancelToast", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.f

            /* renamed from: a  reason: collision with root package name */
            private final BaseVoipFragment f10680a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10680a.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10680a = this;
            }
        });
    }

    public final boolean m() {
        return com.aimi.android.hybrid.j.a.a().checkFloatPermission(getContext());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (!m()) {
            n();
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.y = com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().c().h;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        r rVar = this.f10672a;
        if (rVar != null) {
            rVar.k();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        al.b(NewBaseApplication.getContext(), false);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (!h() && c() && m()) {
            al.b(getContext(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        ToastUtil.cancel(getContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(String str, int i) {
        ToastUtil.showActivityToastWithCustomMargins((Activity) getActivity(), str, i, 81, new ToastUtil.a(0, ScreenUtil.dip2px(272.0f), 0, 0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        String str = com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().c().h;
        if (!TextUtils.equals(str, this.y) || TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yb", "0");
            finish();
        }
    }

    public void d() {
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h
    public void l() {
    }
}
