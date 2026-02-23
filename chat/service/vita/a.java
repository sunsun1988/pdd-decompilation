package com.xunmeng.pinduoduo.chat.service.vita;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private static final List<String> e = new ArrayList<String>() { // from class: com.xunmeng.pinduoduo.chat.service.vita.ChatVitaManager$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            add("com.xunmeng.pinduoduo.chatEmotions");
            add("com.xunmeng.pinduoduo.emoji");
        }
    };
    private List<String> f = Collections.synchronizedList(new ArrayList());
    private boolean g = !com.aimi.android.common.g.c.f().g();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void d() {
        synchronized (this) {
            final List<String> i = i();
            if (l.u(i) != 0 && this.g) {
                m.a(k.a(), new com.xunmeng.pinduoduo.chat.api.foundation.c(this, i) { // from class: com.xunmeng.pinduoduo.chat.service.vita.c

                    /* renamed from: a  reason: collision with root package name */
                    private final a f12864a;
                    private final List b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f12864a.b(this.b, (k) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12864a = this;
                        this.b = i;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void o() {
        this.g = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void p() {
        this.g = false;
    }

    private List<String> i() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List<String> list = e;
            if (i < l.u(list)) {
                if (!this.f.contains(l.y(list, i))) {
                    arrayList.add((String) l.y(list, i));
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(List list, k kVar) {
        kVar.l(list, new IFetcherListener(this) { // from class: com.xunmeng.pinduoduo.chat.service.vita.d

            /* renamed from: a  reason: collision with root package name */
            private final a f12865a;

            @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
            public void d(String str, IFetcherListener.UpdateResult updateResult, String str2) {
                this.f12865a.c(str, updateResult, str2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12865a = this;
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
            public void e(IFetcherListener.a aVar) {
                com.xunmeng.pinduoduo.arch.vita.c.a(this, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, IFetcherListener.UpdateResult updateResult, String str2) {
        if (updateResult != IFetcherListener.UpdateResult.FAIL) {
            this.f.add(str);
        }
    }

    public void a() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatVitaManager#initVitaComponent", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.service.vita.b

            /* renamed from: a  reason: collision with root package name */
            private final a f12863a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12863a.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12863a = this;
            }
        });
    }
}
