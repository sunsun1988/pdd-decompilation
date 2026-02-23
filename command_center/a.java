package com.xunmeng.pinduoduo.command_center;

import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.command_center.c;
import com.xunmeng.pinduoduo.command_center.internal.CommonResp;
import com.xunmeng.pinduoduo.command_center.internal.command.BaseCommand;
import com.xunmeng.pinduoduo.command_center.internal.response.BaseResp;
import com.xunmeng.pinduoduo.command_center.internal.response.CommandResponse;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13361a;
    public static int b;
    private static Class<? extends c> l;
    private static volatile c m;
    private static volatile a n;
    private final List<BaseCommand> o;
    private final List<Pair<String, b>> p;
    private final List<Pair<String, b>> q;
    private Pair<Integer, c.a> r;

    public static a c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f13361a, true, 21690);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (n == null) {
            synchronized (a.class) {
                if (n == null) {
                    n = new a();
                }
            }
        }
        return n;
    }

    public static c d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f13361a, true, 21696);
        if (c.f1422a) {
            return (c) c.b;
        }
        if (m == null) {
            synchronized (c.class) {
                if (m == null) {
                    m = s();
                    if (m == null) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u000736l", "0");
                        return new d();
                    }
                }
            }
        }
        return m;
    }

    private static c s() {
        Class<? extends c> cls;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f13361a, true, 21695);
        if (c.f1422a) {
            return (c) c.b;
        }
        c cVar = m;
        if (cVar == null && (cls = l) != null) {
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000736e\u0005\u0007%s", "0", cls.getName());
                Constructor<? extends c> declaredConstructor = l.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(new Object[0]);
            } catch (Exception e) {
                Logger.e("CommandCenter", "RcProvider#newInstance fails: ", e);
                return cVar;
            }
        }
        return cVar;
    }

    private void t(final BaseCommand baseCommand, final b bVar) {
        if (com.android.efix.d.c(new Object[]{baseCommand, bVar}, this, f13361a, false, 21700).f1422a || bVar == null) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "CommandCenter#invokeCommandListener", new Runnable() { // from class: com.xunmeng.pinduoduo.command_center.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f13363a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f13363a, false, 21677).f1422a) {
                    return;
                }
                bVar.a(baseCommand);
            }
        });
    }

    private void u(BaseCommand baseCommand, String str) {
        if (com.android.efix.d.c(new Object[]{baseCommand, str}, this, f13361a, false, 21703).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        l.I(hashMap, "callback_data", str);
        l.I(hashMap, "template_id", baseCommand.templateId);
        l.I(hashMap, "command_id", String.valueOf(baseCommand.id));
        l.I(hashMap, "data_version", "0.0.1");
        d().a(10001L, hashMap, null, null);
    }

    private synchronized void v(BaseCommand baseCommand) {
        if (com.android.efix.d.c(new Object[]{baseCommand}, this, f13361a, false, 21705).f1422a) {
            return;
        }
        if (baseCommand != null && baseCommand.templateId != null) {
            if (com.xunmeng.pinduoduo.command_center.internal.a.b(baseCommand.templateId)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000736R\u0005\u0007%s", "0", baseCommand);
                e.b(baseCommand, false);
                Iterator V = l.V(Arrays.asList(this.p, this.q));
                while (V.hasNext()) {
                    Iterator V2 = l.V((List) V.next());
                    while (V2.hasNext()) {
                        Pair pair = (Pair) V2.next();
                        if (pair != null && pair.first != null && l.R((String) pair.first, baseCommand.templateId)) {
                            t(baseCommand, (b) pair.second);
                        }
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000736V", "0");
                return;
            }
            e.b(baseCommand, true);
            d().b(baseCommand);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u000736Q\u0005\u0007%s", "0", baseCommand);
    }

    private List<String> w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13361a, false, 21706);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        try {
            String t = m.j().t("app_connect.cmt_tracker_report_list", "[\n    \"pnm-app-probe\",\n    \"coverage_xqc_header\"\n]");
            if (TextUtils.isEmpty(t)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u000737o", "0");
                return arrayList;
            }
            return (List) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(t, new TypeToken<List<String>>() { // from class: com.xunmeng.pinduoduo.command_center.CommandCenter$3
            }.getType());
        } catch (Exception e) {
            Logger.e("CommandCenter", "getTemplateList exception", e);
            return arrayList;
        }
    }

    public void e(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f13361a, false, 21697).f1422a) {
            return;
        }
        b = i;
        this.r = Pair.create(Integer.valueOf(i), new c.a() { // from class: com.xunmeng.pinduoduo.command_center.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f13362a;

            @Override // com.xunmeng.pinduoduo.command_center.c.a
            public boolean c(String str, int i2) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i2)}, this, f13362a, false, 21676);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (i2 != a.b) {
                    return false;
                }
                return a.this.j(str);
            }
        });
    }

    public synchronized void g(String str, b bVar) {
        if (com.android.efix.d.c(new Object[]{str, bVar}, this, f13361a, false, 21698).f1422a) {
            return;
        }
        this.p.add(Pair.create(str, bVar));
    }

    public synchronized void h(String str, b bVar) {
        if (com.android.efix.d.c(new Object[]{str, bVar}, this, f13361a, false, 21699).f1422a) {
            return;
        }
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            BaseCommand baseCommand = (BaseCommand) V.next();
            if (baseCommand != null && baseCommand.templateId != null && l.R(baseCommand.templateId, str)) {
                t(baseCommand, bVar);
            }
        }
        this.q.add(Pair.create(str, bVar));
    }

    public void i(BaseCommand baseCommand, String str) {
        if (com.android.efix.d.c(new Object[]{baseCommand, str}, this, f13361a, false, 21702).f1422a) {
            return;
        }
        if (w().contains(baseCommand.templateId)) {
            u(baseCommand, str);
        } else {
            k(BaseResp.createJsonResp(com.xunmeng.pinduoduo.arch.config.internal.util.a.a(str), baseCommand));
        }
    }

    public synchronized boolean j(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f13361a, false, 21704);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List fromJson2List = JSONFormatUtils.fromJson2List(str, BaseCommand.class);
        if (l.u(fromJson2List) > 0) {
            this.o.addAll(fromJson2List);
        }
        Iterator V = l.V(fromJson2List);
        while (V.hasNext()) {
            v((BaseCommand) V.next());
        }
        return true;
    }

    public void k(final BaseResp baseResp) {
        String str;
        if (com.android.efix.d.c(new Object[]{baseResp}, this, f13361a, false, 21707).f1422a || baseResp == null) {
            return;
        }
        CommandResponse create = CommandResponse.create(baseResp);
        StringBuilder sb = new StringBuilder();
        if (com.xunmeng.pinduoduo.bridge.a.k()) {
            str = "https://apiv2.hutaojie.com";
        } else {
            str = "https://meta.pinduoduo.com";
        }
        sb.append(str);
        sb.append("/api/one/userdata");
        String sb2 = sb.toString();
        String a2 = com.xunmeng.pinduoduo.arch.config.internal.util.a.a(create);
        Logger.logI("CommandCenter", "Resp to remote. " + a2, "0");
        QuickCall.n(sb2).r(a2).w(3).L().w(new QuickCall.b<CommonResp>() { // from class: com.xunmeng.pinduoduo.command_center.a.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f13364a;

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                if (com.android.efix.d.c(new Object[]{iOException}, this, f13364a, false, 21689).f1422a) {
                    return;
                }
                Logger.e("CommandCenter", "respToRemote error. ", iOException);
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(f<CommonResp> fVar) {
                if (com.android.efix.d.c(new Object[]{fVar}, this, f13364a, false, 21678).f1422a) {
                    return;
                }
                if (fVar == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u0007369", "0");
                } else if (!fVar.c()) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u000736a\u0005\u0007%s", "0", fVar.i());
                } else {
                    CommonResp h = fVar.h();
                    if (h == null) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u000736b", "0");
                    } else if (h.errorCode != 1000000) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u000736c\u0005\u0007%s", "0", h.errorMessage);
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000736d\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(baseResp.commandId));
                    }
                }
            }
        });
    }

    private static void x() {
        l = com.xunmeng.pinduoduo.command_center_stub.a.class;
    }

    private a() {
        m = s();
        this.p = Collections.synchronizedList(new ArrayList());
        this.q = Collections.synchronizedList(new ArrayList());
        this.o = new ArrayList();
        y();
    }

    static {
        x();
    }

    private void y() {
    }

    public Pair<Integer, c.a> f() {
        return this.r;
    }
}
