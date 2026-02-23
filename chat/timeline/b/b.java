package com.xunmeng.pinduoduo.chat.timeline.b;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.sendmsgmodel.SendMessageBean;
import com.xunmeng.pinduoduo.chat.newChat.init.g;
import com.xunmeng.pinduoduo.chat.timeline.config.MomentsChatConfig;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static synchronized void b() {
        synchronized (b.class) {
            g.a();
        }
    }

    public static boolean e(Context context, FriendInfo friendInfo, String str) {
        if (friendInfo != null && com.aimi.android.common.auth.b.K() && !TextUtils.isEmpty(str)) {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty(GroupMemberFTSPO.UID, friendInfo.getScid());
            jsonObject2.addProperty("avatar", friendInfo.getAvatar());
            jsonObject2.addProperty(LiveChatRichSpan.CONTENT_TYPE_NICKNAME, friendInfo.getNickname());
            jsonObject2.addProperty("link_url", new Uri.Builder().path("timeline_user_profile.html").appendQueryParameter("other_scid", friendInfo.getScid()).appendQueryParameter("display_name", friendInfo.getDisplayName()).appendQueryParameter("avatar", friendInfo.getAvatar()).appendQueryParameter("soc_from", String.valueOf(10108)).appendQueryParameter("share_from_scid", com.xunmeng.pinduoduo.timeline.extension.b.b.b()).build().toString());
            jsonObject.add("info", jsonObject2);
            return c(context, 59, com.xunmeng.pinduoduo.timeline.extension.b.b.b(), str, jsonObject);
        }
        return false;
    }

    public static void f(String str, Message message) {
        if (message != null && com.aimi.android.common.auth.b.K()) {
            b();
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str).c().t(message);
        }
    }

    public static void a() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MomentsChatSdkUtils#sync", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.timeline.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.aimi.android.common.auth.b.K()) {
                    b.b();
                    com.xunmeng.pinduoduo.chat.datasdk.sync.b.e(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(1));
                    com.xunmeng.pinduoduo.chat.datasdk.sync.b.e(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6));
                }
            }
        });
    }

    public static boolean c(Context context, final int i, final String str, final String str2, final JsonObject jsonObject) {
        if (!com.aimi.android.common.auth.b.K()) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_chat_check_login));
            return false;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "sendMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.timeline.b.b.2
            @Override // java.lang.Runnable
            public void run() {
                b.b();
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a.a(MomentsChatConfig.a(), i, str, str2, jsonObject);
            }
        });
        return true;
    }

    public static <T> boolean d(Context context, final SendMessageBean.ExternalSendMessageModel<T> externalSendMessageModel) {
        if (!com.aimi.android.common.auth.b.K()) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_chat_check_login));
            return false;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "sendMessage", new Runnable(externalSendMessageModel) { // from class: com.xunmeng.pinduoduo.chat.timeline.b.c

            /* renamed from: a  reason: collision with root package name */
            private final SendMessageBean.ExternalSendMessageModel f12913a;

            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a.b(MomentsChatConfig.a(), this.f12913a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12913a = externalSendMessageModel;
            }
        });
        return true;
    }

    public static String g(final String str) {
        return (String) m.b.a(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str)).g(d.f12914a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.timeline.b.e

            /* renamed from: a  reason: collision with root package name */
            private final String f12915a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String selfUserId;
                selfUserId = ((ISDKOpenPoint) obj).getSelfUserId(this.f12915a);
                return selfUserId;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12915a = str;
            }
        }).c(com.pushsdk.a.d);
    }
}
