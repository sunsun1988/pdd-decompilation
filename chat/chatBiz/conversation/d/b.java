package com.xunmeng.pinduoduo.chat.chatBiz.conversation.d;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static Set<String> e = new HashSet();
    private static Map<String, Integer> f = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d() {
        e.clear();
        f.clear();
    }

    public static void c() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "ConversationTrackDataManager#clear", c.f10304a);
    }

    public static Set<String> a() {
        return e;
    }

    public static Map<String, Integer> b() {
        return f;
    }
}
