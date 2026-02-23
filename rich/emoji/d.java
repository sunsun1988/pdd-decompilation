package com.xunmeng.pinduoduo.rich.emoji;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.rich.emoji.EmojiEntity;
import com.xunmeng.pinduoduo.rich.emoji.i;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public volatile Map<String, EmojiEntity.Emoji> f19943a;
    private String l;
    private String m;
    private a n;
    private volatile boolean p;
    private boolean k = AbTest.instance().isFlowControl("ab_rich_update_emoji_ontime_4890", true);
    private List<i.a> o = new ArrayList();

    private void q(final String str) {
        if (this.k) {
            com.xunmeng.pinduoduo.arch.vita.k.a().q(new c() { // from class: com.xunmeng.pinduoduo.rich.emoji.d.1
                @Override // com.xunmeng.pinduoduo.rich.emoji.c, com.xunmeng.pinduoduo.arch.vita.k.b
                public void f(String str2) {
                    if (TextUtils.equals(str2, str)) {
                        d.this.f19943a = null;
                        d.this.f();
                        String str3 = "app_rich_update_component_" + str;
                        MessageCenter.getInstance().send(new Message0(str3));
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074G7\u0005\u0007%s\u0005\u0007%s", "0", str2, str3);
                    }
                }
            });
        }
    }

    private void r(boolean z, i.a aVar) {
        if (this.f19943a != null) {
            if (aVar != null) {
                aVar.a();
                return;
            }
            return;
        }
        PLog.logI("rich.EmojiGetter", "initComponent asyncUpdate is " + z + ", componentUpdating is " + this.p, "0");
        if (!z) {
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "EmojiGetter#updateAsyncRunnable", new Runnable(this) { // from class: com.xunmeng.pinduoduo.rich.emoji.e

                /* renamed from: a  reason: collision with root package name */
                private final d f19945a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19945a.j();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19945a = this;
                }
            });
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Fz", "0");
        } else if (this.f19943a == null) {
            if (aVar != null) {
                this.o.add(aVar);
            }
            if (this.f19943a == null && !this.p) {
                this.p = true;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074FA", "0");
                ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "EmojiGetter#updateComponentRunnable", new Runnable(this) { // from class: com.xunmeng.pinduoduo.rich.emoji.f

                    /* renamed from: a  reason: collision with root package name */
                    private final d f19946a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f19946a.h();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19946a = this;
                    }
                });
            }
        } else {
            PLog.logI("rich.EmojiGetter", "initComponent emojiMap size is " + com.xunmeng.pinduoduo.aop_defensor.l.M(this.f19943a), "0");
        }
    }

    public void e(i.a aVar) {
        r(i.f19949a, aVar);
    }

    public void f() {
        r(i.f19949a, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        this.f19943a = b.a(this.l, this.m);
        this.p = false;
        if (com.xunmeng.pinduoduo.rich.d.b.c()) {
            com.xunmeng.pinduoduo.rich.d.a.c(this.f19943a);
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "EmojiGetter#updateTextRunnable", new Runnable(this) { // from class: com.xunmeng.pinduoduo.rich.emoji.g

            /* renamed from: a  reason: collision with root package name */
            private final d f19947a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19947a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19947a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        if (this.f19943a != null && com.xunmeng.pinduoduo.aop_defensor.l.M(this.f19943a) > 0) {
            PLog.logI("rich.EmojiGetter", "initComponent updateEmoji success updateEmoji listeners size is " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) + ",emojiSize is " + com.xunmeng.pinduoduo.aop_defensor.l.M(this.f19943a), "0");
            o.f();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.o);
            while (V.hasNext()) {
                i.a aVar = (i.a) V.next();
                if (aVar != null) {
                    aVar.a();
                }
            }
            this.o.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j() {
        this.f19943a = b.a(this.l, this.m);
    }

    public d(a aVar) {
        this.n = aVar;
        this.l = aVar.f19942a;
        this.m = aVar.b;
        q(aVar.f19942a);
    }

    public String b(String str) {
        EmojiEntity.Emoji emoji;
        f();
        if (this.f19943a == null || (emoji = (EmojiEntity.Emoji) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f19943a, str)) == null) {
            return null;
        }
        return emoji.path;
    }

    public boolean c(String str) {
        return !TextUtils.isEmpty(b(str));
    }

    public List<EmojiEntity.Emoji> d() {
        f();
        ArrayList arrayList = new ArrayList();
        if (this.f19943a != null && !this.f19943a.values().isEmpty()) {
            for (EmojiEntity.Emoji emoji : this.f19943a.values()) {
                if (emoji != null && emoji.forbiddenInput != 1 && emoji.valid()) {
                    arrayList.add(emoji);
                }
            }
        }
        return arrayList;
    }

    public boolean g(i.a aVar) {
        e(aVar);
        if (this.f19943a != null && !this.f19943a.isEmpty()) {
            return false;
        }
        return true;
    }
}
