package com.xunmeng.pinduoduo.chat.mall.mall.component;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.LegoBuiltInM2TemplateEnum;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.mall.mall.component.aa;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class StoreActiveStatusTitleComponent extends AbsUIComponent<MsgPageProps> {
    private Context context;
    private aa.a eventListener;
    private LegoView mLegoView;
    private MsgPageProps mProps;
    private View parentView;

    private void createLegoView(ViewGroup viewGroup, MallOnlineInfo mallOnlineInfo, String str) {
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        viewGroup.removeAllViews();
        viewGroup.addView(linearLayout);
        if (str == null) {
            return;
        }
        LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(linearLayout.getContext(), ILegoModuleService.Biz.CHAT, "StoreActiveStatusTitleComponent");
        this.mLegoView = c;
        linearLayout.addView(c, new FrameLayout.LayoutParams(-1, -2));
        this.mLegoView.y(com.pushsdk.a.e, ai.b);
        com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
        nVar.i(false);
        if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
            this.mLegoView.setConfig(nVar);
        } else {
            this.mLegoView.getLegoContext().bt(nVar);
        }
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("online_status_description", mallOnlineInfo.showText);
            jsonObject.addProperty("mall_id", mallOnlineInfo.convUid);
            jsonObject.addProperty("timestamp", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(mallOnlineInfo.timeStamp)));
            jsonObject.addProperty("update_time", Long.valueOf(System.currentTimeMillis()));
            this.mLegoView.j(str);
            this.mLegoView.l(jsonObject);
        } catch (Exception e) {
            PLog.logE("StoreActiveStatusTitleComponent", "createLegoView " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentCreate$0$StoreActiveStatusTitleComponent(MallOnlineInfo mallOnlineInfo) {
        if (mallOnlineInfo != null && !TextUtils.isEmpty(mallOnlineInfo.showText)) {
            updateActiveStatus(mallOnlineInfo);
        }
    }

    public void updateActiveStatus(MallOnlineInfo mallOnlineInfo) {
        createLegoView((ViewGroup) this.parentView, mallOnlineInfo, com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e.c(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_pure_mall_online_status));
        EventTrackSafetyUtils.with(this.context).pageElSn(5977380).append(PayChannel.IconContentVO.TYPE_TEXT, mallOnlineInfo.showText).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.mUIView = view;
        this.context = context;
        this.mProps = msgPageProps;
        this.parentView = view;
        this.eventListener = new aa.a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.component.ag
            private final StoreActiveStatusTitleComponent b;

            @Override // com.xunmeng.pinduoduo.chat.mall.mall.component.aa.a
            public void a(MallOnlineInfo mallOnlineInfo) {
                this.b.lambda$onComponentCreate$0$StoreActiveStatusTitleComponent(mallOnlineInfo);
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
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.mLegoView, ah.f11732a);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentPause() {
        super.onComponentPause();
        aa.a().f(this.mProps.mallExtInfo.mallId);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentResume() {
        super.onComponentResume();
        aa.a().d(this.mProps.mallExtInfo.mallId);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "StoreActiveStatusTitleComponent";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object lambda$createLegoView$1$StoreActiveStatusTitleComponent(List list, Context context) throws Exception {
        return null;
    }
}
