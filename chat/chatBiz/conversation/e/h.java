package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    public static void c(View view, PushConversation pushConversation) {
        a.b("ConversationClickHelper", "Onclick Conversation:%s", com.xunmeng.pinduoduo.chat.api.foundation.f.e(pushConversation));
        com.xunmeng.pinduoduo.chat.api.foundation.t.a(90466, 11, 1);
        if (pushConversation.getAllUnreadCount() > 0) {
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90466, 12, 1);
        }
        Map<String, String> map = null;
        int a2 = com.xunmeng.pinduoduo.chat.foundation.utils.r.a(pushConversation.getMsgGroup());
        if (a2 > 0) {
            map = NewEventTrackerUtils.with(view.getContext()).click().pageElSn(a2).append("unread_count", pushConversation.getAllUnreadCount()).track();
        }
        try {
            RouterService routerService = RouterService.getInstance();
            Context context = view.getContext();
            routerService.builder(context, "chat_msg_card.html?msg_group=" + pushConversation.getMsgGroup()).s(new JSONObject().put("msg_group", pushConversation.getMsgGroup())).t(map).r();
        } catch (Exception e) {
            a.d("ConversationClickHelper", e);
        }
    }

    public static void a(View view, Conversation conversation) {
        if (conversation instanceof MConversation) {
            b(view, (MConversation) conversation);
        } else if (conversation instanceof PushConversation) {
            c(view, (PushConversation) conversation);
        } else {
            int g = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(conversation.getIdentifier());
            if (g == 0) {
                d(view, conversation);
            } else if (g == 1) {
                e(view, conversation);
            } else if (g == 6) {
                f(view, conversation);
            } else if (g == 9) {
                g(view, conversation);
            }
        }
    }

    public static void d(View view, Conversation conversation) {
        boolean z;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("target_uin", conversation.getUid());
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_NICKNAME, conversation.getNickName());
        jsonObject.addProperty("avatar", conversation.getLogo());
        ForwardProps forwardProps = new ForwardProps("pdd_chat_live_expert.html");
        forwardProps.setType("pdd_chat_live_expert");
        forwardProps.setProps(jsonObject.toString());
        com.xunmeng.pinduoduo.router.e.a(view.getContext(), forwardProps, null);
        EventTrackSafetyUtils.Builder click = NewEventTrackerUtils.with(view.getContext()).pageElSn(2008214).click();
        if (conversation.getRemindType() == 1) {
            z = true;
        } else {
            z = false;
        }
        click.append("shield_conversation", z).append("type", 1).append("unread_count", conversation.getAllUnreadCount()).track();
        com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 62, 1);
        if (conversation.getAllUnreadCount() > 0) {
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 63, 1);
        }
    }

    public static void e(View view, Conversation conversation) {
        int i;
        if (conversation != null && !TextUtils.isEmpty(conversation.getUid())) {
            JSONObject jSONObject = new JSONObject();
            ForwardProps forwardProps = new ForwardProps("moments_chat.html");
            forwardProps.setType("pdd_moments_chat_new");
            try {
                jSONObject.put("other_scid", conversation.getUid());
                jSONObject.put("display_name", conversation.getNickName());
                jSONObject.put("avatar", conversation.getLogo());
            } catch (Exception e) {
                a.c("ConversationClickHelper", "clickMomentsConversation " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
            forwardProps.setProps(jSONObject.toString());
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(view.getContext()).pageElSn(4376506).append("scid", conversation.getUid());
            if (conversation.getAllUnreadCount() > 0) {
                i = 1;
            } else {
                i = 0;
            }
            Map<String, String> track = append.append("state", i).append("unread_count", conversation.getAllUnreadCount()).append("type", 0).click().track();
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 69, 1);
            if (conversation.getAllUnreadCount() > 0) {
                com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 70, 1);
            }
            com.xunmeng.pinduoduo.router.e.a(view.getContext(), forwardProps, track);
        }
    }

    public static void f(View view, Conversation conversation) {
        int i;
        if (conversation != null && !TextUtils.isEmpty(conversation.getUid())) {
            JSONObject jSONObject = new JSONObject();
            ForwardProps forwardProps = new ForwardProps("moments_group_chat.html");
            forwardProps.setType("moments_group_chat");
            try {
                jSONObject.put("group_id", conversation.getUid());
                jSONObject.put("display_name", conversation.getNickName());
                jSONObject.put("avatar", conversation.getLogo());
            } catch (Exception e) {
                a.c("ConversationClickHelper", "clickMomentsGroupConversation " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
            forwardProps.setProps(jSONObject.toString());
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(view.getContext()).pageElSn(4376506).append("scgid", Group.encryptId(conversation.getUid()));
            if (conversation.getAllUnreadCount() > 0) {
                i = 1;
            } else {
                i = 0;
            }
            Map<String, String> track = append.append("state", i).append("unread_count", conversation.getAllUnreadCount()).append("type", 1).click().track();
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 69, 1);
            if (conversation.getAllUnreadCount() > 0) {
                com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 70, 1);
            }
            com.xunmeng.pinduoduo.router.e.a(view.getContext(), forwardProps, track);
        }
    }

    public static void g(View view, Conversation conversation) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getUid())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("host_id", conversation.getUid());
                jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_NICKNAME, conversation.getNickName());
                jSONObject.put("avatar", conversation.getLogo());
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            RouterService.getInstance().builder(view.getContext(), "chat_detail_ddmc.html").s(jSONObject).r();
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(30120, 88, 1);
            if (conversation.getAllUnreadCount() > 0) {
                com.xunmeng.pinduoduo.chat.api.foundation.t.a(30120, 89, 1);
            }
        }
    }

    public static void b(View view, MConversation mConversation) {
        MConversation.chatWithMall(view.getContext(), mConversation);
        if (mConversation.isOfficial()) {
            NewEventTrackerUtils.with(view.getContext()).pageElSn(742101).append("shop_unread", mConversation.getUnreadCount()).append("unread_count", mConversation.getUnreadCount()).click().track();
        } else {
            NewEventTrackerUtils.with(view.getContext()).pageElSn(318803).append("mall_id", mConversation.getMallId(com.aimi.android.common.auth.b.g())).append("shop_unread", mConversation.getUnreadCount()).append("unread_count", mConversation.getUnreadCount()).click().track();
        }
        com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 60, 1);
        if (mConversation.getUnreadCount() > 0) {
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 61, 1);
        }
    }
}
