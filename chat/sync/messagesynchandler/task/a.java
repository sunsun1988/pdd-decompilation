package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task;

import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private LinkedBlockingQueue<SyncTask> d = new LinkedBlockingQueue<>();

    public boolean a(SyncTask syncTask) {
        try {
            this.d.put(syncTask);
            return true;
        } catch (InterruptedException e) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("SyncSeqBlockingQueue", "put  queue error: " + e.getMessage());
            return false;
        }
    }

    public SyncTask b() {
        try {
            return this.d.take();
        } catch (InterruptedException e) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("SyncSeqBlockingQueue", "take from queue error: " + e.getMessage());
            return null;
        }
    }

    public int c(List<SyncTask> list) {
        return this.d.drainTo(list);
    }
}
