package com.xunmeng.pinduoduo.chat.mall.mall.component;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.LegoBuiltInM2TemplateEnum;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.mall.mall.MallHeaderInfoService;
import com.xunmeng.pinduoduo.chat.mall.mall.component.aa;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallStatusTitleGlobalComponent extends AbsUIComponent<MsgPageProps> {
    private Context context;
    private aa.a eventListener;
    private LegoView mLegoView;
    protected MsgPageProps mProps;
    private MallOnlineInfo onlineInfo;
    protected View parentView;
    private com.google.gson.g tagInfoList;
    private boolean showStatus = true;
    private boolean resume = true;

    private void createLegoView(ViewGroup viewGroup, MallOnlineInfo mallOnlineInfo, String str) {
        String str2;
        String str3;
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        viewGroup.removeAllViews();
        viewGroup.addView(linearLayout);
        if (str == null) {
            return;
        }
        LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(linearLayout.getContext(), ILegoModuleService.Biz.CHAT, "MallStatusTitleGlobal");
        this.mLegoView = c;
        linearLayout.addView(c, new FrameLayout.LayoutParams(-1, -2));
        this.mLegoView.y(3001, new com.xunmeng.pinduoduo.lego.v8.g.a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.component.af
            private final MallStatusTitleGlobalComponent b;

            @Override // com.xunmeng.pinduoduo.lego.v8.g.a
            public Object a(List list, Context context) {
                return this.b.lambda$createLegoView$1$MallStatusTitleGlobalComponent(list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
        boolean z = false;
        nVar.i(false);
        if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
            this.mLegoView.setConfig(nVar);
        } else {
            this.mLegoView.getLegoContext().bt(nVar);
        }
        try {
            JsonObject jsonObject = new JsonObject();
            if (mallOnlineInfo == null) {
                str2 = com.pushsdk.a.d;
            } else {
                str2 = mallOnlineInfo.showText;
            }
            jsonObject.addProperty("online_status_description", str2);
            com.google.gson.g gVar = this.tagInfoList;
            if (gVar != null) {
                jsonObject.add("tag_info", gVar);
            }
            if (!this.showStatus) {
                z = true;
            }
            jsonObject.addProperty("show_arrow", Boolean.valueOf(z));
            jsonObject.addProperty("mall_id", this.mProps.mallExtInfo.mallId);
            if (mallOnlineInfo == null) {
                str3 = "0";
            } else {
                str3 = mallOnlineInfo.timeStamp;
            }
            jsonObject.addProperty("timestamp", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(str3)));
            jsonObject.addProperty("update_time", Long.valueOf(System.currentTimeMillis()));
            jsonObject.addProperty("screen_width", Integer.valueOf(ScreenUtil.getDisplayWidth()));
            jsonObject.addProperty("max_width", Integer.valueOf(ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(130.0f)));
            jsonObject.addProperty("left_width", Integer.valueOf(ScreenUtil.dip2px(30.0f)));
            this.mLegoView.j(str);
            this.mLegoView.l(jsonObject);
        } catch (Exception e) {
            PLog.logE("MallStatusTitleGlobal", "createLegoView " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    private void handleUpdateActiveStatus(Event event) {
        if (event.object == 0) {
            return;
        }
        com.google.gson.g tagInfoList = ((MallHeaderInfoService.MallInfoDetailResponse) event.object).getTagInfoList();
        if (tagInfoList.f() == 0) {
            return;
        }
        this.tagInfoList = tagInfoList;
        updateActiveStatus();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("enter_page_update_mall_tag_info_refresh", event.name)) {
            handleUpdateActiveStatus(event);
            Log.d("MallStatusTitleGlobal", "handleBroadcastEvent: update event");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_head_to_show_or_hide_top_tag", event.name)) {
            this.showStatus = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object);
            updateActiveStatus();
            Log.d("MallStatusTitleGlobal", "handleSingleEvent: update event");
            return true;
        }
        return super.handleSingleEvent(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object lambda$createLegoView$1$MallStatusTitleGlobalComponent(List list, Context context) throws Exception {
        return Boolean.valueOf(dispatchSingleEvent(Event.obtain("enter_page_update_mall_tag_click_to_show", null)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentCreate$0$MallStatusTitleGlobalComponent(MallOnlineInfo mallOnlineInfo) {
        if (mallOnlineInfo != null && !TextUtils.isEmpty(mallOnlineInfo.showText)) {
            if (this.onlineInfo != null && com.xunmeng.pinduoduo.chat.foundation.utils.z.E() && TextUtils.equals(mallOnlineInfo.showText, this.onlineInfo.showText)) {
                return;
            }
            if (com.xunmeng.pinduoduo.chat.foundation.utils.z.D() && !this.resume) {
                return;
            }
            this.onlineInfo = mallOnlineInfo;
            updateActiveStatus();
            Log.d("MallStatusTitleGlobal", "onComponentCreate: update event listener");
        }
    }

    public void updateActiveStatus() {
        String str;
        if (this.onlineInfo == null && this.tagInfoList == null) {
            return;
        }
        createLegoView((ViewGroup) this.parentView, this.onlineInfo, com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e.c(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_pure_mall_online_status_global));
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.context).pageElSn(5977380);
        MallOnlineInfo mallOnlineInfo = this.onlineInfo;
        if (mallOnlineInfo == null) {
            str = com.pushsdk.a.d;
        } else {
            str = mallOnlineInfo.showText;
        }
        pageElSn.append(PayChannel.IconContentVO.TYPE_TEXT, str).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.mUIView = view;
        this.context = context;
        this.mProps = msgPageProps;
        this.parentView = view;
        this.eventListener = new aa.a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.component.ad
            private final MallStatusTitleGlobalComponent b;

            @Override // com.xunmeng.pinduoduo.chat.mall.mall.component.aa.a
            public void a(MallOnlineInfo mallOnlineInfo) {
                this.b.lambda$onComponentCreate$0$MallStatusTitleGlobalComponent(mallOnlineInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        aa.a().g(this.mProps.mallExtInfo.mallId, this.eventListener);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        if (this.eventListener != null) {
            aa.a().h(this.mProps.mallExtInfo.mallId, this.eventListener);
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.mLegoView, ae.f11731a);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentPause() {
        super.onComponentPause();
        this.resume = false;
        aa.a().f(this.mProps.mallExtInfo.mallId);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentResume() {
        super.onComponentResume();
        this.resume = true;
        aa.a().d(this.mProps.mallExtInfo.mallId);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "MallStatusTitleGlobal";
    }
}
