package com.xunmeng.pinduoduo.vita.adapter.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.e;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.util.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements com.xunmeng.pinduoduo.arch.vita.e, MessageReceiver {
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final List<e.a> g = new ArrayList();

    @Override // com.xunmeng.pinduoduo.arch.vita.e
    public boolean a() {
        return this.f.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.e
    public void c(e.a aVar) {
        this.g.add(aVar);
    }

    public void d(boolean z) {
        if (this.f.compareAndSet(!z, z)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075x3\u0005\u0007%s", "0", Boolean.valueOf(z));
            Iterator V = l.V(new ArrayList(this.g));
            while (V.hasNext()) {
                e.a aVar = (e.a) V.next();
                if (aVar == null) {
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().e("nullFgdListener");
                    return;
                }
                aVar.a(z);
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
        int i = l.i(str);
        if (i != -2008640565) {
            if (i == -844089281 && l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                c = 0;
            }
        } else if (l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
            c = 1;
        }
        if (c != 0) {
            if (c == 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075xk", "0");
                d(false);
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xj", "0");
        d(true);
    }

    public d() {
        if (!z.b()) {
            MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
            h.b(new h.a(this) { // from class: com.xunmeng.pinduoduo.vita.adapter.c.e
                private final d b;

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
        com.xunmeng.pinduoduo.app_status.c.c(new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.vita.adapter.c.d.1
            @Override // com.aimi.android.common.g.a
            public void onAppBackground() {
                d.this.d(false);
            }

            @Override // com.aimi.android.common.g.a
            public void onAppFront() {
                d.this.d(true);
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

    @Override // com.xunmeng.pinduoduo.arch.vita.e
    public boolean b() {
        return com.xunmeng.pinduoduo.arch.vita.f.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(boolean z) {
        d(z);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xB\u0005\u0007%s", "0", this.f);
    }
}
