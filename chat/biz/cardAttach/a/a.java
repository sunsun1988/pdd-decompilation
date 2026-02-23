package com.xunmeng.pinduoduo.chat.biz.cardAttach.a;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;
import com.google.gson.g;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(FrameLayout frameLayout, Message message, final com.xunmeng.pinduoduo.chat.api.foundation.c<ClickAction> cVar) {
        boolean z;
        if (frameLayout == null) {
            return;
        }
        if (message != null && message.getLstMessage().getAttachMsg() != null) {
            LstMessage lstMessage = message.getLstMessage();
            JsonObject attachMsg = lstMessage.getAttachMsg();
            if (!TextUtils.equals("biz_card_reject", l.j(attachMsg, "type"))) {
                frameLayout.setVisibility(8);
                return;
            }
            g k = l.k(attachMsg, "options");
            if (k.f() <= 0) {
                frameLayout.setVisibility(8);
                return;
            }
            String j = l.j(attachMsg, "trace_id");
            if (!TextUtils.isEmpty(j)) {
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(message.getTempExt(), "has_impr_card_reject");
                if ((h instanceof Boolean) && p.g((Boolean) h)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    EventTrackSafetyUtils.with(frameLayout.getContext()).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(j)).append("peer_id", lstMessage.getPeerId()).append("msg_id", lstMessage.getMsg_id()).append("template_name", lstMessage.getTemplateName()).append("source_id", lstMessage.getSourceId()).impr().track();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(message.getTempExt(), "has_impr_card_reject", true);
                }
            }
            JsonObject b = l.a.b(k, 0);
            String j2 = l.j(b, PayChannel.IconContentVO.TYPE_ICON);
            final ClickAction clickAction = (ClickAction) f.a(l.j(b, "click_action"), ClickAction.class);
            frameLayout.setVisibility(0);
            frameLayout.removeAllViews();
            RoundedImageView roundedImageView = new RoundedImageView(frameLayout.getContext());
            roundedImageView.setOval(true);
            roundedImageView.setLayoutParams(new ViewGroup.LayoutParams(ScreenUtil.dip2px(32.0f), ScreenUtil.dip2px(32.0f)));
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(h.a("#0D000000"));
            gradientDrawable.setCornerRadius(ScreenUtil.dip2px(32.0f) / 2.0f);
            stateListDrawable.addState(new int[]{16842919}, gradientDrawable);
            if (Build.VERSION.SDK_INT >= 23) {
                roundedImageView.setForeground(stateListDrawable);
            }
            frameLayout.addView(roundedImageView);
            GlideUtils.with(frameLayout.getContext()).load(j2).build().into(roundedImageView);
            roundedImageView.setOnClickListener(new View.OnClickListener(cVar, clickAction) { // from class: com.xunmeng.pinduoduo.chat.biz.cardAttach.a.b

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.api.foundation.c f9085a;
                private final ClickAction b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    m.a(this.f9085a, new com.xunmeng.pinduoduo.chat.api.foundation.c(this.b) { // from class: com.xunmeng.pinduoduo.chat.biz.cardAttach.a.c

                        /* renamed from: a  reason: collision with root package name */
                        private final ClickAction f9086a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((com.xunmeng.pinduoduo.chat.api.foundation.c) obj).accept(this.f9086a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9086a = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9085a = cVar;
                    this.b = clickAction;
                }
            });
            return;
        }
        frameLayout.setVisibility(8);
    }
}
