package com.xunmeng.pinduoduo.chat.newChat.base.msglist;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.chat.api.foundation.o;
import com.xunmeng.pinduoduo.chat.base.fragment.ComponentFragment;
import com.xunmeng.pinduoduo.chat.base.lego.aq;
import com.xunmeng.pinduoduo.chat.base.lego.av;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.MsgListPageComponent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class BaseChatFragment extends ComponentFragment {

    /* renamed from: a  reason: collision with root package name */
    private MsgListPageComponent f12031a;
    private MsgPageProps e;
    private List<String> i = new ArrayList(2);
    private boolean j = false;
    private String k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D() {
        this.j = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    protected abstract MsgPageProps f();

    protected abstract boolean h(Event event);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void C(java.util.Map r4) {
        /*
            java.lang.String r0 = "lego_view"
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.h(r4, r0)
            java.lang.String r1 = "node"
            java.lang.Object r4 = com.xunmeng.pinduoduo.aop_defensor.l.h(r4, r1)
            boolean r1 = r0 instanceof java.lang.ref.WeakReference
            r2 = 0
            if (r1 == 0) goto L1e
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            boolean r1 = r0 instanceof com.xunmeng.pinduoduo.lego.v8.view.LegoView
            if (r1 == 0) goto L1e
            com.xunmeng.pinduoduo.lego.v8.view.LegoView r0 = (com.xunmeng.pinduoduo.lego.v8.view.LegoView) r0
            goto L1f
        L1e:
            r0 = r2
        L1f:
            boolean r1 = r4 instanceof java.lang.ref.WeakReference
            if (r1 == 0) goto L30
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r4 = r4.get()
            boolean r1 = r4 instanceof com.xunmeng.el.v8.core.Parser.Node
            if (r1 == 0) goto L30
            r2 = r4
            com.xunmeng.el.v8.core.Parser$Node r2 = (com.xunmeng.el.v8.core.Parser.Node) r2
        L30:
            if (r0 == 0) goto L53
            if (r2 == 0) goto L53
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4b
            r4.<init>()     // Catch: java.lang.Exception -> L4b
            java.lang.String r1 = "result"
            r3 = 1
            r4.put(r1, r3)     // Catch: java.lang.Exception -> L4b
            com.xunmeng.pinduoduo.lego.v8.core.c r0 = r0.getLegoContext()     // Catch: java.lang.Exception -> L4b
            com.xunmeng.el.v8.core.a r0 = r0.cf()     // Catch: java.lang.Exception -> L4b
            r0.k(r2, r4)     // Catch: java.lang.Exception -> L4b
            goto L53
        L4b:
            r4 = move-exception
            java.lang.String r0 = "PDD.BaseChatFragment"
            java.lang.String r1 = "openOtherApp error "
            com.tencent.mars.xlog.PLog.e(r0, r1, r4)
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment.C(java.util.Map):void");
    }

    private void l(MsgPageProps msgPageProps) {
        if (!TextUtils.isEmpty(msgPageProps.uid) && TextUtils.equals(msgPageProps.uid, msgPageProps.selfUserId)) {
            getActivity().finish();
        }
    }

    private void m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        arrayList.add(BotMessageConstants.APP_GO_TO_BACK);
        arrayList.add(BotMessageConstants.APP_GO_TO_FRONT);
        arrayList.add(BotMessageConstants.CHAT_UPDATE_ONE_RAW_IMAGE);
        arrayList.add("chat_update_one_video");
        arrayList.add("msg_flow_scroll_to_bottom");
        arrayList.add("change_multi_select_mode");
        arrayList.add("finish_this_fragment");
        arrayList.addAll(g());
        registerEvent(arrayList);
        this.i.clear();
        this.i.add("message_chat_toast_on_ui");
        registerEvent(this.i);
    }

    private void n(Message0 message0) {
        String optString = message0.payload.optString("toast_text");
        if (!TextUtils.isEmpty(optString)) {
            ToastUtil.showActivityToast(getActivity(), optString);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(java.lang.Object r8, java.util.Map r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof java.lang.Long
            if (r0 == 0) goto L5a
            java.lang.Long r8 = (java.lang.Long) r8
            long r0 = com.xunmeng.pinduoduo.aop_defensor.p.c(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r2 = "open other app, appKey : "
            r8.append(r2)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.String r2 = "PDD.BaseChatFragment"
            java.lang.String r3 = "0"
            com.tencent.mars.xlog.PLog.logI(r2, r8, r3)
            r8 = 1
            r4 = 1
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L5a
            android.content.Intent r0 = com.xunmeng.pinduoduo.chat.foundation.utils.ae.a()     // Catch: java.lang.Throwable -> L3a android.content.ActivityNotFoundException -> L3c
            r7.startActivity(r0)     // Catch: java.lang.Throwable -> L3a android.content.ActivityNotFoundException -> L3c
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r8 = com.xunmeng.pinduoduo.chat.api.foundation.m.a.a(r9)
            com.xunmeng.pinduoduo.chat.api.foundation.c r9 = com.xunmeng.pinduoduo.chat.newChat.base.msglist.e.f12065a
            r8.f(r9)
            goto L5a
        L3a:
            r0 = move-exception
            goto L4e
        L3c:
            r8 = move-exception
            r0 = 0
            java.lang.String r1 = "检查到您手机没有安装微信，请安装后使用该功能"
            com.aimi.android.common.util.ToastUtil.showCustomToast(r1)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)     // Catch: java.lang.Throwable -> L4b
            com.tencent.mars.xlog.PLog.logE(r2, r8, r3)     // Catch: java.lang.Throwable -> L4b
            goto L5a
        L4b:
            r8 = move-exception
            r0 = r8
            r8 = 0
        L4e:
            if (r8 == 0) goto L59
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r8 = com.xunmeng.pinduoduo.chat.api.foundation.m.a.a(r9)
            com.xunmeng.pinduoduo.chat.api.foundation.c r9 = com.xunmeng.pinduoduo.chat.newChat.base.msglist.g.f12067a
            r8.f(r9)
        L59:
            throw r0
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment.o(java.lang.Object, java.util.Map):void");
    }

    public boolean B(Event event) {
        MsgListPageComponent msgListPageComponent = this.f12031a;
        if (msgListPageComponent == null) {
            return false;
        }
        return msgListPageComponent.dispatchSingleEvent(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E() {
        this.f12031a.broadcastEvent(Event.obtain("from_foreground_to_background", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F() {
        this.f12031a.broadcastEvent(Event.obtain("from_background_to_foreground", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean G(Event event) {
        if (l.R("fragment_back_pressed", event.name)) {
            z();
            return true;
        } else if (l.R("open_other_app", event.name)) {
            o(event.object, event.extInfo);
            return true;
        } else if (l.R("show_toast_when_app_resume", event.name)) {
            if (event.object instanceof String) {
                this.k = (String) event.object;
            }
            return true;
        } else {
            return h(event);
        }
    }

    protected List<String> g() {
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (this.j) {
            return super.onBackPressed();
        }
        if (this.f12031a.dispatchSingleEvent(Event.obtain("quit_page_inputPanel_showing", null)) || this.f12031a.dispatchSingleEvent(Event.obtain("quit_page_multiselect_showing", null))) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onInterceptSlide(int i) {
        this.f12031a.dispatchSingleEvent(Event.obtain("event_page_slide", Integer.valueOf(i), null));
        if (i > 5) {
            this.f12031a.dispatchSingleEvent(Event.obtain("quit_page_multiselect_showing", null));
        }
        return super.onInterceptSlide(i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (this.pageContext.isEmpty()) {
            getPageContext();
        }
        super.statPV(this.pageContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean A() {
        if (getActivity() != null && !getActivity().isFinishing()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (A()) {
            return null;
        }
        this.f12031a = new MsgListPageComponent();
        MsgPageProps f = f();
        this.e = f;
        l(f);
        this.f12031a.onComponentCreate((Context) getActivity(), (View) viewGroup, this.e);
        View view = this.f12031a.mUIView;
        this.f12031a.addComponentEventHandler(new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.a

            /* renamed from: a  reason: collision with root package name */
            private final BaseChatFragment f12032a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f12032a.G(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12032a = this;
            }
        });
        m();
        getLifecycle().a(this.f12031a);
        if (!TextUtils.isEmpty(this.e.uid)) {
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.a.a a2 = com.xunmeng.pinduoduo.chat.newChat.base.msglist.a.a.a();
            String str = this.e.uid;
            a2.b(str, com.pushsdk.a.d + hashCode());
        }
        return view;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.b.e();
    }

    @Override // com.xunmeng.pinduoduo.chat.base.fragment.ComponentFragment, android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (A()) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "requestCode", Integer.valueOf(i));
        l.I(hashMap, "resultCode", Integer.valueOf(i2));
        l.I(hashMap, "intent", intent);
        this.f12031a.broadcastEvent(Event.obtain("msg_on_activity_result", null, hashMap));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (!com.aimi.android.common.auth.b.K()) {
            ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (forwardProps != null) {
                com.xunmeng.pinduoduo.api_login.a.a.c(getContext(), forwardProps);
            }
            getActivity().finish();
            PLog.logI("BaseChatFragment", "not login " + forwardProps.toString(), "0");
            return;
        }
        com.xunmeng.pinduoduo.chat.newChat.init.g.a();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (A()) {
            return;
        }
        getActivity().getWindow().setSoftInputMode(48);
        ((aq) o.a(aq.class)).a();
        av.b().c();
        com.xunmeng.pinduoduo.chat.base.legoBuiltIn.a.b().c();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().j();
        getLifecycle().b(this.f12031a);
        if (this.e != null) {
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.a.a.a().c(this.e.uid);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants.LOGIN_STATUS_CHANGED) != false) goto L12;
     */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(com.xunmeng.pinduoduo.basekit.message.Message0 r10) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!TextUtils.isEmpty(this.k)) {
            ToastUtil.showCustomToast(this.k);
            this.k = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (!isHidden()) {
            registerEvent(this.i);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        unRegisterEvent(this.i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onSwipeToFinish() {
        super.onSwipeToFinish();
        com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().j();
    }

    public void z() {
        hideSoftInputFromWindow(getActivity(), getView());
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "PDD.BaseChatFragment#onLeftClick", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.d

            /* renamed from: a  reason: collision with root package name */
            private final BaseChatFragment f12064a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12064a.D();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12064a = this;
            }
        }, 50L);
    }

    public AbsUIComponent x() {
        return this.f12031a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MsgPageProps y() {
        return this.e;
    }
}
