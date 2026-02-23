package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.k;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.CenterTemplateInfo;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.ChatFloorInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a>> f10432a = new HashMap<String, Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a>>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.FloorBuildFactory$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put("divider", com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.c.class);
            put("space", com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.d.class);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(ViewGroup viewGroup, k kVar, Context context, boolean z, CenterTemplateInfo centerTemplateInfo, final Message message, final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, ChatFloorInfo chatFloorInfo) {
        if (!TextUtils.isEmpty(e.b(chatFloorInfo.getTemplate()))) {
            viewGroup.addView(kVar.a(chatFloorInfo));
            return;
        }
        Class cls = (Class) l.h(f10432a, chatFloorInfo.getTemplate());
        if (cls == null) {
            return;
        }
        try {
            com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a aVar2 = (com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a) cls.newInstance();
            View inflate = LayoutInflater.from(context).inflate(aVar2.n(z, centerTemplateInfo.getUpdateStyle()), viewGroup, false);
            inflate.setTag(aVar2);
            aVar2.o(context, inflate);
            viewGroup.addView(inflate);
            aVar2.p(message, chatFloorInfo.getElementModel(), new a.AbstractC0525a() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.2
                @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a.AbstractC0525a
                public void c(ClickAction clickAction) {
                    com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a.this.b(message, clickAction);
                }
            });
        } catch (IllegalAccessException e) {
            PLog.e("FloorBuildFactory", e);
        } catch (InstantiationException e2) {
            PLog.e("FloorBuildFactory", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean e(ChatFloorInfo chatFloorInfo) {
        if (l.h(f10432a, chatFloorInfo.getTemplate()) == null && TextUtils.isEmpty(e.b(chatFloorInfo.getTemplate()))) {
            return false;
        }
        return true;
    }

    public static void b(final CenterTemplateInfo centerTemplateInfo, final Context context, final Message message, final ViewGroup viewGroup, final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, final boolean z) {
        if (!m.b.i(centerTemplateInfo.getTemplateList()).p(b.f10442a)) {
            final View N = l.N(context, R.layout.pdd_res_0x7f0c071f, viewGroup);
            com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c.c(N.getContext(), ImString.getString((int) R.string.app_chat_type_not_support), (TextView) N.findViewById(R.id.pdd_res_0x7f091c33), new c.a(N) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.c

                /* renamed from: a  reason: collision with root package name */
                private final View f10444a;

                @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c.a
                public void onClick(View view) {
                    a.d(this.f10444a, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10444a = N;
                }
            }, message.getLstMessage().getContent());
            return;
        }
        f(context, message);
        final k kVar = new k(context, viewGroup, z, message, new a.AbstractC0525a() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.1
            @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a.AbstractC0525a
            public void c(ClickAction clickAction) {
                com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a.this.b(message, clickAction);
            }
        });
        m.b.i(centerTemplateInfo.getTemplateList()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(viewGroup, kVar, context, z, centerTemplateInfo, message, aVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.d

            /* renamed from: a  reason: collision with root package name */
            private final ViewGroup f10445a;
            private final k b;
            private final Context c;
            private final boolean d;
            private final CenterTemplateInfo e;
            private final Message f;
            private final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a g;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                a.c(this.f10445a, this.b, this.c, this.d, this.e, this.f, this.g, (ChatFloorInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10445a = viewGroup;
                this.b = kVar;
                this.c = context;
                this.d = z;
                this.e = centerTemplateInfo;
                this.f = message;
                this.g = aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(View view, View view2) {
        if (view.getContext() instanceof Activity) {
            com.xunmeng.pinduoduo.volantis.a.g(view.getContext()).p((Activity) view.getContext());
        }
    }

    private static void f(Context context, Message message) {
        String str;
        String str2;
        String str3 = null;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_multi_floor_card_trace_switch_5230", true)) {
            JsonObject bizContext = message.getLstMessage().getBizContext();
            str3 = com.xunmeng.pinduoduo.basekit.util.l.j(bizContext, "exp");
            str2 = com.xunmeng.pinduoduo.basekit.util.l.j(bizContext, "goods_id");
            str = com.xunmeng.pinduoduo.basekit.util.l.j(bizContext, "service_code");
        } else {
            str = null;
            str2 = null;
        }
        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(context).pageElSn(1131554).append("source_id", message.getLstMessage().getSourceId()).append("template_name", message.getLstMessage().getTemplateName()).append("sub_state", message.getLstMessage().getSubState());
        if (!TextUtils.isEmpty(str3)) {
            append.append("exp", str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            append.append("goods_id", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            append.append("service_code", str);
        }
        append.impr().track();
    }
}
