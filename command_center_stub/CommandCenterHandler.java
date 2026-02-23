package com.xunmeng.pinduoduo.command_center_stub;

import android.util.Pair;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.basiccomponent.titan.push.b;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.command_center.c;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
@TitanHandler(biztypes = {10032}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = true)
/* loaded from: classes.dex */
public class CommandCenterHandler implements b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13367a;
    private static final Object c = new Object();
    private static final AtomicBoolean d = new AtomicBoolean(false);

    public static void b() {
        if (d.c(new Object[0], null, f13367a, true, 21686).f1422a) {
            return;
        }
        AtomicBoolean atomicBoolean = d;
        if (!atomicBoolean.get()) {
            synchronized (c) {
                if (!atomicBoolean.get()) {
                    com.xunmeng.pinduoduo.command_center.a.c().e(10032);
                    atomicBoolean.set(true);
                }
            }
        }
    }

    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        e c2 = d.c(new Object[]{titanPushMessage}, this, f13367a, false, 21688);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (titanPushMessage == null) {
            return true;
        }
        Pair<Integer, c.a> f = com.xunmeng.pinduoduo.command_center.a.c().f();
        if (p.b((Integer) f.first) != titanPushMessage.bizType) {
            return false;
        }
        if (f.second != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007364\u0005\u0007%s", "0", titanPushMessage.msgBody);
            ((c.a) f.second).c(titanPushMessage.msgBody, titanPushMessage.bizType);
        }
        return true;
    }

    public CommandCenterHandler() {
        b();
    }
}
