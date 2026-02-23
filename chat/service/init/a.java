package com.xunmeng.pinduoduo.chat.service.init;

import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static volatile boolean f;

    public static synchronized void a() {
        synchronized (a.class) {
            if (f) {
                return;
            }
            f = true;
            if (com.xunmeng.pinduoduo.rich.emoji.i.f19949a) {
                com.xunmeng.pinduoduo.rich.emoji.i.j();
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_init_voip_5970", true)) {
                com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.c.a.a();
            }
            ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "ChatBizInit#momentsMigrate", b.f12827a, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
            ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "ChatBizInit#init", c.f12828a, 30000L);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_init_fts_6330", false)) {
                ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "moments_group_fts", d.f12829a, 5000L);
            }
            ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "ChatBizInit#logisticDoctorUnreadInit", e.f12830a, 5000L);
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatBizInit#msgBoxAllConv", f.f12831a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_init_msgbox_conv_6330", false)) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(8)).k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_init_logistics_mark_read_6330", false)) {
            com.xunmeng.pinduoduo.chat.service.init.oninit.b.a();
        }
        com.xunmeng.pinduoduo.chat.newChat.a.a.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_migrate_6330", false)) {
            com.xunmeng.pinduoduo.chat.service.init.oninit.g.a();
        }
    }
}
