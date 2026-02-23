package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.view.View;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.HashMap;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q {
    private com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.z b = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.z();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onBind(final Message message) {
        longClickItemListInit(this.b);
        this.b.f = new View.OnClickListener(message) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.v

            /* renamed from: a  reason: collision with root package name */
            private final Message f14032a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                u.a(this.f14032a, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14032a = message;
            }
        };
        this.b.h(this.messageListItem, com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.a.a(getDirection()));
        setMargin();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onCreate() {
        String str;
        this.bubbleLayout = this.view.findViewById(R.id.pdd_res_0x7f090a9d);
        com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.z zVar = this.b;
        if (this.chat != null) {
            str = this.chat.getIdentifier();
        } else {
            str = com.pushsdk.a.d;
        }
        zVar.s = str;
        this.b.u(this.view, com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.a.a(getDirection()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void a(Message message, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i();
        if (!com.xunmeng.pinduoduo.chat.biz.emotion.c.c.c(i)) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "identifier", i);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "selfUserId", com.aimi.android.common.auth.b.g());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "messageId", String.valueOf(message.getId()));
        RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(view.getContext(), "pdd_chat_gif_detail.html").s(new JSONObject(hashMap)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public int getContentResId() {
        if (getDirection() == TViewHolder.Direction.RIGHT) {
            return R.layout.pdd_res_0x7f0c0155;
        }
        return R.layout.pdd_res_0x7f0c014a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public boolean useDefaultFixWidth() {
        return false;
    }
}
