package com.xunmeng.pinduoduo.timeline.momentchat.c;

import android.content.Context;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.momentchat.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0907a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f23777a = new a();
    }

    public boolean b(Context context, String str, String str2) {
        PLog.logI("Pdd.MessageOperateHelper", "sendTextMessage, scid: " + str + " content: " + str2, "0");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str2);
        jsonObject.addProperty("type", (Number) 0);
        return j.a().b(context, 0, com.xunmeng.pinduoduo.timeline.extension.b.b.b(), str, jsonObject);
    }

    public static boolean c(Context context, FriendInfo friendInfo, String str) {
        return j.a().c(context, friendInfo, str);
    }

    public static a a() {
        return C0907a.f23777a;
    }
}
