package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommonCardButton;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bl extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, final Message message) {
        String str;
        String value = getValue("title");
        String value2 = getValue(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
        String value3 = getValue("cancel_text");
        final CommonCardButton commonCardButton = (CommonCardButton) com.xunmeng.pinduoduo.chat.api.foundation.f.d(getParams().get("btn"), CommonCardButton.class);
        if (commonCardButton != null) {
            str = commonCardButton.getText();
        } else {
            str = com.pushsdk.a.d;
        }
        String str2 = str;
        if (aVar.e() == null) {
            return;
        }
        if (commonCardButton != null && !TextUtils.isEmpty(str2)) {
            AlertDialogHelper.showStandardDialog(aVar.e(), true, value, value2, str2, value3, new View.OnClickListener(commonCardButton, aVar, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bm

                /* renamed from: a  reason: collision with root package name */
                private final CommonCardButton f9921a;
                private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a b;
                private final Message c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    m.b.a(this.f9921a).g(bn.f9922a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this.b, this.c) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bo

                        /* renamed from: a  reason: collision with root package name */
                        private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a f9923a;
                        private final Message b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            this.f9923a.d((ClickAction) obj, this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9923a = r1;
                            this.b = r2;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9921a = commonCardButton;
                    this.b = aVar;
                    this.c = message;
                }
            }, null, null, null);
        } else {
            AlertDialogHelper.showStandardDialog(aVar.e(), true, value, value2, value3, com.pushsdk.a.d, null, null, null, null);
        }
    }
}
