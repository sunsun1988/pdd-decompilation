package com.xunmeng.pinduoduo.chat.logistics;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.chatBiz.logistics.entity.LogisticsServiceInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.logistics.header.LogicPageBannerComponent;
import com.xunmeng.pinduoduo.chat.logistics.queue.QueueStatusComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.HeaderBean;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.RichTextBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s;
import com.xunmeng.pinduoduo.chat.newChat.logistics.LogisticsMsgPageProps;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ServiceCountDownEntity;
import com.xunmeng.pinduoduo.deprecated.chat.entity.TopAction;
import com.xunmeng.pinduoduo.deprecated.chat.response.UiLayoutResponse;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LogisticsNewChatFragment extends BaseChatFragment implements com.xunmeng.pinduoduo.chat.api.c.b, a {
    private LogisticsChatProps o;
    private LogicPageBannerComponent p;
    @EventTrackInfo(key = "page_name", value = "new_logistics_customer_service")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "89152")
    private String pageSn;
    private QueueStatusComponent q;
    private b r;

    @Override // com.xunmeng.pinduoduo.chat.api.c.b
    public boolean a(GlobalEntity globalEntity) {
        if (globalEntity != null) {
            if (globalEntity.getType() != 10 && globalEntity.getType() != 6) {
                return !TextUtils.equals(globalEntity.getUid(), "8");
            }
            return false;
        }
        return true;
    }

    private MsgPageProps s(String str) {
        LogisticsMsgPageProps logisticsMsgPageProps = new LogisticsMsgPageProps();
        String i = i();
        String selfUserId = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(i).f().getSelfUserId(i);
        logisticsMsgPageProps.uid = str;
        logisticsMsgPageProps.selfUserId = selfUserId;
        logisticsMsgPageProps.identifier = i;
        logisticsMsgPageProps.fragment = this;
        logisticsMsgPageProps.iBizPlugin = t();
        logisticsMsgPageProps.userInfo = new MsgPageProps.UserInfo();
        logisticsMsgPageProps.userInfo.uid = str;
        logisticsMsgPageProps.userInfo.nickname = "物流客服";
        logisticsMsgPageProps.userInfo.avatar = com.pushsdk.a.d;
        return logisticsMsgPageProps;
    }

    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p t() {
        return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p() { // from class: com.xunmeng.pinduoduo.chat.logistics.LogisticsNewChatFragment.1
            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o b() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o() { // from class: com.xunmeng.pinduoduo.chat.logistics.LogisticsNewChatFragment.1.1
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent c() {
                        LogisticsNewChatFragment.this.q = new QueueStatusComponent();
                        return LogisticsNewChatFragment.this.q;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent b() {
                        return null;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public boolean d() {
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public HeaderBean.RightBean e() {
                        return null;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public r c() {
                return new r() { // from class: com.xunmeng.pinduoduo.chat.logistics.LogisticsNewChatFragment.1.2
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a e(int i) {
                        if (i == 6) {
                            return new RichTextBinder();
                        }
                        return super.e(i);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public int[] b() {
                        return new int[]{0, 1, 6, 8, 9, 18, 19, 31, 38, 43, 48, 52, 64, 69};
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

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean g() {
                        return true;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean h() {
                        return false;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public q d() {
                return new q() { // from class: com.xunmeng.pinduoduo.chat.logistics.LogisticsNewChatFragment.1.3
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public List<Integer> c() {
                        return Collections.singletonList(1);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public List<ImageAction> b() {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new ImageAction.Builder().logoRes("\ue862").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_order)).type(1).build());
                        NewEventTrackerUtils.with(LogisticsNewChatFragment.this.getContext()).pageElSn(4643565).impr().track();
                        arrayList.add(new ImageAction.Builder().logoRes("\ue865").logoResSize(20).name(ImString.getString((int) R.string.app_chat_action_gallery)).type(2).build());
                        arrayList.add(new ImageAction.Builder().logoRes("\ue85e").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_capture)).type(3).build());
                        return arrayList;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public String d() {
                        return "chat.gif_mall";
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public boolean e() {
                        return true;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public s e() {
                return new s() { // from class: com.xunmeng.pinduoduo.chat.logistics.LogisticsNewChatFragment.1.4
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public AbsUIComponent c() {
                        LogisticsNewChatFragment.this.p = new LogicPageBannerComponent();
                        return LogisticsNewChatFragment.this.p;
                    }
                };
            }
        };
    }

    private ServiceCountDownEntity u(int i) {
        ServiceCountDownEntity serviceCountDownEntity = new ServiceCountDownEntity();
        LogisticsChatProps logisticsChatProps = this.o;
        if (logisticsChatProps != null && i == 3) {
            serviceCountDownEntity.setAvatarUrl(logisticsChatProps.logisticsAvatar);
            serviceCountDownEntity.setPreText("当前人工客服繁忙，正在排队中...");
            serviceCountDownEntity.setPopCountDown(1);
        } else {
            serviceCountDownEntity.setPopCountDown(0);
        }
        return serviceCountDownEntity;
    }

    @Override // com.xunmeng.pinduoduo.chat.logistics.a
    public void c(LogisticsChatProps logisticsChatProps) {
        if (logisticsChatProps != null) {
            this.o = logisticsChatProps;
            b bVar = this.r;
            if (bVar != null) {
                bVar.h(logisticsChatProps);
            }
            if (y() != null && ((LogisticsMsgPageProps) y()).userInfo != null) {
                LogisticsMsgPageProps logisticsMsgPageProps = (LogisticsMsgPageProps) y();
                logisticsMsgPageProps.logisticsId = logisticsChatProps.logisticsId;
                logisticsMsgPageProps.goodsName = logisticsChatProps.goodsName;
                logisticsMsgPageProps.thumbUrl = logisticsChatProps.thumbUrl;
                logisticsMsgPageProps.trackingNum = logisticsChatProps.trackingNum;
                logisticsMsgPageProps.logisticsCsName = logisticsChatProps.logisticsCsName;
                logisticsMsgPageProps.robotIcon = logisticsChatProps.robotIcon;
                logisticsMsgPageProps.orderSn = logisticsChatProps.orderSn;
                logisticsMsgPageProps.userInfo.avatar = logisticsChatProps.robotIcon;
                logisticsMsgPageProps.sessionStatus = logisticsChatProps.sessionStatus;
            }
            List<TopAction> g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(com.xunmeng.pinduoduo.basekit.util.l.j(logisticsChatProps.bottomButton, LiveChatRichSpan.CONTENT_TYPE_CONTENT), TopAction.class);
            UiLayoutResponse.UI ui = new UiLayoutResponse.UI();
            ui.setBottom_button(g);
            x().dispatchSingleEvent(Event.obtain("input_panel_refresh_top_action_list", ui));
            if (logisticsChatProps.consultationType != 2) {
                x().dispatchSingleEvent(Event.obtain("input_panel_add_image_action", new ImageAction.Builder().logoRes("\ue861").logoResSize(24).name(ImString.getString((int) R.string.app_chat_action_logistic_complain)).type(4).build()));
            }
            LogicPageBannerComponent logicPageBannerComponent = this.p;
            if (logicPageBannerComponent != null) {
                logicPageBannerComponent.renderData(logisticsChatProps);
            }
            e(logisticsChatProps.sessionStatus);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.logistics.a
    public void d(ServiceCountDownEntity serviceCountDownEntity) {
        if (serviceCountDownEntity != null) {
            if (serviceCountDownEntity.getPopCountDown() != 1) {
                QueueStatusComponent queueStatusComponent = this.q;
                if (queueStatusComponent != null) {
                    queueStatusComponent.stop();
                    return;
                }
                return;
            }
            QueueStatusComponent queueStatusComponent2 = this.q;
            if (queueStatusComponent2 != null) {
                queueStatusComponent2.updateStatus(serviceCountDownEntity);
                x().broadcastEvent(Event.obtain("msg_head_banner_trigger_click", true));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.logistics.a
    public void e(int i) {
        if (i == 4) {
            EventTrackSafetyUtils.with(this).pageElSn(4647655).impr().track();
            x().dispatchSingleEvent(Event.obtain("input_panel_add_image_action", new ImageAction.Builder().logoRes("\ue797").logoResSize(30).name(ImString.getString((int) R.string.app_chat_action_logistic_end_session)).type(9).build()));
        } else {
            x().dispatchSingleEvent(Event.obtain("input_panel_remove_image_action", 9));
        }
        if (y() instanceof LogisticsMsgPageProps) {
            ((LogisticsMsgPageProps) y()).sessionStatus = i;
        }
        d(u(i));
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment
    protected MsgPageProps f() {
        return s("8");
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment
    protected boolean h(Event event) {
        char c;
        String str = event.name;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -91112638) {
            if (i == 1169014174 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_flow_card_avatar_click")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "inputpanel_grid_item_event")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1) {
                Message message = (Message) event.object;
                if (this.o != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(y().identifier).getSelfUserId(y().identifier), message.getFrom())) {
                    LogisticsServiceInfo logisticsServiceInfo = new LogisticsServiceInfo(this.o.logisticsAvatar, this.o.serviceStartTime, this.o.serviceEndTime);
                    logisticsServiceInfo.robotAvatar = "https://funimg.pddpic.com/after_sale/2020-12-22/f68c6bf7-5d5d-48a5-8b9b-374a7a25fbae.png";
                    logisticsServiceInfo.robotText = "物流客服：24小时在线";
                    logisticsServiceInfo.desc = "物流客服无法为您解决的问题，您可通过进线物流公司人工客服帮您解决。";
                    com.xunmeng.pinduoduo.chat.chatBiz.a.k.b(this, logisticsServiceInfo);
                    NewEventTrackerUtils.with(getContext()).pageElSn(4634413).click().track();
                }
            }
        } else if ((event.object instanceof Integer) && this.o != null) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object);
            if (b == 4) {
                RouterService.getInstance().go(getContext(), com.xunmeng.pinduoduo.t.a.r(this.o.orderSn, this.o.trackingNum), null);
                EventTrackSafetyUtils.with(this).pageElSn(266341).click().track();
            } else if (b == 9) {
                if (getActivity() != null) {
                    AlertDialogHelper.build(getActivity()).content("确认结束人工服务吗？").confirm("确认结束").onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.p

                        /* renamed from: a  reason: collision with root package name */
                        private final LogisticsNewChatFragment f11428a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f11428a.j(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11428a = this;
                        }
                    }).cancel("取消").showCloseBtn(true).show();
                    EventTrackSafetyUtils.with(this).pageElSn(4647655).click().track();
                }
            } else if (b == 1) {
                Bundle bundle = new Bundle();
                bundle.putString("name", "logistics-order-list-page");
                bundle.putString("hide_navigation_bar", "true");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("size", (Number) 20);
                jsonObject.addProperty("offset", (Number) 0);
                bundle.putString("params", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("order_sn", this.o.orderSn);
                jsonObject2.addProperty("logistics_id", this.o.logisticsId);
                jsonObject2.addProperty("session_status", Integer.valueOf(this.o.sessionStatus));
                bundle.putString("userInfo", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2));
                com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b bVar = new com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b(getContext(), bundle);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerDialog");
                bVar.c(y().getClickActionContext());
                bVar.f();
                NewEventTrackerUtils.with(getContext()).pageElSn(4643565).click().track();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("logistics_id", this.o.logisticsId);
        NetworkWrap.c("/api/artery/session/close_conversation", jsonObject, new NetworkWrap.a<JsonObject>(JsonObject.class) { // from class: com.xunmeng.pinduoduo.chat.logistics.LogisticsNewChatFragment.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
            /* renamed from: f */
            public void a(NetworkWrap.b bVar, JsonObject jsonObject2) {
                if (bVar != null) {
                    PLog.logE("LogisticsNewChatFragment", "close_conversation " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(bVar), "0");
                    return;
                }
                LogisticsNewChatFragment.this.x().dispatchSingleEvent(Event.obtain("input_panel_remove_image_action", 9));
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.logistics.a
    public AbsUIComponent b() {
        return x();
    }

    public String i() {
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(7);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        b bVar = new b(y(), this);
        this.r = bVar;
        bVar.f(getArguments(), getContext());
        x().dispatchSingleEvent(Event.obtain("input_panel_set_hint", ImString.get(R.string.app_chat_identity_robot_edit_hint)));
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a("send_logistics_robot_comment", com.xunmeng.pinduoduo.chat.logistics.a.a.class);
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a("switch_logistics_order", com.xunmeng.pinduoduo.chat.logistics.a.b.class);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        b bVar = this.r;
        if (bVar != null) {
            bVar.d();
        }
    }
}
