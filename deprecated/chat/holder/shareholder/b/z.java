package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b;

import android.content.Context;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.NewBubbleConstraintLayout;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.utils.au;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatPaySuccess;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CouponInfo;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z extends BaseShareViewHolder {
    private View L;
    private TextView M;
    private Context N;
    private a O;
    private j.a P;
    private int Q;
    private boolean R;

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.e f14095a;
    private NewBubbleConstraintLayout j;
    private FrameLayout k;

    private void S() {
        int b = com.xunmeng.pinduoduo.chat.foundation.utils.c.b(this.N) + ScreenUtil.dip2px(5.0f);
        if (this.Q == b) {
            return;
        }
        this.Q = b;
        this.j.getLayoutParams().width = this.Q;
        this.O.b = this.Q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public boolean i(Event event) {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.f14095a;
        if (eVar != null) {
            return eVar.handleEvent(event);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void D() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.O, ab.f14072a);
    }

    public void d() {
        m.b.a(this.O).f(ad.f14074a);
        if (this.P != null) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().f(this.P);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Message message, long j, final int i) {
        if (message != null && j == com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()) && message.getStatus() == 0 && i < 100) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.O, new com.xunmeng.pinduoduo.chat.api.foundation.c(i) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b.ae

                /* renamed from: a  reason: collision with root package name */
                private final int f14075a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((a) obj).k(this.f14075a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14075a = i;
                }
            });
        }
    }

    private void T(Message message) {
        if (au.a(com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message)) && message.getLstMessage().isShowAuto()) {
            String showAutoHint = message.getLstMessage().getShowAutoHint();
            if (TextUtils.isEmpty(showAutoHint)) {
                showAutoHint = ImString.getString((int) R.string.app_chat_robot_reply);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.M, showAutoHint);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.L, 0);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.L, 8);
    }

    private void V(final Message message, int i, int i2) {
        int i3;
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a a2 = com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.b.a(i);
        if (a2 != null && a2.c()) {
            this.j.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.k.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
            this.j.setMaxWidth(this.Q);
            this.O.d = false;
        }
        if (i == 16) {
            if (this.P != null) {
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().f(this.P);
            }
            this.P = new j.a(this, message) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b.ag
                private final z b;
                private final Message c;

                @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a
                public void a(long j, int i4) {
                    this.b.f(this.c, j, i4);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = message;
                }
            };
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().e(this.P);
            LstMessage lstMessage = message.getLstMessage();
            if (message instanceof MMessage) {
                final String str = ((MMessage) message).getMessageExt().localFilePath;
                m.b.a(lstMessage).g(ah.f14077a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b.ai

                    /* renamed from: a  reason: collision with root package name */
                    private final String f14078a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((JsonObject) obj).addProperty("local_file_path", this.f14078a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14078a = str;
                    }
                });
            }
            message.setLstMessage(lstMessage);
        } else if (i == 10012) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a((ChatPaySuccess) message.getInfo(ChatPaySuccess.class)).g(aj.f14079a).g(ak.f14080a).c(0));
            String str2 = (String) m.b.a((ChatPaySuccess) message.getInfo(ChatPaySuccess.class)).g(al.f14081a).b();
            String str3 = (String) m.b.a((ChatPaySuccess) message.getInfo(ChatPaySuccess.class)).g(am.f14082a).b();
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a((ChatPaySuccess) message.getInfo(ChatPaySuccess.class)).g(ac.f14073a).c(false));
            if (b == 1) {
                this.j.setBubbleColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.b(str3, -269886));
            } else {
                this.j.setBubbleColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.b(str2, -352973));
            }
            if (g) {
                i(Event.obtain("message_chat_request_popup_and_show", message.getLstMessage().getMsg_id()));
            }
        } else if (i == 15) {
            this.j.setBubbleColor(0);
            NewBubbleConstraintLayout newBubbleConstraintLayout = this.j;
            if (((CouponInfo) message.getInfo(CouponInfo.class)).isExpiredOrInvalid()) {
                i3 = R.drawable.pdd_res_0x7f070160;
            } else {
                i3 = R.drawable.pdd_res_0x7f07015f;
            }
            newBubbleConstraintLayout.setBackgroundResource(i3);
        } else if (i == 44) {
            this.j.setBubbleColor(0);
            this.j.setBackgroundResource(R.drawable.pdd_res_0x7f070148);
        } else if (i == 35 && i2 == 1) {
            if (this.R) {
                if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_fix_voice_bubble_5260", true)) {
                    this.j.w(false);
                }
                this.j.setEdgeWidth(2);
                this.j.setBubbleColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#FFEDEB"));
                this.j.setEdgeColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#F5E3E1"));
                return;
            }
            this.j.setBubbleColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#95EC69"));
        }
    }

    public void b(View view, int i, boolean z) {
        super.u(view, i);
        this.R = z;
        this.N = view.getContext();
        this.j = (NewBubbleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090df1);
        this.k = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0901d6);
        this.L = view.findViewById(R.id.pdd_res_0x7f090499);
        this.M = (TextView) view.findViewById(R.id.pdd_res_0x7f09193b);
        if (i == 0) {
            this.j.u(ScreenUtil.dip2px(5.0f), 0, 0, 0);
            this.j.setArrowLocation(NewBubbleConstraintLayout.ArrowLocation.LEFT);
        } else {
            this.j.u(0, 0, ScreenUtil.dip2px(5.0f), 0);
            this.j.setArrowLocation(NewBubbleConstraintLayout.ArrowLocation.RIGHT);
        }
        a aVar = new a();
        this.O = aVar;
        aVar.f14070a = this.j;
        this.O.e(this.k);
        S();
        this.O.c = new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b.aa

            /* renamed from: a  reason: collision with root package name */
            private final z f14071a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f14071a.i(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14071a = this;
            }
        };
    }

    public void c(Message message, int i, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, int i2) {
        S();
        V(message, i2, i);
        this.O.f(message, aVar);
        this.O.h(this.r);
        this.j.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b.af

            /* renamed from: a  reason: collision with root package name */
            private final z f14076a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14076a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14076a = this;
            }
        });
        if (Build.VERSION.SDK_INT >= 23) {
            NewBubbleConstraintLayout newBubbleConstraintLayout = this.j;
            newBubbleConstraintLayout.setForeground(newBubbleConstraintLayout.getContext().getDrawable(R.drawable.pdd_res_0x7f070162));
        }
        z(this.j, message, i);
        T(message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            this.O.i();
        }
    }
}
