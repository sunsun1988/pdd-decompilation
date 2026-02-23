package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.content.res.Resources;
import android.text.Html;
import android.text.TextUtils;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommonCardButton;
import com.xunmeng.pinduoduo.deprecated.chat.entity.LogisticsMessage;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ServiceCountDownEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.FlowLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q {

    /* renamed from: a  reason: collision with root package name */
    public CountDownTextView f14037a;
    public Map<String, Long> b = new HashMap();
    private TextView m;
    private FlowLayout n;
    private RoundedImageView o;
    private ServiceCountDownEntity p;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject h(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void q(ServiceCountDownEntity serviceCountDownEntity) {
        if (serviceCountDownEntity == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, serviceCountDownEntity.getCsName());
        String avatarUrl = serviceCountDownEntity.getAvatarUrl();
        if (!TextUtils.isEmpty(avatarUrl)) {
            GlideUtils.with(this.context).load(avatarUrl).build().into(this.o);
        }
        this.n.removeAllViews();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(serviceCountDownEntity.getBtns()) > 0) {
            this.n.setVisibility(0);
            com.xunmeng.pinduoduo.deprecated.chat.b.a.a(this.context, this.n, this.messageListItem, serviceCountDownEntity.getBtns(), this.eventListener);
        }
        r(serviceCountDownEntity);
    }

    private void r(final ServiceCountDownEntity serviceCountDownEntity) {
        long c;
        Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, this.messageListItem.getMsgId());
        if (l != null && com.xunmeng.pinduoduo.aop_defensor.p.c(l) != 0) {
            c = com.xunmeng.pinduoduo.aop_defensor.p.c(l);
        } else {
            c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) + (serviceCountDownEntity.getRemainTime() * 1000);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, this.messageListItem.getMsgId(), Long.valueOf(c));
        }
        this.f14037a.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.z.1
            @Override // com.xunmeng.pinduoduo.widget.CountDownListener
            public void onFinish() {
                z.this.c(serviceCountDownEntity.getBtns());
                z.this.eventListener.handleEvent(Event.obtain("mall_chat_msg_card_remove_message_item", z.this.messageListItem));
                z.this.f14037a.setCountDownListener(null);
                z.this.b.remove(z.this.messageListItem.getMsgId());
            }

            @Override // com.xunmeng.pinduoduo.widget.CountDownListener
            public void onTick(long j, long j2) {
                z.this.f14037a.setText(Html.fromHtml(z.this.d(serviceCountDownEntity, (int) ((j - j2) / 1000))));
            }
        });
        this.f14037a.stop();
        this.f14037a.start(c, 1000L);
    }

    public void c(List<CommonCardButton> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && (this.messageListItem.getLstMessage() instanceof LogisticsMessage)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                final CommonCardButton commonCardButton = (CommonCardButton) V.next();
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("cancel", m.b.a(commonCardButton.getClickAction()).g(aa.f13990a).g(ab.f13991a).g(ah.f13997a).g(ai.f13998a).b())) {
                    this.eventListener.b(this.messageListItem, commonCardButton.getClickAction());
                    m.b.a(this.p).g(aj.f13999a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, commonCardButton) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.ak

                        /* renamed from: a  reason: collision with root package name */
                        private final z f14000a;
                        private final CommonCardButton b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            this.f14000a.f(this.b, (Integer) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f14000a = this;
                            this.b = commonCardButton;
                        }
                    });
                    return;
                }
            }
        }
    }

    public String d(ServiceCountDownEntity serviceCountDownEntity, int i) {
        StringBuilder sb = new StringBuilder(serviceCountDownEntity.getPreText());
        Resources resources = this.context.getResources();
        sb.append("<b>");
        sb.append(i);
        sb.append("</b>");
        sb.append(ImString.getStringForAop(resources, R.string.app_chat_second));
        sb.append(serviceCountDownEntity.getPostText());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onBind(Message message) {
        if (this.messageListItem == null) {
            return;
        }
        ServiceCountDownEntity serviceCountDownEntity = (ServiceCountDownEntity) this.messageListItem.getInfo(ServiceCountDownEntity.class);
        this.p = serviceCountDownEntity;
        q(serviceCountDownEntity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onCreate() {
        this.m = (TextView) this.view.findViewById(R.id.tv_title);
        this.f14037a = (CountDownTextView) this.view.findViewById(R.id.pdd_res_0x7f0917eb);
        this.o = (RoundedImageView) this.view.findViewById(R.id.pdd_res_0x7f091397);
        FlowLayout flowLayout = (FlowLayout) this.view.findViewById(R.id.pdd_res_0x7f09069e);
        this.n = flowLayout;
        flowLayout.setGravity(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(Integer num) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) > 0) {
            NewEventTrackerUtils.with(this.context).pageElSn(com.xunmeng.pinduoduo.aop_defensor.p.b(num)).impr().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(CommonCardButton commonCardButton, Integer num) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) > 0) {
            NewEventTrackerUtils.with(this.context).pageElSn(com.xunmeng.pinduoduo.aop_defensor.p.b(num)).append("button_id", (String) m.b.a(commonCardButton).g(an.f14003a).g(ao.f14004a).c(com.pushsdk.a.d)).append("action_id", m.b.a(commonCardButton).g(ac.f13992a).g(ad.f13993a).c(0)).append("params", (String) m.b.a(commonCardButton).g(ae.f13994a).g(af.f13995a).g(ag.f13996a).c(com.pushsdk.a.d)).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k
    public void trackImpr() {
        super.trackImpr();
        m.b.a(this.p).g(al.f14001a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.am

            /* renamed from: a  reason: collision with root package name */
            private final z f14002a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f14002a.e((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14002a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public int getContentResId() {
        return R.layout.pdd_res_0x7f0c0158;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public TViewHolder.Direction getDirection() {
        return TViewHolder.Direction.MIDDLE;
    }
}
