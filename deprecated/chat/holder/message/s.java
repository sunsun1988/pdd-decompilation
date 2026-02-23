package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.log.LogUtils;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.Adv;
import com.xunmeng.pinduoduo.deprecated.chat.entity.Faq;
import com.xunmeng.pinduoduo.deprecated.chat.entity.FaqInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class s extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q implements com.xunmeng.pinduoduo.chat.foundation.widget.k {
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar c = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar().f(true).h(true);
    private LinearLayout d;
    private View e;
    private TextView f;
    private String g;
    private View h;

    private void i(final String str, List<com.xunmeng.pinduoduo.deprecated.chat.a> list, final Message message, final com.xunmeng.pinduoduo.chat.foundation.widget.k kVar) {
        this.d.removeAllViews();
        if (list != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                View inflate = LayoutInflater.from(this.d.getContext()).inflate(R.layout.pdd_res_0x7f0c0811, (ViewGroup) this.d, false);
                if (inflate != null) {
                    final com.xunmeng.pinduoduo.deprecated.chat.a aVar = (com.xunmeng.pinduoduo.deprecated.chat.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                    View findViewById = inflate.findViewById(R.id.pdd_res_0x7f0905ce);
                    com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f0916ad), aVar.getText());
                    if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                    }
                    inflate.setOnClickListener(new View.OnClickListener(kVar, aVar, str, message) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.t

                        /* renamed from: a  reason: collision with root package name */
                        private final com.xunmeng.pinduoduo.chat.foundation.widget.k f14031a;
                        private final com.xunmeng.pinduoduo.deprecated.chat.a b;
                        private final String c;
                        private final Message d;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            s.b(this.f14031a, this.b, this.c, this.d, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f14031a = kVar;
                            this.b = aVar;
                            this.c = str;
                            this.d = message;
                        }
                    });
                    this.d.addView(inflate);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.widget.k
    public void a(com.xunmeng.pinduoduo.deprecated.chat.a aVar) {
        Adv adv;
        if (aVar == null) {
            return;
        }
        int type = aVar.getType();
        if (type != 0) {
            if (type == 1) {
                LogUtils.d(adv.slogan + "\t" + adv.link);
                String str = ((Adv) aVar).link;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (!str.startsWith("http://") && !str.startsWith("https://") && !str.startsWith("ftp://")) {
                    str = "http://" + str;
                }
                com.xunmeng.pinduoduo.router.e.j(this.context, str);
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "question_list");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "99312");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_element", str);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "question", str);
                EventTrackSafetyUtils.trackEvent(this.context, EventStat.Event.CHAT_FAQ_CLICK, hashMap);
                return;
            }
            return;
        }
        Faq faq = (Faq) aVar;
        if (this.eventListener != null) {
            this.eventListener.aF(this.messageListItem, faq);
        }
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_section", "question_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_el_sn", "99312");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_element", faq.getText());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "question", faq.getText());
        EventTrackSafetyUtils.trackEvent(this.context, EventStat.Event.CHAT_FAQ_CLICK, hashMap2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onCreate() {
        this.bubbleLayout = this.view.findViewById(R.id.pdd_res_0x7f09100f);
        this.d = (LinearLayout) this.view.findViewById(R.id.pdd_res_0x7f091443);
        this.e = this.view.findViewById(R.id.pdd_res_0x7f09139c);
        this.f = (TextView) this.view.findViewById(R.id.tv_title);
        this.g = ImString.get(R.string.app_chat_faq_title);
        this.h = this.view.findViewById(R.id.pdd_res_0x7f0905ce);
        this.view.findViewById(R.id.pdd_res_0x7f090e2a).setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(com.xunmeng.pinduoduo.chat.foundation.widget.k kVar, com.xunmeng.pinduoduo.deprecated.chat.a aVar, String str, Message message, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (kVar != null) {
            kVar.a(aVar);
        }
        NewEventTrackerUtils.with(view.getContext()).pageElSn(783289).append("mall_id", str).append("source_id", message.getLstMessage().getSourceId()).append("button_text", aVar.getText()).append("template_name", message.getLstMessage().getTemplateName()).click().track();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onBind(Message message) {
        FaqInfo faqInfo;
        LstMessage lstMessage = message.getLstMessage();
        if (lstMessage == null || (faqInfo = (FaqInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), FaqInfo.class)) == null) {
            return;
        }
        String mallId = lstMessage.getMallId();
        List<Faq> faq_list = faqInfo.getFaq_list();
        List<Adv> adv_list = faqInfo.getAdv_list();
        List<String> priority_list = faqInfo.getPriority_list();
        boolean z = true;
        z = (priority_list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(priority_list) <= 1 || !com.xunmeng.pinduoduo.aop_defensor.l.R("advList", com.xunmeng.pinduoduo.aop_defensor.l.y(priority_list, 0))) ? false : false;
        ArrayList arrayList = new ArrayList();
        if (z) {
            if (adv_list != null) {
                arrayList.addAll(adv_list);
            }
            if (faq_list != null) {
                arrayList.addAll(faq_list);
            }
        } else {
            if (faq_list != null) {
                arrayList.addAll(faq_list);
            }
            if (adv_list != null) {
                arrayList.addAll(adv_list);
            }
        }
        if (TextUtils.isEmpty(faqInfo.getFaq_title())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, this.g);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, faqInfo.getFaq_title());
        }
        this.f.setVisibility(0);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 0);
            i(mallId, arrayList, this.messageListItem, this);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 8);
        }
        setMargin();
        NewEventTrackerUtils.with(this.context).pageElSn(99312).append("page_sn", "10041").impr().track();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public int getContentResId() {
        return R.layout.pdd_res_0x7f0c071a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar getMsgBubbleConfig() {
        return this.c;
    }
}
