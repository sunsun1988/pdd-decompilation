package com.xunmeng.pinduoduo.chat.service.init;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.chat.api.service.IChatService;
import com.xunmeng.pinduoduo.chat.unifylayer.util.ChatStorageType;
import com.xunmeng.pinduoduo.home.api.IHome;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ChatServiceImpl implements IChatService {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$register$0$ChatServiceImpl(int i) {
        a.C0390a g;
        if (i == 3 && (g = com.xunmeng.pinduoduo.app_badge.a.g("badge_message_box")) != null) {
            g.c(g.g());
        }
    }

    private void registerActions() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732v", "0");
        if (com.xunmeng.pinduoduo.chat.foundation.utils.d.o()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000732w", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.IChatService
    public void computeMallUnreadCount() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732u", "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatServiceImpl#computeMallUnreadCount", h.f12832a);
    }

    private long deleteFiles(ChatStorageType chatStorageType) {
        File[] listFiles;
        File file = new File(com.xunmeng.pinduoduo.chat.unifylayer.util.a.e(chatStorageType));
        long j = 0;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length != 0) {
            for (File file2 : listFiles) {
                if (!file2.isDirectory() && com.xunmeng.pinduoduo.aop_defensor.l.G(file2)) {
                    long length = file2.length();
                    if (com.xunmeng.pinduoduo.chat.unifylayer.util.a.j(file2)) {
                        j += length;
                    }
                }
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$computeMallUnreadCount$1$ChatServiceImpl() {
        try {
            if (com.aimi.android.common.auth.b.K()) {
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_chat_add_init_task_5370", true)) {
                    APPChatInitTask.a();
                }
                com.xunmeng.pinduoduo.chat.mallsdk.i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).f();
                com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            }
        } catch (Exception e) {
            PLog.w("PDD.ChatServiceImpl", "asyncSendUnreadMallMessageCount ", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.IChatService
    public int clearCacheWhenNotChat() {
        PageStack pageStack;
        boolean z = true;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_clear_cache_when_not_in_chat_5890", true)) {
            List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(b) > 0 && (pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, com.xunmeng.pinduoduo.aop_defensor.l.u(b) - 1)) != null && pageStack.page_type != null && (TextUtils.equals(pageStack.page_type, "chat") || TextUtils.equals(pageStack.page_type, "mall_chat") || TextUtils.equals(pageStack.page_type, "official_chat") || TextUtils.equals(pageStack.page_type, "moments_group_chat") || TextUtils.equals(pageStack.page_type, "pdd_moments_chat_new"))) {
                z = false;
            }
            if (z) {
                return clearChatCache();
            }
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.IChatService
    public int clearChatCache() {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_clear_chat_cache_5840", true)) {
            return 0;
        }
        return (int) (((int) (0 + deleteFiles(ChatStorageType.IMAGE))) + deleteFiles(ChatStorageType.VIDEO));
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.IChatService
    public void register() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_set_badge_when_homeActivity_change_5930", true)) {
            IHome.d.f16338a.addHomeOnStartListener(g.b);
        }
        registerActions();
    }
}
