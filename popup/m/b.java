package com.xunmeng.pinduoduo.popup.m;

import android.text.TextUtils;
import com.aimi.android.common.util.p;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.config.DynamicParamConfigMap;
import com.xunmeng.pinduoduo.popup.interfaces.PopupParamModuleService;
import com.xunmeng.pinduoduo.popup.r.g;
import com.xunmeng.pinduoduo.util.ac;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements com.xunmeng.pinduoduo.popup.n.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19453a;

    private Map<String, String> d(List<String> list, String str, boolean z) {
        e c = d.c(new Object[]{list, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f19453a, false, 22665);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            String str2 = (String) V.next();
            String[] k = l.k(str2, "\\.");
            if (k.length != 2) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00074tJ\u0005\u0007%s\u0005\u0007%s", "0", str2, str);
            } else {
                String b = com.xunmeng.pinduoduo.ag.a.d(k[0], z, "Popup").b(k[1]);
                Logger.logD(com.pushsdk.a.d, "\u0005\u00074u0\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", list, b, Boolean.valueOf(z));
                if (l.m(b) >= com.xunmeng.pinduoduo.popup.config.b.f().a()) {
                    g.d(str2, str);
                } else if (!TextUtils.isEmpty(b)) {
                    l.I(hashMap, str2, b);
                }
            }
        }
        return hashMap;
    }

    private Map<String, String> e(List<String> list, String str) {
        e c = d.c(new Object[]{list, str}, this, f19453a, false, 22667);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        if (p.f1125a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074uP", "0");
            return hashMap;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            String str2 = (String) V.next();
            long currentTimeMillis = System.currentTimeMillis();
            Map<String, String> map = ((PopupParamModuleService) Router.build(str2).getModuleService(PopupParamModuleService.class)).get(str);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (currentTimeMillis2 >= com.xunmeng.pinduoduo.popup.config.b.f().b()) {
                g.e(str2, str, String.valueOf(currentTimeMillis2));
            }
            if (ac.c(map)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074v6\u0005\u0007%s", "0", str2);
            } else {
                for (String str3 : map.keySet()) {
                    String str4 = (String) l.h(map, str3);
                    if (!TextUtils.isEmpty(str4)) {
                        if (l.m(str4) >= com.xunmeng.pinduoduo.popup.config.b.f().a()) {
                            g.f(str3, str, str2);
                        } else {
                            l.I(hashMap, str3, str4);
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.popup.n.a
    public Map<String, Object> b(com.xunmeng.pinduoduo.popup.s.a aVar) {
        e c = d.c(new Object[]{aVar}, this, f19453a, false, 22663);
        if (c.f1422a) {
            return (Map) c.b;
        }
        String pageSn = aVar.getPageSn();
        HashMap hashMap = new HashMap();
        Iterator V = l.V(com.xunmeng.pinduoduo.popup.config.b.c().getAppContext(pageSn));
        while (V.hasNext()) {
            String str = (String) V.next();
            Object b = com.xunmeng.pinduoduo.popup.u.a.b.b(str, aVar);
            if (b != null) {
                l.I(hashMap, str, b);
            }
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.popup.n.a
    public Map<String, Object> c(com.xunmeng.pinduoduo.popup.s.a aVar) {
        e c = d.c(new Object[]{aVar}, this, f19453a, false, 22664);
        if (c.f1422a) {
            return (Map) c.b;
        }
        String pageSn = aVar.getPageSn();
        HashMap hashMap = new HashMap();
        DynamicParamConfigMap c2 = com.xunmeng.pinduoduo.popup.config.b.c();
        List<String> businessContext = c2.getBusinessContext(pageSn);
        hashMap.putAll(d(c2.getMMKV(pageSn), pageSn, false));
        hashMap.putAll(d(c2.getMultiProcessMMKV(pageSn), pageSn, true));
        hashMap.putAll(e(c2.getModuleService(pageSn), pageSn));
        Iterator V = l.V(businessContext);
        while (V.hasNext()) {
            String str = (String) V.next();
            Object b = com.xunmeng.pinduoduo.popup.u.a.b.b(str, aVar);
            if (b != null) {
                l.I(hashMap, str, b);
            }
        }
        return hashMap;
    }
}
