package com.xunmeng.pinduoduo.chat.logistics.header;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.b;
import com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.utils.j;
import com.xunmeng.pinduoduo.chat.logistics.LogisticsChatProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.al;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent;
import com.xunmeng.pinduoduo.chat.newChat.logistics.LogisticsMsgPageProps;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LogicPageBannerComponent extends AbsPageBannerComponent {
    private static String TAG = "LogicPageBannerComponent";
    private ImageView ivGoods;
    private View mCardView;
    private TextView tvBtn;
    private TextView tvLatestStatus;
    private TextView tvTag;
    private TextView tvTitle;

    private void setData(LogisticsChatProps logisticsChatProps) {
        int i;
        GlideUtils.with(this.ivGoods.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(logisticsChatProps.thumbUrl).build().into(this.ivGoods);
        l.O(this.tvTitle, logisticsChatProps.trackStatus);
        TextView textView = this.tvTag;
        if (logisticsChatProps.consultationType == 2) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        TextView textView2 = this.tvLatestStatus;
        l.O(textView2, logisticsChatProps.logisticsCsName + ": " + logisticsChatProps.lastTrack);
        this.tvBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.header.a

            /* renamed from: a  reason: collision with root package name */
            private final LogicPageBannerComponent f11420a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f11420a.lambda$setData$0$LogicPageBannerComponent(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11420a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent
    public int getHeight() {
        return ScreenUtil.dip2px(72.0f);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent
    protected void onDownEnd() {
        dispatchSingleEvent(Event.obtain("msg_head_banner_trigger_content", new al(true, "收起", j.a("#9C9C9C"), getProps().uid)));
        NewEventTrackerUtils.with(getContext()).pageElSn(4634409).click().track();
        NewEventTrackerUtils.with(getContext()).pageElSn(4634409).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent
    protected void onUpEnd() {
        dispatchSingleEvent(Event.obtain("msg_head_banner_trigger_content", new al(false, "查看正在咨询的订单", j.a("#9C9C9C"), getProps().uid)));
        dispatchSingleEvent(Event.obtain("msg_head_banner_up_ani_end", null));
        NewEventTrackerUtils.with(getContext()).pageElSn(4634409).click().track();
    }

    public void renderData(LogisticsChatProps logisticsChatProps) {
        if (logisticsChatProps != null && !TextUtils.isEmpty(logisticsChatProps.thumbUrl) && !TextUtils.isEmpty(logisticsChatProps.logisticsCsName) && !TextUtils.isEmpty(logisticsChatProps.lastTrack) && !TextUtils.isEmpty(logisticsChatProps.trackStatus)) {
            dispatchSingleEvent(Event.obtain("msg_head_banner_trigger_content", new al(true, "收起", j.a("#9C9C9C"), getProps().uid)));
            setData(logisticsChatProps);
            tryShowBanner(false);
            return;
        }
        l.T(this.mCardView, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$setData$0$LogicPageBannerComponent(View view) {
        LogisticsMsgPageProps logisticsMsgPageProps = (LogisticsMsgPageProps) getProps();
        Bundle bundle = new Bundle();
        bundle.putString("name", "logistics-order-list-page");
        bundle.putString("hide_navigation_bar", "true");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("size", (Number) 20);
        jsonObject.addProperty("offset", (Number) 0);
        bundle.putString("params", f.e(jsonObject));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("order_sn", logisticsMsgPageProps.orderSn);
        jsonObject2.addProperty("logistics_id", logisticsMsgPageProps.logisticsId);
        jsonObject2.addProperty("session_status", Integer.valueOf(logisticsMsgPageProps.sessionStatus));
        bundle.putString("userInfo", f.e(jsonObject2));
        b bVar = new b(getContext(), bundle);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ChatLegoFloatLayerDialog");
        bVar.c(logisticsMsgPageProps.getClickActionContext());
        bVar.f();
        NewEventTrackerUtils.with(getContext()).pageElSn(4634410).click().track();
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent, com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, msgPageProps);
        View findViewById = l.N(context, R.layout.pdd_res_0x7f0c0135, (ViewGroup) view).findViewById(R.id.pdd_res_0x7f09049f);
        this.mCardView = findViewById;
        this.tvTitle = (TextView) findViewById.findViewById(R.id.tv_title);
        this.tvTag = (TextView) this.mCardView.findViewById(R.id.tv_tag);
        this.tvLatestStatus = (TextView) this.mCardView.findViewById(R.id.pdd_res_0x7f091b56);
        this.tvBtn = (TextView) this.mCardView.findViewById(R.id.pdd_res_0x7f091772);
        this.ivGoods = (ImageView) this.mCardView.findViewById(R.id.pdd_res_0x7f09138e);
        v.d(this.tvBtn, 0, 0, ScreenUtil.dip2px(4.0f), 1, h.a("#9c9c9c"), 0);
        this.mUIView = this.mCardView;
        renderData(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent
    public void onDownStart() {
        super.onDownStart();
        dispatchSingleEvent(Event.obtain("msg_head_banner_down_ani_start", null));
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent
    protected boolean cacheEnable() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.AbsPageBannerComponent
    public View getBannerView() {
        return this.mUIView;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return TAG;
    }
}
