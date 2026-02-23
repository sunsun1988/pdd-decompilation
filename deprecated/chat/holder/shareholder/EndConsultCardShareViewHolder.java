package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.EndConsultCardShareViewHolder;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EndConsultCardShareViewHolder extends BaseShareViewHolder {
    private TextView d;
    private TextView e;
    private TextView f;
    private TextView g;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class EndConsultInfo {
        public List<EndConsultInfoButton> buttons;
        public int chat_type_id;
        public List<EndConsultInfoContent> content;
        public String mall_id;
        public String title;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class EndConsultInfoButton {
        public String border_color;
        public ClickAction click_action;
        public String text;
        public String text_color;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class EndConsultInfoContent {
        public String text;
        public String text_color;
        public String type;
    }

    private SpannableStringBuilder h(List<EndConsultInfoContent> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                EndConsultInfoContent endConsultInfoContent = (EndConsultInfoContent) V.next();
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) endConsultInfoContent.text);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(this.d.getContext(), endConsultInfoContent.text_color, R.color.pdd_res_0x7f0600c5)), length, spannableStringBuilder.length(), 33);
            }
        }
        return spannableStringBuilder;
    }

    public void a(final Message message, final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar) {
        final EndConsultInfo endConsultInfo = (EndConsultInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getInfo(), EndConsultInfo.class);
        if (endConsultInfo == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, endConsultInfo.title);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, h(endConsultInfo.content));
        if (endConsultInfo.buttons != null && com.xunmeng.pinduoduo.aop_defensor.l.u(endConsultInfo.buttons) > 1) {
            String str = ((EndConsultInfoButton) com.xunmeng.pinduoduo.aop_defensor.l.y(endConsultInfo.buttons, 0)).text;
            String str2 = ((EndConsultInfoButton) com.xunmeng.pinduoduo.aop_defensor.l.y(endConsultInfo.buttons, 0)).text_color;
            String str3 = ((EndConsultInfoButton) com.xunmeng.pinduoduo.aop_defensor.l.y(endConsultInfo.buttons, 0)).border_color;
            String str4 = ((EndConsultInfoButton) com.xunmeng.pinduoduo.aop_defensor.l.y(endConsultInfo.buttons, 1)).text;
            String str5 = ((EndConsultInfoButton) com.xunmeng.pinduoduo.aop_defensor.l.y(endConsultInfo.buttons, 1)).text_color;
            String str6 = ((EndConsultInfoButton) com.xunmeng.pinduoduo.aop_defensor.l.y(endConsultInfo.buttons, 1)).border_color;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, str);
            this.f.setTextColor(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(this.d.getContext(), str2, R.color.pdd_res_0x7f0600c5));
            this.f.setOnClickListener(new View.OnClickListener(aVar, message, endConsultInfo) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.x

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a f14309a;
                private final Message b;
                private final EndConsultCardShareViewHolder.EndConsultInfo c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f14309a.b(this.b, ((EndConsultCardShareViewHolder.EndConsultInfoButton) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c.buttons, 0)).click_action);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14309a = aVar;
                    this.b = message;
                    this.c = endConsultInfo;
                }
            });
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, str4);
            this.g.setTextColor(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(this.d.getContext(), str5, R.color.pdd_res_0x7f0600c5));
            this.g.setOnClickListener(new View.OnClickListener(aVar, message, endConsultInfo) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.y

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a f14310a;
                private final Message b;
                private final EndConsultCardShareViewHolder.EndConsultInfo c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f14310a.b(this.b, ((EndConsultCardShareViewHolder.EndConsultInfoButton) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c.buttons, 1)).click_action);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14310a = aVar;
                    this.b = message;
                    this.c = endConsultInfo;
                }
            });
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.d(this.f, 0, 0, ScreenUtil.dip2px(4.0f), 1, com.xunmeng.pinduoduo.chat.foundation.utils.j.a(str3), com.xunmeng.pinduoduo.chat.foundation.utils.j.a(str3));
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.d(this.g, 0, 0, ScreenUtil.dip2px(4.0f), 1, com.xunmeng.pinduoduo.chat.foundation.utils.j.a(str6), com.xunmeng.pinduoduo.chat.foundation.utils.j.a(str6));
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f09019e);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f09019d);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f09019a);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f09019b);
    }
}
