package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatBottomDialog;
import com.xunmeng.pinduoduo.deprecated.chat.entity.OptionsPopupInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ba extends e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, OptionsPopupInfo.Item item, Message message, com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c cVar, View view) {
        aVar.d(item.getClickAction(), message);
        cVar.dismiss();
    }

    private boolean l(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, final Message message) {
        OptionsPopupInfo optionsPopupInfo = (OptionsPopupInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(getParams(), OptionsPopupInfo.class);
        if (optionsPopupInfo != null && optionsPopupInfo.getItems() != null) {
            Context e = aVar.e();
            ChatBottomDialog chatBottomDialog = new ChatBottomDialog(e);
            final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c cVar = new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c(aVar.e(), chatBottomDialog);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.chatBiz.view.widget.BottomUpDialog");
            if (!TextUtils.isEmpty(optionsPopupInfo.getTitle())) {
                chatBottomDialog.a(new ChatBottomDialog.DialogTitleView(e, optionsPopupInfo.getTitle())).a(new ChatBottomDialog.DialogTextDivider(e));
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(optionsPopupInfo.getItems());
            while (V.hasNext()) {
                final OptionsPopupInfo.Item item = (OptionsPopupInfo.Item) V.next();
                chatBottomDialog.a(new ChatBottomDialog.DialogTextDivider(e)).a(new ChatBottomDialog.DialogTextView(e, item.getText(), new View.OnClickListener(aVar, item, message, cVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bb

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a f9911a;
                    private final OptionsPopupInfo.Item b;
                    private final Message c;
                    private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c d;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ba.k(this.f9911a, this.b, this.c, this.d, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9911a = aVar;
                        this.b = item;
                        this.c = message;
                        this.d = cVar;
                    }
                }));
            }
            chatBottomDialog.a(new ChatBottomDialog.DialogDivider(e)).a(new ChatBottomDialog.DialogTextView(e, ImString.get(R.string.app_chat_cancel), new View.OnClickListener(cVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bc

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c f9912a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f9912a.dismiss();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9912a = cVar;
                }
            }));
            com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c.a(cVar);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        return l(bVar, message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        return l(dVar, message);
    }
}
