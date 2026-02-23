package com.xunmeng.pinduoduo.chat.mall.mall;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.activity.NewPageActivity;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerFragment;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent.HeaderComponent;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.HeadComponent.HeaderGoldStyleComponent;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.logicComponent.MallDialogComponent;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallUserInfoViewModel;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.a;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment;
import com.xunmeng.pinduoduo.chat.mall.mall.component.MallStatusTitleGlobalComponent;
import com.xunmeng.pinduoduo.chat.mall.mall.component.StoreActiveStatusTitleComponent;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MallUserInfo;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.MultiSelectBottomEntity;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatMallInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.goods.ChatGoodsInfo;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.interfaces.IRegionService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallChatFragment extends BaseMallChatFragment implements com.xunmeng.pinduoduo.chat.mall.base.apm.a {
    public static com.android.efix.a cE;
    private String dn;

    /* renamed from: do  reason: not valid java name */
    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a f6do;
    private long dr;
    private long ds;
    private a dt;
    private com.xunmeng.pinduoduo.chat.biz.mallPromotion.c du;
    @EventTrackInfo(key = "page_name", value = "talk")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10041")
    private String pageSn;
    @EventTrackInfo(key = "mall_id", value = com.pushsdk.a.d)
    private String trackMallId;
    @EventTrackInfo(key = "wait_duration")
    private String waitDuration;
    private List<String> dl = new ArrayList(16);
    private List<String> dm = new ArrayList(16);
    private boolean dp = true;
    private boolean dq = true;
    private final Map<String, Long> dv = new ConcurrentHashMap();
    private boolean dw = true;
    private final boolean dx = com.xunmeng.pinduoduo.chat.foundation.utils.z.C();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 extends NetworkWrapV2.a<JsonObject> {
        public static com.android.efix.a e;

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
        /* renamed from: g */
        public void a(NetworkWrapV2.b bVar, JsonObject jsonObject) {
            if (com.android.efix.d.c(new Object[]{bVar, jsonObject}, this, e, false, 5467).f1422a) {
                return;
            }
            if (bVar != null) {
                String str = (String) m.b.a(bVar).g(bg.f11720a).c(com.pushsdk.a.d);
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.showCustomToast(str);
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(jsonObject).g(bh.f11721a).g(bi.f11722a).c(false))) {
                RouterService.getInstance().go(MallChatFragment.this.getContext(), (String) m.b.a(jsonObject).g(bj.f11723a).g(bk.f11724a).c(com.pushsdk.a.d), null);
            } else {
                ToastUtil.showCustomToast((String) m.b.a(jsonObject).g(bl.f11725a).g(bm.f11726a).c(com.pushsdk.a.d));
            }
        }

        AnonymousClass3(Class cls) {
            super(cls);
        }
    }

    private void dB(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, cE, false, 5432).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "refer_page_name", aP());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "chat_mid", str);
        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(39).g(hashMap).l();
    }

    private void dC(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, cE, false, 5433).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "refer_page_name", aP());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "chat_mid", str);
        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(40).g(hashMap).l();
    }

    private void dD(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, cE, false, 5442).f1422a) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("MallChatFragment#sendCombinedPaymentText", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.i

            /* renamed from: a  reason: collision with root package name */
            private final MallChatFragment f11775a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f11775a.cQ(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11775a = this;
                this.b = str;
            }
        }, 50L);
    }

    private void dF() {
        Window window;
        if (!com.android.efix.d.c(new Object[0], this, cE, false, 5445).f1422a && bu() && com.xunmeng.pinduoduo.chat.foundation.utils.z.x() && (window = (Window) m.a.a(getActivity()).g(l.f11778a).c(null)) != null && BarUtils.n(window, 0)) {
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 8192);
        }
    }

    private void dG() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 5454).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_id", this.mMallId);
        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/azeroth/workflow/service/progress").header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new AnonymousClass3(JsonObject.class)).build().execute();
    }

    private boolean dI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 5458);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.chat.base.c.r.a(), this.mMallId) && com.xunmeng.pinduoduo.chat.foundation.utils.z.v();
    }

    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a dy() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 5425);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a) c.b;
        }
        if (this.f6do == null) {
            this.f6do = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a();
        }
        return this.f6do;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dz */
    public int dk(ForwardProps forwardProps) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{forwardProps}, this, cE, false, 5429);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps()) && forwardProps.getProps() != null) {
            try {
                if (bu()) {
                    return 1;
                }
                return com.xunmeng.pinduoduo.aop_defensor.k.a(forwardProps.getProps()).optInt("activity_style_", 0);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.apm.a
    public void a(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, cE, false, 5423).f1422a && this.dx && !cI()) {
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            if (!this.dv.containsKey(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.dv, str, Long.valueOf(realLocalTimeV2 - this.dr));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public boolean ac(Event event) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{event}, this, cE, false, 5453);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("inputpanel_grid_item_event", event.name)) {
            if (event.object instanceof Integer) {
                if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object) != 27) {
                    return false;
                }
                dG();
                return true;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("enter_page_update_mall_tag_click_to_show", event.name)) {
            com.xunmeng.pinduoduo.chat.biz.mallPromotion.c cVar = this.du;
            if (cVar != null) {
                cVar.e();
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_show_bottom_input_or_soft_tag", event.name)) {
            this.H.p();
        }
        return super.ac(event);
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p ae() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 5434);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p) c.b;
        }
        return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p() { // from class: com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f11685a;

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o b() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f11685a, false, 5460);
                if (c2.f1422a) {
                    return (com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o) c2.b;
                }
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o() { // from class: com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment.1.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f11687a;

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent g() {
                        com.android.efix.e c3 = com.android.efix.d.c(new Object[0], this, f11687a, false, 5462);
                        if (c3.f1422a) {
                            return (AbsUIComponent) c3.b;
                        }
                        if (MallChatFragment.this.bu()) {
                            return new MallStatusTitleGlobalComponent();
                        }
                        return new StoreActiveStatusTitleComponent();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent h() {
                        com.android.efix.e c3 = com.android.efix.d.c(new Object[0], this, f11687a, false, 5465);
                        if (c3.f1422a) {
                            return (AbsUIComponent) c3.b;
                        }
                        return MallChatFragment.this.cF();
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s e() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f11685a, false, 5459);
                if (c2.f1422a) {
                    return (com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s) c2.b;
                }
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s() { // from class: com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment.1.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f11686a;

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public List<AbsUIComponent> b() {
                        com.android.efix.e c3 = com.android.efix.d.c(new Object[0], this, f11686a, false, 5461);
                        if (c3.f1422a) {
                            return (List) c3.b;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.e()) {
                            arrayList.add(new MallDialogComponent());
                        }
                        return arrayList;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public List<MultiSelectBottomEntity> e() {
                        com.android.efix.e c3 = com.android.efix.d.c(new Object[0], this, f11686a, false, 5464);
                        if (c3.f1422a) {
                            return (List) c3.b;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new MultiSelectBottomEntity(0, ImString.get(R.string.app_chat_multi_select_action_one)));
                        arrayList.add(new MultiSelectBottomEntity(1, ImString.get(R.string.app_chat_multi_select_action_all)));
                        return arrayList;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public boolean f() {
                        com.android.efix.e c3 = com.android.efix.d.c(new Object[0], this, f11686a, false, 5466);
                        if (c3.f1422a) {
                            return ((Boolean) c3.b).booleanValue();
                        }
                        return MallChatFragment.this.cI();
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r c() {
                return null;
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q d() {
                return null;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.apm.a
    public void b() {
        if (!com.android.efix.d.c(new Object[0], this, cE, false, 5424).f1422a && this.dx && this.dw && !cI()) {
            this.dw = false;
            final com.xunmeng.pinduoduo.util.page_time.a e = com.xunmeng.pinduoduo.util.page_time.g.e(this).a(10003).e("page_name", "mall_chat").e("page_sn", "10041");
            m.b.a(this.dv).g(b.f11713a).h(c.b).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(e) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.n

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.util.page_time.a f11780a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11780a.c((String) r2.getKey(), com.xunmeng.pinduoduo.aop_defensor.p.c((Long) ((Map.Entry) obj).getValue()));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11780a = e;
                }
            });
            e.g();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public JsonObject bB() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 5456);
        if (c.f1422a) {
            return (JsonObject) c.b;
        }
        if (this.dt == null) {
            this.dt = new a();
        }
        return this.dt.a(getContext());
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bf(List<Message> list, int i) {
        if (com.android.efix.d.c(new Object[]{list, new Integer(i)}, this, cE, false, 5449).f1422a) {
            return;
        }
        if (this.dq) {
            this.dq = false;
            a("start_render");
        }
        super.bf(list, i);
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public boolean bu() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 5457);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (cI() || com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.chat.base.c.r.a(), this.mMallId)) {
            return false;
        }
        return com.xunmeng.pinduoduo.chat.foundation.utils.z.v();
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment, com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bv() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 5437).f1422a) {
            return;
        }
        super.bv();
        this.dl.add(BotMessageConstants.COMPLAINT_STATUS_CHANGE);
        this.dl.add("LiveRoomEndNotification");
        this.dl.add("message_chat_payment_send_goods_card_message");
        this.dl.add("lego_dialog_pull_up_keyboard");
        this.dl.add("ChatLegoGoToMsgPosition");
        registerEvent(this.dl);
        registerEvent(this.dm);
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bx() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 5448).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007300", "0");
        if (cI()) {
            ThreadPool.getInstance().getMainHandler2(ThreadBiz.Chat).postDelayed(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.x

                /* renamed from: a  reason: collision with root package name */
                private final MallChatFragment f11790a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11790a.cL();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11790a = this;
                }
            }, 280L);
            return;
        }
        a("start_load_message");
        this.k.c();
    }

    public AbsUIComponent cF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 5435);
        if (c.f1422a) {
            return (AbsUIComponent) c.b;
        }
        if (bu()) {
            return new HeaderGoldStyleComponent();
        }
        return new HeaderComponent();
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.d
    public void cG(View view, final Message message, int i) {
        String str;
        Conversation conversation;
        if (com.android.efix.d.c(new Object[]{view, message, new Integer(i)}, this, cE, false, 5446).f1422a) {
            return;
        }
        if (!aE(message) && (this.K == null || this.K.isAction_to_mall())) {
            if (!TextUtils.isEmpty(this.dn)) {
                str = this.dn;
            } else {
                str = PageUrlJoint.pageUrlWithSuffix("mall_page.html") + "mall_id=" + this.mMallId + "&ts=" + System.currentTimeMillis();
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_user_navigate_5940", true) && i == LstMessage.Constant.CS_TYPE_MANUAL) {
                MallChatViewModel mallChatViewModel = (MallChatViewModel) m.b.a(this).g(m.f11779a).g(o.f11781a).b();
                if (mallChatViewModel == null || (conversation = (Conversation) m.b.a(mallChatViewModel).g(p.f11782a).g(q.f11783a).b()) == null) {
                    return;
                }
                MallUserInfo mallUserInfo = (MallUserInfo) m.b.a(this).g(r.f11784a).g(s.f11785a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this, message) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.t

                    /* renamed from: a  reason: collision with root package name */
                    private final MallChatFragment f11786a;
                    private final Message b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        return this.f11786a.cM(this.b, (MallUserInfoViewModel) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11786a = this;
                        this.b = message;
                    }
                }).b();
                if (mallUserInfo == null) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00072ZW", "0");
                    return;
                }
                dH(conversation, mallUserInfo, (ChatMallInfo) m.b.a(mallChatViewModel).g(u.f11787a).g(v.f11788a).g(w.f11789a).b(), str);
            } else if (!TextUtils.isEmpty(this.dn)) {
                com.xunmeng.pinduoduo.chat.foundation.utils.d.k(getContext(), this.dn);
            } else {
                com.xunmeng.pinduoduo.chat.foundation.utils.d.t(getContext(), this.mMallId);
            }
        }
        com.xunmeng.pinduoduo.chat.foundation.utils.d.i(getContext(), this.mMallId, 911702, i);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void cH() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 5447).f1422a) {
            return;
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(3243665).click().track();
        if (!TextUtils.isEmpty(this.dn)) {
            RouterService.getInstance().go(getContext(), this.dn, null);
        } else {
            com.xunmeng.pinduoduo.chat.foundation.utils.d.t(getContext(), this.mMallId);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    public void cf() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 5430).f1422a) {
            return;
        }
        String str = (String) m.b.a(this.e).g(aj.f11696a).b();
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.i()) {
            if (!TextUtils.isEmpty(str)) {
                String dA = dA(str);
                if (!TextUtils.isEmpty(dA)) {
                    this.mMallId = dA;
                    return;
                } else {
                    super.cf();
                    return;
                }
            }
            super.cf();
            return;
        }
        super.cf();
        if (TextUtils.isEmpty(this.mMallId) && !TextUtils.isEmpty(str)) {
            String dA2 = dA(str);
            if (!TextUtils.isEmpty(dA2)) {
                this.mMallId = dA2;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment, com.xunmeng.pinduoduo.deprecated.chat.b
    public void ci(LstMessage lstMessage) {
        ForwardProps forwardProps;
        if (com.android.efix.d.c(new Object[]{lstMessage}, this, cE, false, 5438).f1422a) {
            return;
        }
        super.ci(lstMessage);
        Object moduleService = Router.build("region_service").getModuleService(IRegionService.class);
        if (moduleService instanceof IRegionService) {
            final JsonObject jsonObject = new JsonObject();
            Bundle arguments = getArguments();
            if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
                jsonObject.addProperty("chat_type_id", (Number) 1);
                jsonObject.add(BaseFragment.EXTRA_KEY_PROPS, (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(forwardProps.getProps(), JsonObject.class));
                List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(b) >= 2) {
                    jsonObject.addProperty("refer", ((PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, com.xunmeng.pinduoduo.aop_defensor.l.u(b) - 2)).page_url);
                }
            }
            ((IRegionService) moduleService).readAddressCacheModel(new IRegionService.a(this, jsonObject) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.bc

                /* renamed from: a  reason: collision with root package name */
                private final MallChatFragment f11716a;
                private final JsonObject b;

                @Override // com.xunmeng.pinduoduo.interfaces.IRegionService.a
                public void onSuccess(List list, boolean z) {
                    this.f11716a.cV(this.b, list, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11716a = this;
                    this.b = jsonObject;
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, "LiveRoomEndNotification") != false) goto L10;
     */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ck(final com.xunmeng.pinduoduo.basekit.message.Message0 r9) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment.ck(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    public void cl(ChatMallInfo chatMallInfo) {
        if (com.android.efix.d.c(new Object[]{chatMallInfo}, this, cE, false, 5440).f1422a) {
            return;
        }
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(chatMallInfo.getExtraInfo()).g(bf.f11719a).g(d.f11758a).c(Boolean.FALSE));
        PLog.logI("MallChatFragment", "mall in live:" + g, "0");
        if (g) {
            dy().a(this.rootView, (String) m.b.a(chatMallInfo.getExtraInfo()).g(e.f11759a).g(f.f11760a).b());
            if (bu()) {
                dy().c(this.H.o(getActivity()));
            }
        } else {
            com.xunmeng.pinduoduo.chat.service.live.f.b().g(this.mMallId);
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a aVar = this.f6do;
            if (aVar != null) {
                aVar.b(this.rootView);
            }
        }
        com.xunmeng.pinduoduo.chat.service.live.f.b().q(this.mMallId, com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(chatMallInfo.getExtraInfo()).g(g.f11773a).g(h.f11774a).c(Boolean.FALSE)));
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    public void cm(ChatMallInfo chatMallInfo) {
        if (!com.android.efix.d.c(new Object[]{chatMallInfo}, this, cE, false, 5441).f1422a && !TextUtils.isEmpty(chatMallInfo.getBrandMallUrl())) {
            this.dn = chatMallInfo.getBrandMallUrl();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    public boolean cp(Event event) {
        final ChatGoodsInfo.SendNotifyInfo sendNotifyInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{event}, this, cE, false, 5450);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("move_down_live_room_postion", event.name) && (event.object instanceof Integer)) {
            dy().c(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object));
            af(Event.obtain("input_panel_adjust_max_height", (Integer) event.object));
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("move_down_live_room_position_update", event.name)) {
            int o = this.H.o(getActivity());
            dy().c(o);
            af(Event.obtain("input_panel_adjust_max_height", Integer.valueOf(o)));
            return true;
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("trigger_update_promotion", event.name)) {
            return false;
        } else {
            if (event.object instanceof ChatGoodsInfo.SendNotifyInfo) {
                sendNotifyInfo = (ChatGoodsInfo.SendNotifyInfo) event.object;
            } else {
                sendNotifyInfo = null;
            }
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MallChatFragment#dispatchPromotionEvent", new Runnable(this, sendNotifyInfo) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.z

                /* renamed from: a  reason: collision with root package name */
                private final MallChatFragment f11791a;
                private final ChatGoodsInfo.SendNotifyInfo b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11791a.cK(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11791a = this;
                    this.b = sendNotifyInfo;
                }
            });
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, cE, false, 5427);
        if (c.f1422a) {
            return (View) c.b;
        }
        a("start_init_view");
        View initView = super.initView(layoutInflater, viewGroup, bundle);
        if (initView == null) {
            this.dw = false;
        }
        a("end_init_view");
        return initView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, cE, false, 5428).f1422a) {
            return;
        }
        super.onAttach(context);
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.x()) {
            FragmentActivity activity = getActivity();
            if (activity instanceof NewPageActivity) {
                ((NewPageActivity) activity).s(new NewPageActivity.a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.y
                    private final MallChatFragment b;

                    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity.a
                    public int a(ForwardProps forwardProps) {
                        return this.b.dk(forwardProps);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
        }
        this.dr = TimeStamp.getRealLocalTimeV2();
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, cE, false, 5426).f1422a) {
            return;
        }
        a("start_on_create");
        super.onCreate(bundle);
        this.trackMallId = this.mMallId;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Z0", "0");
        this.ds = TimeStamp.getRealLocalTimeV2();
        a("end_on_create");
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 5452).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.G, ad.f11691a);
        super.onDestroy();
        com.xunmeng.pinduoduo.chat.foundation.a.a().g();
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.du, ae.f11692a);
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 5436).f1422a) {
            return;
        }
        super.onResume();
        if (!this.dp) {
            ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "MallChatFragment#onResume", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.au

                /* renamed from: a  reason: collision with root package name */
                private final MallChatFragment f11707a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11707a.dh();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11707a = this;
                }
            }, 200L);
        }
        this.dp = false;
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        List list;
        if (com.android.efix.d.c(new Object[0], this, cE, false, 5451).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_last_message_5960", true) && (list = (List) m.b.a(getActivity()).g(aa.f11688a).g(ab.f11689a).g(ac.f11690a).b()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Message message = (Message) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1);
            if (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.c(message.getLstMessage()) && message.getStatus() == 1 && message.getLstMessage().getType() == 0 && message.getLstMessage().getSub_type() == -1) {
                long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(message.getLstMessage().getTs());
                if (b > this.ds / 1000) {
                    this.waitDuration = String.valueOf((TimeStamp.getRealLocalTimeV2() / 1000) - b);
                }
            }
        }
        super.onStop();
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, cE, false, 5444).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        if (bt()) {
            return;
        }
        if (isAdded()) {
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 16, 1);
        }
        dF();
        this.H.m(this.f, this, this, getActivity());
        if (bu()) {
            com.xunmeng.pinduoduo.chat.biz.mallPromotion.c cVar = new com.xunmeng.pinduoduo.chat.biz.mallPromotion.c((ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f090ed4), this.mMallId);
            this.du = cVar;
            cVar.b(this.H);
            MallHeaderInfoService mallHeaderInfoService = new MallHeaderInfoService();
            if (bu()) {
                mallHeaderInfoService.a(this.mMallId, this, this.du);
            }
        }
        if (dI()) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a((LinearLayout) view.findViewById(R.id.pdd_res_0x7f09167e), k.f11777a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String dA(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r0 = "UTF-8"
            java.lang.String r1 = "#"
            java.lang.String r2 = "0"
            java.lang.String r3 = "decrypt chat mid error, chat_mid: "
            java.lang.String r4 = "MallChatFragment"
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r7 = 0
            r6[r7] = r14
            com.android.efix.a r8 = com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment.cE
            r9 = 5431(0x1537, float:7.61E-42)
            com.android.efix.e r6 = com.android.efix.d.c(r6, r13, r8, r7, r9)
            boolean r8 = r6.f1422a
            if (r8 == 0) goto L21
            java.lang.Object r14 = r6.b
            java.lang.String r14 = (java.lang.String) r14
            return r14
        L21:
            r6 = 0
            byte[] r8 = com.xunmeng.pinduoduo.basekit.commonutil.a.b(r14)     // Catch: java.lang.Exception -> L99
            if (r8 == 0) goto L5d
            int r9 = r8.length     // Catch: java.lang.Exception -> L99
            if (r9 <= 0) goto L5d
            r9 = 16
            boolean r10 = com.xunmeng.pinduoduo.basekit.common.NewAppConfig.c()     // Catch: java.lang.Exception -> L99
            if (r10 == 0) goto L34
            r9 = 1
        L34:
            com.xunmeng.pinduoduo.secure_interface.c r10 = com.xunmeng.pinduoduo.secure_interface.d.a()     // Catch: java.lang.Exception -> L99
            java.lang.String r10 = r10.y(r7)     // Catch: java.lang.Exception -> L99
            com.xunmeng.pinduoduo.secure_interface.c r11 = com.xunmeng.pinduoduo.secure_interface.d.a()     // Catch: java.lang.Exception -> L99
            com.xunmeng.pinduoduo.secure_interface.c r12 = com.xunmeng.pinduoduo.secure_interface.d.a()     // Catch: java.lang.Exception -> L99
            java.lang.String r9 = r12.y(r9)     // Catch: java.lang.Exception -> L99
            java.nio.charset.Charset r12 = java.nio.charset.Charset.forName(r0)     // Catch: java.lang.Exception -> L99
            byte[] r9 = r9.getBytes(r12)     // Catch: java.lang.Exception -> L99
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)     // Catch: java.lang.Exception -> L99
            byte[] r0 = r10.getBytes(r0)     // Catch: java.lang.Exception -> L99
            byte[] r0 = r11.s(r8, r9, r0)     // Catch: java.lang.Exception -> L99
            goto L5e
        L5d:
            r0 = r6
        L5e:
            if (r0 == 0) goto L97
            int r8 = r0.length     // Catch: java.lang.Exception -> L99
            if (r8 <= 0) goto L97
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Exception -> L99
            r8.<init>(r0)     // Catch: java.lang.Exception -> L99
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L99
            if (r0 != 0) goto L97
            boolean r0 = r8.contains(r1)     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L97
            java.lang.String[] r0 = r8.split(r1)     // Catch: java.lang.Exception -> L99
            int r1 = r0.length     // Catch: java.lang.Exception -> L99
            if (r1 <= 0) goto L86
            r1 = r0[r7]     // Catch: java.lang.Exception -> L99
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L99
            if (r1 != 0) goto L86
            r1 = r0[r7]     // Catch: java.lang.Exception -> L99
            goto L87
        L86:
            r1 = r6
        L87:
            int r7 = r0.length     // Catch: java.lang.Exception -> L95
            if (r7 <= r5) goto Lb5
            r7 = r0[r5]     // Catch: java.lang.Exception -> L95
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L95
            if (r7 != 0) goto Lb5
            r0 = r0[r5]     // Catch: java.lang.Exception -> L95
            goto Lb6
        L95:
            r0 = move-exception
            goto L9b
        L97:
            r0 = r6
            goto Lb7
        L99:
            r0 = move-exception
            r1 = r6
        L9b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r14)
            java.lang.String r7 = ", error: "
            r5.append(r7)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            com.tencent.mars.xlog.PLog.logE(r4, r0, r2)
        Lb5:
            r0 = r6
        Lb6:
            r6 = r1
        Lb7:
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            if (r1 == 0) goto Ld2
            r13.dB(r14)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            com.tencent.mars.xlog.PLog.logE(r4, r1, r2)
        Ld2:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto Le5
            java.lang.String r1 = com.aimi.android.common.auth.b.g()
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto Le5
            r13.dC(r14)
        Le5:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment.dA(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void dE(com.xunmeng.pinduoduo.basekit.message.Message0 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "0"
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r6
            com.android.efix.a r3 = com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment.cE
            r4 = 5443(0x1543, float:7.627E-42)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r5, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L15
            return
        L15:
            r1 = 0
            org.json.JSONObject r2 = r6.payload     // Catch: java.lang.Exception -> L34
            java.lang.String r3 = "content"
            java.lang.String r2 = r2.optString(r3)     // Catch: java.lang.Exception -> L34
            org.json.JSONObject r6 = r6.payload     // Catch: java.lang.Exception -> L32
            java.lang.String r3 = "goods"
            java.lang.Object r6 = r6.get(r3)     // Catch: java.lang.Exception -> L32
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L32
            java.lang.Class<com.xunmeng.pinduoduo.deprecated.chat.entity.ChatGoodsSendMessageModelV2> r3 = com.xunmeng.pinduoduo.deprecated.chat.entity.ChatGoodsSendMessageModelV2.class
            java.lang.Object r6 = com.xunmeng.pinduoduo.chat.api.foundation.f.a(r6, r3)     // Catch: java.lang.Exception -> L32
            com.xunmeng.pinduoduo.deprecated.chat.entity.ChatGoodsSendMessageModelV2 r6 = (com.xunmeng.pinduoduo.deprecated.chat.entity.ChatGoodsSendMessageModelV2) r6     // Catch: java.lang.Exception -> L32
            r1 = r6
            goto L50
        L32:
            r6 = move-exception
            goto L36
        L34:
            r6 = move-exception
            r2 = r1
        L36:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "format goods model error: "
            r3.append(r4)
            java.lang.String r6 = android.util.Log.getStackTraceString(r6)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            java.lang.String r3 = "MallChatFragment"
            com.tencent.mars.xlog.PLog.logE(r3, r6, r0)
        L50:
            if (r1 != 0) goto L6a
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 != 0) goto L62
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h r6 = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps r1 = r5.C
            r6.<init>(r1)
            r6.d(r2)
        L62:
            java.lang.String r6 = ""
            java.lang.String r1 = "\u0005\u00072Zw"
            com.tencent.mars.xlog.PLog.logI(r6, r1, r0)
            goto L9d
        L6a:
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps r6 = r5.C
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r6 = com.xunmeng.pinduoduo.chat.api.foundation.m.b.a(r6)
            com.xunmeng.pinduoduo.arch.foundation.a.c r0 = com.xunmeng.pinduoduo.chat.mall.mall.j.f11776a
            com.xunmeng.pinduoduo.chat.api.foundation.m$a r6 = r6.g(r0)
            java.lang.Object r6 = r6.b()
            java.lang.String r6 = (java.lang.String) r6
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            java.lang.String r1 = r1.goods_id
            java.lang.String r3 = "goodsId"
            r0.addProperty(r3, r1)
            java.lang.String r1 = com.xunmeng.pinduoduo.chat.api.service.mallchat.MallSendMessageBean.a.e
            java.lang.String r3 = r5.mMallId
            com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment$2 r4 = new com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment$2
            r4.<init>()
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a.d(r6, r1, r3, r0, r4)
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 != 0) goto L9d
            r5.dD(r2)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.mall.mall.MallChatFragment.dE(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    private void dH(Conversation conversation, MallUserInfo mallUserInfo, ChatMallInfo chatMallInfo, String str) {
        if (!com.android.efix.d.c(new Object[]{conversation, mallUserInfo, chatMallInfo, str}, this, cE, false, 5455).f1422a && conversation != null && mallUserInfo != null) {
            try {
                ChatLegoFloatLayerFragment chatLegoFloatLayerFragment = new ChatLegoFloatLayerFragment();
                Bundle bundle = new Bundle();
                bundle.putString("name", "mall-service-profile");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("avatar", mallUserInfo.getAvatar());
                jsonObject.addProperty("service_name", mallUserInfo.getNickname());
                jsonObject.addProperty("logo", conversation.getLogo());
                jsonObject.addProperty("store_name", conversation.getNickName());
                jsonObject.addProperty("store_url", str);
                if (chatMallInfo != null) {
                    String str2 = (String) m.b.a(chatMallInfo).g(af.f11693a).g(ag.f11694a).b();
                    if (str2 != null) {
                        jsonObject.addProperty("store_tag", str2);
                    }
                    jsonObject.addProperty("mall_type", Integer.valueOf(chatMallInfo.getMallShowType()));
                    jsonObject.addProperty("button_text", chatMallInfo.getEntranceName());
                }
                bundle.putString("userInfo", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("mall_id", this.mMallId);
                jsonObject2.addProperty("conv_uid", mallUserInfo.getUserId());
                jsonObject2.addProperty(BaseFragment.EXTRA_KEY_SCENE, "own_mall");
                jsonObject2.addProperty("list_id", mallUserInfo.getUserId() + "_" + this.mMallId + "_" + TimeStamp.getRealLocalTimeV2());
                jsonObject2.addProperty("offset", (Number) 0);
                bundle.putString("params", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2));
                bundle.putString("hide_navigation_bar", "true");
                bundle.putString("hide_close", "true");
                bundle.putInt("height", (ScreenUtil.px2dip(ScreenUtil.getScreenHeight()) * 715) / 812);
                chatLegoFloatLayerFragment.setArguments(bundle);
                chatLegoFloatLayerFragment.o(getContext(), getFragmentManager(), "mall-service-profile");
            } catch (Exception e) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000730r", "0", Log.getStackTraceString(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject dc(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cK(ChatGoodsInfo.SendNotifyInfo sendNotifyInfo) {
        if (sendNotifyInfo != null && this.G != null) {
            if (com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().k("mall_chat", getPageId()) || com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().k("chat", getPageId()) || com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().k("mall_chat_float_layer", getPageId())) {
                this.G.f(sendNotifyInfo.goodsId, sendNotifyInfo.goodsPageFrom);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cL() {
        this.k.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ MallUserInfo cM(Message message, MallUserInfoViewModel mallUserInfoViewModel) {
        return mallUserInfoViewModel.c(this.mMallId, message.getLstMessage().getFrom().getCs_uid());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cQ(String str) {
        new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.C).d(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cV(JsonObject jsonObject, List list, boolean z) {
        com.google.gson.g gVar = new com.google.gson.g();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            AddressEntity addressEntity = (AddressEntity) V.next();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("address_id", addressEntity.getAddress_id());
            jsonObject2.addProperty("province_id", addressEntity.getProvince_id());
            jsonObject2.addProperty("city_id", addressEntity.getCity_id());
            jsonObject2.addProperty("district_id", addressEntity.getDistrict_id());
            jsonObject2.addProperty("is_default", addressEntity.getIs_default());
            jsonObject2.addProperty("is_default", addressEntity.getIs_default());
            jsonObject2.addProperty("is_top", Integer.valueOf(addressEntity.getIs_top()));
            jsonObject2.addProperty("address_snapshot_id", addressEntity.getAddressSnapshotId());
            gVar.d(jsonObject2);
        }
        jsonObject.add("address_list", gVar);
        jsonObject.addProperty("is_login", Boolean.valueOf(com.aimi.android.common.auth.b.K()));
        com.xunmeng.pinduoduo.chat.foundation.a.a().e(jsonObject, new a.InterfaceC0534a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.ah
            private final MallChatFragment b;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.InterfaceC0534a
            public void a(JsonObject jsonObject3) {
                this.b.cW(jsonObject3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cW(JsonObject jsonObject) {
        try {
            if (isAdded() && this.rootView != null && !this.z.hasDraft()) {
                String str = (String) m.b.a(jsonObject).g(ai.f11695a).g(ak.f11697a).c(com.pushsdk.a.d);
                String str2 = (String) m.b.a(jsonObject).g(al.f11698a).g(am.f11699a).c(com.pushsdk.a.d);
                String str3 = (String) m.b.a(jsonObject).g(an.f11700a).g(ao.f11701a).c(com.pushsdk.a.d);
                JsonObject jsonObject2 = (JsonObject) m.b.a(jsonObject).g(ap.f11702a).g(aq.f11703a).g(ar.f11704a).b();
                String str4 = (String) m.b.a(jsonObject2).g(as.f11705a).g(at.f11706a).c(com.pushsdk.a.d);
                String str5 = (String) m.b.a(jsonObject2).g(av.f11708a).g(aw.f11709a).c(com.pushsdk.a.d);
                JsonObject jsonObject3 = (JsonObject) m.b.a(jsonObject).g(ax.f11710a).g(ay.f11711a).g(az.f11712a).g(ba.f11714a).b();
                if (jsonObject3 != null && jsonObject3.entrySet().size() > 0) {
                    FrameLayout frameLayout = (FrameLayout) this.rootView;
                    JsonObject jsonObject4 = new JsonObject();
                    jsonObject4.add("apiData", (JsonElement) m.b.a(jsonObject).g(bb.f11715a).b());
                    JsonObject jsonObject5 = new JsonObject();
                    jsonObject5.addProperty("referPage", this.I);
                    jsonObject5.addProperty("mallId", this.mMallId);
                    jsonObject5.addProperty("conv_uid", this.mMallId);
                    jsonObject5.addProperty("chat_type_id", (Number) 1);
                    jsonObject4.add("userInfo", jsonObject5);
                    if (!TextUtils.isEmpty(str4)) {
                        com.xunmeng.pinduoduo.chat.foundation.a.a().f(str, frameLayout, str4, jsonObject4, this.C, str5);
                    }
                }
            }
            PLog.logI("MallChatFragment", "misc-bubble response: " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), "0");
        } catch (Exception e) {
            PLog.e("MallChatFragment", "misc-bubble response parse error, ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dh() {
        ChatGoodsInfo.SendNotifyInfo sendNotifyInfo;
        if (this.e == null) {
            sendNotifyInfo = null;
        } else {
            sendNotifyInfo = new ChatGoodsInfo.SendNotifyInfo(this.e.getGoods_id(), com.xunmeng.pinduoduo.basekit.commonutil.b.a(this.e.goodsPageFrom));
        }
        ak(Event.obtain("trigger_update_promotion", sendNotifyInfo));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel cJ(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallUserInfoViewModel cN(FragmentActivity fragmentActivity) {
        return (MallUserInfoViewModel) ViewModelProviders.of(fragmentActivity).get(MallUserInfoViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel cO(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Collection dj(Set set) {
        return set;
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    public boolean co(Message message) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bz() {
    }

    public boolean cI() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    public void cn(JSONObject jSONObject, int i, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
        }
    }
}
