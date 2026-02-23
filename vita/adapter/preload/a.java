package com.xunmeng.pinduoduo.vita.adapter.preload;

import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.utils.o;
import com.xunmeng.pinduoduo.vita.adapter.preload.PreLoadResourceInfo;
import com.xunmeng.pinduoduo.vita.patch.b.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a d;
    private Map<String, PreLoadResourceInfo> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, long j, String str2, IFetcherListener.UpdateResult updateResult, String str3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075z5\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, updateResult.name(), str3);
        c.c(str, str2, "finish", g(updateResult.name()), System.currentTimeMillis() - j);
    }

    public static a a() {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        return d;
    }

    public void b(final String str) {
        Map<String, PreLoadResourceInfo> map = this.e;
        if (map != null && !map.isEmpty()) {
            PreLoadResourceInfo preLoadResourceInfo = (PreLoadResourceInfo) l.h(this.e, str);
            if (preLoadResourceInfo == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075yg", "0");
                return;
            }
            List<PreLoadResourceInfo.PreLoadComponentInfo> componentInfos = preLoadResourceInfo.getComponentInfos();
            if (componentInfos != null && !componentInfos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator V = l.V(componentInfos);
                while (V.hasNext()) {
                    PreLoadResourceInfo.PreLoadComponentInfo preLoadComponentInfo = (PreLoadResourceInfo.PreLoadComponentInfo) V.next();
                    if (preLoadComponentInfo == null) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00075yz", "0");
                    } else {
                        String expKey = preLoadComponentInfo.getExpKey();
                        String compName = preLoadComponentInfo.getCompName();
                        if (d.b(expKey)) {
                            arrayList.add(compName);
                            c.a(str, compName, GestureAction.ACTION_START);
                            Logger.logW(com.pushsdk.a.d, "\u0005\u00075yA\u0005\u0007%s\u0005\u0007%s", "0", expKey, compName);
                        } else if (l.R(Boolean.TRUE.toString(), AbTest.optional().c(expKey, "false"))) {
                            arrayList.add(compName);
                            c.a(str, compName, GestureAction.ACTION_START);
                        }
                    }
                }
                final long currentTimeMillis = System.currentTimeMillis();
                com.xunmeng.pinduoduo.arch.vita.b.a.d().v().d(new com.xunmeng.pinduoduo.arch.vita.model.d(new IFetcherListener(this, str, currentTimeMillis) { // from class: com.xunmeng.pinduoduo.vita.adapter.preload.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a f25236a;
                    private final String b;
                    private final long c;

                    @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
                    public void d(String str2, IFetcherListener.UpdateResult updateResult, String str3) {
                        this.f25236a.c(this.b, this.c, str2, updateResult, str3);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25236a = this;
                        this.b = str;
                        this.c = currentTimeMillis;
                    }

                    @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
                    public void e(IFetcherListener.a aVar) {
                        com.xunmeng.pinduoduo.arch.vita.c.a(this, aVar);
                    }
                }, false, currentTimeMillis, 4, arrayList, false, null));
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075yy\u0005\u0007%s", "0", componentInfos);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075yf\u0005\u0007%s", "0", this.e);
    }

    private a() {
        f();
    }

    private void f() {
        String configuration = Configuration.getInstance().getConfiguration("component.prefetch_component_info", com.pushsdk.a.d);
        if (d.b(configuration)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075xC", "0");
            return;
        }
        Map<String, PreLoadResourceInfo> map = (Map) o.c(configuration, new TypeToken<Map<String, PreLoadResourceInfo>>() { // from class: com.xunmeng.pinduoduo.vita.adapter.preload.a_4$1
        }.getType());
        this.e = map;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xQ\u0005\u0007%s", "0", map);
    }

    private String g(String str) {
        char c;
        int i = l.i(str);
        if (i != -1149187101) {
            if (i != 2150174) {
                if (i == 1918489863 && l.R(str, "NO_UPDATE")) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (l.R(str, "FAIL")) {
                    c = 1;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "SUCCESS")) {
                c = 2;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    return com.pushsdk.a.d;
                }
                return "1";
            }
            return "0";
        }
        return "2";
    }
}
