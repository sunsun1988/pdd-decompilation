package com.xunmeng.pinduoduo.chat.maicai;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.foundation.a;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.maicai.MaiCaiChatFragment;
import com.xunmeng.pinduoduo.chat.maicai.service.MaicaiService;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.HeaderBean;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.RichTextBinder;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MaiCaiChatFragment extends BaseChatFragment implements com.xunmeng.pinduoduo.chat.api.c.b, com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.a {
    @EventTrackInfo(key = "page_name", value = "chat_detail_ddmc")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "116981")
    private String pageSn;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.maicai.MaiCaiChatFragment$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<List<UserInfo>> {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: d */
        public void a(List<UserInfo> list) {
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                MaiCaiChatFragment.this.y().userInfo.avatar = ((UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getAvatar();
                MaiCaiChatFragment.this.y().userInfo.nickname = ((UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getRemarkName();
                ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MaiCaiChatFragment#update_title", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.maicai.t

                    /* renamed from: a  reason: collision with root package name */
                    private final MaiCaiChatFragment.AnonymousClass1 f11456a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11456a.e();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11456a = this;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e() {
            MaiCaiChatFragment.this.x().dispatchSingleEvent(Event.obtain("msg_only_head_update_title", MaiCaiChatFragment.this.y().userInfo.nickname));
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.api.c.b
    public boolean a(GlobalEntity globalEntity) {
        if (globalEntity == null || y() == null) {
            return true;
        }
        if (TextUtils.equals(globalEntity.getUid(), y().selfUserId)) {
            return false;
        }
        return !TextUtils.equals(globalEntity.getUid(), y().uid);
    }

    private MsgPageProps H(String str, String str2, String str3, String str4) {
        MsgPageProps msgPageProps = new MsgPageProps();
        String e = e();
        String selfUserId = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(e).getSelfUserId(e);
        msgPageProps.uid = str;
        msgPageProps.selfUserId = selfUserId;
        msgPageProps.identifier = e;
        msgPageProps.fragment = this;
        msgPageProps.iBizPlugin = L();
        msgPageProps.userInfo.nickname = str2;
        msgPageProps.userInfo.avatar = str3;
        msgPageProps.mallExtInfo.orderSn = str4;
        return msgPageProps;
    }

    private void J() {
        new MaicaiService().getUserInfoFromRemote(e(), Arrays.asList(y().uid), new AnonymousClass1());
    }

    private void K() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("convUid", y().uid);
        jsonObject.addProperty("chatTypeId", Integer.valueOf(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(e()).e()));
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.c("MaiCaiChatFragment", "url: /api/prairie/chat/conv/enter_conv params " + jsonObject.toString());
        NetworkWrapV2.c("/api/prairie/chat/conv/enter_conv", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.f.a(), new NetworkWrapV2.a<JsonObject>(JsonObject.class) { // from class: com.xunmeng.pinduoduo.chat.maicai.MaiCaiChatFragment.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
            /* renamed from: f */
            public void a(NetworkWrapV2.b bVar, JsonObject jsonObject2) {
                if (bVar != null) {
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("MaiCaiChatFragment", "reportConvEnter " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(bVar));
                    return;
                }
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("MaiCaiChatFragment", "reportConvEnter " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2));
            }
        });
    }

    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p L() {
        return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p() { // from class: com.xunmeng.pinduoduo.chat.maicai.MaiCaiChatFragment.3
            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o b() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o() { // from class: com.xunmeng.pinduoduo.chat.maicai.MaiCaiChatFragment.3.1
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public HeaderBean.RightBean e() {
                        HeaderBean.RightBean rightBean = new HeaderBean.RightBean();
                        rightBean.iconFont = "\ue86c";
                        return rightBean;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public boolean d() {
                        return true;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r c() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r() { // from class: com.xunmeng.pinduoduo.chat.maicai.MaiCaiChatFragment.3.2
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public int[] b() {
                        return new int[]{0, 1, 31, 64, 56};
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a e(int i) {
                        if (i == 56) {
                            return new RichTextBinder();
                        }
                        return super.e(i);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean c() {
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean d() {
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean f() {
                        return false;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q d() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q() { // from class: com.xunmeng.pinduoduo.chat.maicai.MaiCaiChatFragment.3.3
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public List<Integer> c() {
                        return Arrays.asList(1);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public List<ImageAction> b() {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new ImageAction.Builder().logoRes("\ue862").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_order)).type(1).build());
                        arrayList.add(new ImageAction.Builder().logoRes("\ue865").logoResSize(20).name(ImString.getString((int) R.string.app_chat_action_gallery)).type(2).build());
                        arrayList.add(new ImageAction.Builder().logoRes("\ue85e").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_capture)).type(3).build());
                        return arrayList;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public AbsUIComponent f() {
                        return new VoiceToWordInputPanelLeftComponent();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public String d() {
                        return "chat.gif_daren";
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public boolean g() {
                        return true;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public String h() {
                        return "maicai";
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s e() {
                return null;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject p(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.a
    public void b(Message message, boolean z) {
        if (!z) {
            Map<String, Object> tempExt = message.getTempExt();
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(tempExt, "errorCode");
            if ((h instanceof String) && TextUtils.equals((String) h, "80000")) {
                Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(tempExt, "errorMsg");
                if (h2 instanceof String) {
                    String str = (String) h2;
                    if (!str.isEmpty()) {
                        ToastUtil.showCustomToast(str);
                        tempExt.remove("errorCode");
                        tempExt.remove("errorMsg");
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment
    protected boolean h(Event event) {
        char c;
        String str = event.name;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -1238118716) {
            if (i == -91112638 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "inputpanel_grid_item_event")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_head_right_click")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1 && (event.object instanceof Integer) && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object) == 1) {
                Bundle bundle = new Bundle();
                bundle.putString("name", "maicai-order-list-page");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("host_id", y().uid);
                jsonObject.addProperty("page_size", (Number) 10);
                bundle.putString("params", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
                com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b bVar = new com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b(getContext(), bundle);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerDialog");
                bVar.c(y().getClickActionContext());
                bVar.f();
            }
        } else {
            i();
        }
        return false;
    }

    private void I() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_enable_maicai_msg_send_failed_toast_6440", true)) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.b.a().b(this);
        }
    }

    private void M(Context context, int i) {
        NewEventTrackerUtils.with(context).pageElSn(i).click().track();
    }

    public String e() {
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(9).i();
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment
    protected MsgPageProps f() {
        ForwardProps forwardProps;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(forwardProps.getProps(), JsonObject.class);
            return H(com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "host_id"), com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, LiveChatRichSpan.CONTENT_TYPE_NICKNAME), com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "avatar"), com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "order_sn"));
        }
        return new MsgPageProps();
    }

    public void i() {
        if (y() != null) {
            RouterService.getInstance().go(getActivity(), "ywgnpxpt.html?_p_page=vgt_mall_list&_t_timestamp=mobile-vegetables&_x_cid=ddmc_user_chat", null);
            M(getContext(), 2012074);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(JsonObject jsonObject) {
        if (isAdded() && this.rootView != null) {
            String str = (String) m.b.a(jsonObject).g(b.f11438a).g(l.f11448a).c(com.pushsdk.a.d);
            String str2 = (String) m.b.a(jsonObject).g(m.f11449a).g(n.f11450a).c(com.pushsdk.a.d);
            String str3 = (String) m.b.a(jsonObject).g(o.f11451a).g(p.f11452a).c(com.pushsdk.a.d);
            JsonObject jsonObject2 = (JsonObject) m.b.a(jsonObject).g(q.f11453a).g(r.f11454a).g(s.f11455a).b();
            String str4 = (String) m.b.a(jsonObject2).g(c.f11439a).g(d.f11440a).c(com.pushsdk.a.d);
            String str5 = (String) m.b.a(jsonObject2).g(e.f11441a).g(f.f11442a).c(com.pushsdk.a.d);
            JsonObject jsonObject3 = (JsonObject) m.b.a(jsonObject).g(g.f11443a).g(h.f11444a).g(i.f11445a).g(j.f11446a).b();
            if (jsonObject3 != null && jsonObject3.entrySet().size() > 0) {
                FrameLayout frameLayout = (FrameLayout) this.rootView;
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.add("apiData", (JsonElement) m.b.a(jsonObject).g(k.f11447a).b());
                JsonObject jsonObject5 = new JsonObject();
                jsonObject5.addProperty("convUid", y().uid);
                jsonObject5.addProperty("chatTypeId", (Number) 24);
                jsonObject4.add("userInfo", jsonObject5);
                if (!TextUtils.isEmpty(str4)) {
                    com.xunmeng.pinduoduo.chat.foundation.a.a().f(str, frameLayout, str4, jsonObject4, y(), str5);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (A()) {
            return;
        }
        J();
        K();
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.b.a().c(this);
        com.xunmeng.pinduoduo.chat.foundation.a.a().g();
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (A()) {
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ForwardProps forwardProps;
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("chat_type_id", (Number) 24);
            jsonObject.add(BaseFragment.EXTRA_KEY_PROPS, (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(forwardProps.getProps(), JsonObject.class));
            com.xunmeng.pinduoduo.chat.foundation.a.a().e(jsonObject, new a.InterfaceC0534a(this) { // from class: com.xunmeng.pinduoduo.chat.maicai.a
                private final MaiCaiChatFragment b;

                @Override // com.xunmeng.pinduoduo.chat.foundation.a.InterfaceC0534a
                public void a(JsonObject jsonObject2) {
                    this.b.j(jsonObject2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        I();
    }
}
