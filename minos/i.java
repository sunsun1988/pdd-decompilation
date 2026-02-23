package com.xunmeng.pinduoduo.minos;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.minos.v2.b;
import com.xunmeng.pinduoduo.util.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i implements MessageReceiver, b.InterfaceC0737b {
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final List<b.InterfaceC0737b.a> g = new ArrayList();

    @Override // com.xunmeng.pinduoduo.minos.v2.b.InterfaceC0737b
    public boolean a() {
        return this.f.get();
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.b.InterfaceC0737b
    public void b(b.InterfaceC0737b.a aVar) {
        synchronized (this.g) {
            this.g.add(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.b.InterfaceC0737b
    public void c(b.InterfaceC0737b.a aVar) {
        synchronized (this.g) {
            this.g.remove(aVar);
        }
    }

    public void d(boolean z) {
        if (this.f.compareAndSet(!z, z)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000740N\u0005\u0007%s", "0", Boolean.valueOf(z));
            synchronized (this.g) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.g));
                while (V.hasNext()) {
                    b.InterfaceC0737b.a aVar = (b.InterfaceC0737b.a) V.next();
                    if (aVar != null) {
                        aVar.a(z);
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (TextUtils.isEmpty(message0.name)) {
            return;
        }
        String str = message0.name;
        char c = 65535;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -2008640565) {
            if (i == -844089281 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                c = 0;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
            c = 1;
        }
        if (c != 0) {
            if (c == 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000740I", "0");
                d(false);
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000740H", "0");
        d(true);
    }

    public i() {
        if (!com.xunmeng.pinduoduo.arch.config.internal.util.c.f8232a) {
            MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
            com.xunmeng.pinduoduo.util.h.b(new h.a(this) { // from class: com.xunmeng.pinduoduo.minos.j
                private final i b;

                @Override // com.xunmeng.pinduoduo.util.h.a
                public void a(boolean z) {
                    this.b.e(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.app_status.c.c(new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.minos.i.1
            @Override // com.aimi.android.common.g.a
            public void onAppBackground() {
                i.this.d(false);
            }

            @Override // com.aimi.android.common.g.a
            public void onAppFront() {
                i.this.d(true);
            }

            @Override // com.aimi.android.common.g.a
            public void onAppExit() {
                com.aimi.android.common.g.b.c(this);
            }

            @Override // com.aimi.android.common.g.a
            public void onAppStart() {
                com.aimi.android.common.g.b.a(this);
            }
        });
        d(com.xunmeng.pinduoduo.app_status.c.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(boolean z) {
        d(z);
        Logger.logI("Minos.Foreground", "isAppOnForeground is " + this.f, "0");
    }
}
