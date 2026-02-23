package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.generalSystem;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ai;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa;
import com.xunmeng.pinduoduo.chat.foundation.widget.j;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.generalSystemMsg.GeneralSystemItem;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GeneralSystemBinder extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<GeneralSystemViewHolder> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class GeneralSystemViewHolder extends BaseViewHolder {
        private Context context;
        private TextView mTvHint;

        public GeneralSystemViewHolder(MessageFlowProps messageFlowProps, View view) {
            super(messageFlowProps, view);
            this.context = this.itemView.getContext();
            this.mTvHint = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918f2);
        }

        public void bindData(Message message) {
            JsonObject info = message.getLstMessage().getInfo();
            GeneralSystemBinder generalSystemBinder = GeneralSystemBinder.this;
            generalSystemBinder.u(this.mTvHint, info, message, generalSystemBinder, message.getLstMessage().getSourceId());
        }
    }

    private String A(TextView textView, int i) {
        Paint paint = new Paint();
        paint.setTextSize(textView.getTextSize());
        String str = " ";
        for (int i2 = 0; i2 < 10 && com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str) < i; i2++) {
            str = str + " ";
        }
        return str;
    }

    public Map<String, String> u(TextView textView, JsonObject jsonObject, Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, int i) {
        int i2;
        Map<String, String> hashMap = new HashMap<>();
        if (jsonObject != null && jsonObject.has("items")) {
            com.google.gson.g asJsonArray = jsonObject.getAsJsonArray("items");
            if (asJsonArray != null && asJsonArray.f() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z = false;
                boolean g = p.g((Boolean) m.b.a(message).g(a.f12508a).g(b.f12509a).c(false));
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonObject asJsonObject = it.next().getAsJsonObject();
                    String str = (String) m.b.a(asJsonObject).g(c.f12510a).g(d.f12511a).c(PayChannel.IconContentVO.TYPE_TEXT);
                    boolean g2 = p.g((Boolean) m.b.a(asJsonObject).g(e.f12512a).g(f.f12513a).c(Boolean.valueOf(z)));
                    boolean g3 = p.g((Boolean) m.b.a(asJsonObject).g(g.f12514a).g(h.f12515a).c(Boolean.valueOf(z)));
                    if (!g || !g2) {
                        if (g || !g3) {
                            int i3 = 1;
                            if (l.R("icon_item", str)) {
                                GeneralSystemItem.IconItem iconItem = (GeneralSystemItem.IconItem) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonObject, GeneralSystemItem.IconItem.class);
                                int width = iconItem.getWidth();
                                int height = iconItem.getHeight();
                                int lineHeight = (int) (textView.getLineHeight() * 0.8f);
                                int i4 = (int) (width * (lineHeight / height));
                                if (lineHeight <= 0) {
                                    i2 = 1;
                                } else {
                                    i2 = lineHeight;
                                }
                                if (i4 > 0) {
                                    i3 = i4;
                                }
                                String A = A(textView, i3);
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) A);
                                spannableStringBuilder.setSpan(new ai(textView.getContext(), iconItem.getIcon(), textView, i3, i2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.append(" ");
                            } else if (l.R(PayChannel.IconContentVO.TYPE_TEXT, str)) {
                                GeneralSystemItem.TextItem textItem = (GeneralSystemItem.TextItem) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonObject, GeneralSystemItem.TextItem.class);
                                if (textItem != null && !TextUtils.isEmpty(textItem.getText())) {
                                    int length2 = spannableStringBuilder.length();
                                    spannableStringBuilder.append(textItem.getText());
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(textView.getContext(), textItem.getText_color(), R.color.pdd_res_0x7f060363)), length2, spannableStringBuilder.length(), 33);
                                }
                            } else if (l.R("menu_item", str)) {
                                GeneralSystemItem.MenuItem menuItem = (GeneralSystemItem.MenuItem) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonObject, GeneralSystemItem.MenuItem.class);
                                if (!TextUtils.isEmpty(menuItem.getText())) {
                                    int length3 = spannableStringBuilder.length();
                                    spannableStringBuilder.append(menuItem.getText());
                                    int length4 = spannableStringBuilder.length();
                                    j jVar = new j(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(textView.getContext(), menuItem.getText_color(), R.color.pdd_res_0x7f0600bf), com.xunmeng.pinduoduo.app_base_ui.helper.b.a(textView.getContext(), menuItem.getClicked_text_color(), R.color.pdd_res_0x7f0600bf), menuItem.getClick_action(), message, aVar, null);
                                    spannableStringBuilder.setSpan(jVar, length3, length4, 33);
                                    z(jVar, hashMap, message, menuItem.getText(), spannableStringBuilder, i);
                                }
                            } else if (l.R("nickname_item", str)) {
                                GeneralSystemItem.NickNameItem nickNameItem = (GeneralSystemItem.NickNameItem) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonObject, GeneralSystemItem.NickNameItem.class);
                                if (!TextUtils.isEmpty(nickNameItem.getText())) {
                                    i3 = (nickNameItem.isIs_me() || !nickNameItem.isNeed_quote()) ? 0 : 0;
                                    if (i3 != 0) {
                                        spannableStringBuilder.append("\"");
                                    }
                                    int length5 = spannableStringBuilder.length();
                                    String text = nickNameItem.getText();
                                    if (nickNameItem.isIs_me()) {
                                        text = "你";
                                    } else if (!TextUtils.isEmpty(nickNameItem.getUser_id())) {
                                        String B = B(nickNameItem.getUser_id());
                                        if (!TextUtils.isEmpty(B)) {
                                            text = B;
                                        }
                                    }
                                    spannableStringBuilder.append((CharSequence) text);
                                    int length6 = spannableStringBuilder.length();
                                    if (i3 != 0) {
                                        spannableStringBuilder.append("\"");
                                    }
                                    if (!nickNameItem.isIs_me()) {
                                        j jVar2 = new j(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(textView.getContext(), nickNameItem.getText_color(), R.color.pdd_res_0x7f0600bf), com.xunmeng.pinduoduo.app_base_ui.helper.b.a(textView.getContext(), nickNameItem.getClicked_text_color(), R.color.pdd_res_0x7f0600bf), nickNameItem.getClick_action(), message, aVar, null);
                                        spannableStringBuilder.setSpan(jVar2, length5, length6, 33);
                                        z(jVar2, hashMap, message, nickNameItem.getText(), spannableStringBuilder, i);
                                    }
                                }
                            }
                            z = false;
                        }
                    }
                }
                if (textView.getVisibility() != 0) {
                    textView.setVisibility(0);
                }
                l.O(textView, spannableStringBuilder);
                textView.setOnClickListener(null);
                textView.setMovementMethod(com.xunmeng.pinduoduo.chat.chatBiz.view.widget.a.a.a());
            } else {
                l.O(textView, com.pushsdk.a.d);
            }
        } else {
            l.O(textView, com.pushsdk.a.d);
        }
        return hashMap;
    }

    private String B(String str) {
        List<UserInfo> a2;
        final String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        aa aaVar = (aa) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(h)).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(h) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.generalSystem.i

            /* renamed from: a  reason: collision with root package name */
            private final String f12516a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                aa userService;
                userService = ((ISDKOpenPoint) obj).getUserService(this.f12516a);
                return userService;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12516a = h;
            }
        }).b();
        if (aaVar != null && (a2 = aaVar.a(Arrays.asList(str))) != null && l.u(a2) > 0) {
            return ((UserInfo) l.y(a2, 0)).getDisplayName();
        }
        return com.pushsdk.a.d;
    }

    private void z(j jVar, Map<String, String> map, Message message, String str, SpannableStringBuilder spannableStringBuilder, int i) {
        String i2 = com.xunmeng.pinduoduo.basekit.util.l.i(message.getLstMessage().getBizContext(), "intention");
        l.I(map, "mall_id", message.getLstMessage().getMallId());
        l.I(map, "operation", str);
        l.I(map, "source_id", String.valueOf(i));
        l.I(map, "template_name", message.getLstMessage().getTemplateName());
        l.I(map, "system_message", spannableStringBuilder.toString());
        l.I(map, "msg_id", message.getMsgId());
        if (!TextUtils.isEmpty(i2)) {
            l.I(map, "intention", i2);
        }
        jVar.d(map);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<GeneralSystemViewHolder> asVar, Message message, int i) {
        asVar.o().bindData(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public GeneralSystemViewHolder n(ViewGroup viewGroup, int i) {
        return new GeneralSystemViewHolder(this.f, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c010a, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    public int m(Message message) {
        return 2;
    }
}
