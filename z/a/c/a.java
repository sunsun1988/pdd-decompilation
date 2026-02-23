package com.xunmeng.pinduoduo.z.a.c;

import cc.suitalk.ipcinvoker.tools.a;
import com.android.efix.e;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.h;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements a.InterfaceC0061a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26283a;
    private static final AtomicBoolean g = new AtomicBoolean(false);
    private static final MessageReceiver h = d.f26285a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i() {
        if (com.android.efix.d.c(new Object[0], null, f26283a, true, 22219).f1422a) {
            return;
        }
        MessageCenter.getInstance().register(h, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
        h.b(c.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f26283a, true, 22220).f1422a) {
            return;
        }
        AtomicBoolean atomicBoolean = g;
        atomicBoolean.compareAndSet(!z ? 1 : 0, z);
        cc.suitalk.ipcinvoker.tools.d.e("IPC.AppStatusGetterImpl", "getAppForegroundStatus, isAppForeground: %b.", Boolean.valueOf(atomicBoolean.get()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, null, f26283a, true, 22227).f1422a) {
            return;
        }
        if (l.R(BotMessageConstants.APP_GO_TO_FRONT, message0.name)) {
            g.compareAndSet(false, true);
        } else if (l.R(BotMessageConstants.APP_GO_TO_BACK, message0.name)) {
            g.compareAndSet(true, false);
        }
        cc.suitalk.ipcinvoker.tools.d.e("IPC.AppStatusGetterImpl", "onAppStatusChanged, isAppForeground: %b.", Boolean.valueOf(g.get()));
    }

    @Override // cc.suitalk.ipcinvoker.tools.a.InterfaceC0061a
    public boolean b() {
        e c = com.android.efix.d.c(new Object[0], this, f26283a, false, 22216);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (cc.suitalk.ipcinvoker.e.f()) {
            return !com.aimi.android.common.g.c.f().g();
        }
        return g.get();
    }

    @Override // cc.suitalk.ipcinvoker.tools.a.InterfaceC0061a
    public String c() {
        e c = com.android.efix.d.c(new Object[0], this, f26283a, false, 22217);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.aimi.android.common.build.b.s();
    }

    public a() {
        HandlerBuilder.shareHandler(ThreadBiz.BS).post("IPCInvoker#registerAppStatus", b.f26284a);
    }
}
