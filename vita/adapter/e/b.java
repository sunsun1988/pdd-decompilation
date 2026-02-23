package com.xunmeng.pinduoduo.vita.adapter.e;

import android.support.v4.util.Pair;
import android.text.TextUtils;
import com.aimi.android.common.build.SoBuildInfo;
import com.aimi.android.common.util.so.f;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.n;
import com.xunmeng.pinduoduo.arch.vita.n.s;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.fastjs.main.h;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements k.b, k.d {
    public static com.android.efix.a b;
    Map<String, SoBuildInfo> i = new HashMap();

    private boolean m(LocalComponentInfo localComponentInfo, SoBuildInfo soBuildInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{localComponentInfo, soBuildInfo}, this, b, false, 18222);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (localComponentInfo != null && soBuildInfo != null) {
            String str = localComponentInfo.version;
            String str2 = soBuildInfo.version;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.equals(str, str2)) {
                return false;
            }
            String[] k = l.k(str, "\\.");
            String[] k2 = l.k(str2, "\\.");
            if (k.length >= 2 && k2.length >= 2) {
                for (int i = 0; i < 2; i++) {
                    int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(k[i]);
                    int a3 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(k2[i]);
                    if (a2 != a3) {
                        if (a2 <= a3) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void k(String str) {
        SoBuildInfo soBuildInfo;
        if (!com.android.efix.d.c(new Object[]{str}, this, b, false, 18236).f1422a && this.i.containsKey(str) && (soBuildInfo = (SoBuildInfo) l.h(this.i, str)) != null) {
            com.xunmeng.pinduoduo.dynamic_so.d.d(soBuildInfo.uniqueName, soBuildInfo.version);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.d
    public void a(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, b, false, 18229).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075z3\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
        if (i == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075zi\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", com.xunmeng.pinduoduo.arch.vita.b.a.g().c("com.xunmeng.pinduoduo.android.config"), com.xunmeng.pinduoduo.arch.vita.b.a.g().c("com.xunmeng.pinduoduo.mobile-group"), com.xunmeng.pinduoduo.arch.vita.b.a.g().c("com.xunmeng.pinduoduo"));
            ThreadPool.getInstance().computeTask(ThreadBiz.BS, "ComponentTaskManagerVitaImpl#onVitaInit", new a());
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.b
    public void c(Set set, boolean z) {
        if (com.android.efix.d.c(new Object[]{set, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 18239).f1422a) {
            return;
        }
        n.a(this, set, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.b
    public void d(List list, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 18243).f1422a) {
            return;
        }
        n.c(this, list, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.b
    public void f(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 18233).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str) && (str.contains(".lib") || str.contains(".v64lib") || str.contains(".v7alib"))) {
            boolean R = l.R("0.0.0", com.xunmeng.pinduoduo.arch.vita.b.a.m().C(str));
            boolean equals = TextUtils.equals("true", com.xunmeng.pinduoduo.arch.vita.b.a.h().c("vita_opt_do_not_update_so_when_remove", "true"));
            if (!R || !equals) {
                ThreadPool.getInstance().ioTask(ThreadBiz.BS, "ComponentTaskManagerVitaImpl#onSoComponentUpdate", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.vita.adapter.e.d

                    /* renamed from: a  reason: collision with root package name */
                    private final b f25232a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25232a.k(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25232a = this;
                        this.b = str;
                    }
                });
            }
        }
        Message0 message0 = new Message0(BotMessageConstants.COMPONENT_UPDATE);
        message0.put("component_name", str);
        MessageCenter.getInstance().send(message0);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.b
    public void g(Set set) {
        if (com.android.efix.d.c(new Object[]{set}, this, b, false, 18241).f1422a) {
            return;
        }
        n.b(this, set);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.b
    public void h(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, b, false, 18245).f1422a) {
            return;
        }
        n.d(this, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zy", "0");
        com.xunmeng.pinduoduo.arch.vita.b.a.u(new s(GlideUtils.isWebpSupport(), false, false));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zz", "0");
    }

    public void j(k kVar) {
        int i;
        String optString;
        SoBuildInfo soBuildInfo;
        char c = 0;
        if (com.android.efix.d.c(new Object[]{kVar}, this, b, false, 18199).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xl", "0");
        com.xunmeng.pinduoduo.arch.vita.b.a.j().a(h.f14927a.b());
        HashMap hashMap = new HashMap(f.b());
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        this.i.clear();
        Iterator it = hashMap.keySet().iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str) && (soBuildInfo = (SoBuildInfo) l.h(hashMap, str)) != null && !TextUtils.isEmpty(soBuildInfo.virtualVersion)) {
                if (soBuildInfo.soBuildType == 2 || soBuildInfo.soBuildType == 4) {
                    arrayList.add(new com.xunmeng.pinduoduo.arch.vita.model.a(soBuildInfo.uniqueName, soBuildInfo.version));
                }
                l.I(this.i, str, soBuildInfo);
                l.I(hashMap2, str, soBuildInfo.virtualVersion);
            }
        }
        boolean t = com.xunmeng.pinduoduo.arch.vita.utils.a.t();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator V = l.V(kVar.v());
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            if (!TextUtils.isEmpty(localComponentInfo.privateProperties)) {
                try {
                    optString = new JSONObject(localComponentInfo.privateProperties).optString("virtualVersion");
                    Object[] objArr = new Object[i];
                    objArr[c] = localComponentInfo.uniqueName;
                    objArr[1] = optString;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075xA\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                } catch (Exception e) {
                    e = e;
                }
                if (!TextUtils.isEmpty(optString) && this.i.containsKey(localComponentInfo.uniqueName)) {
                    SoBuildInfo soBuildInfo2 = (SoBuildInfo) l.h(this.i, localComponentInfo.uniqueName);
                    if (soBuildInfo2 == null) {
                        Object[] objArr2 = new Object[3];
                        objArr2[c] = localComponentInfo.uniqueName;
                        objArr2[1] = optString;
                        objArr2[2] = "empty";
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xS\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr2);
                        arrayList3.add(localComponentInfo.uniqueName);
                    } else if (!optString.equals(soBuildInfo2.virtualVersion)) {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = localComponentInfo.uniqueName;
                        objArr3[1] = optString;
                        try {
                            objArr3[2] = soBuildInfo2.virtualVersion;
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075xS\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr3);
                            arrayList3.add(localComponentInfo.uniqueName);
                        } catch (Exception e2) {
                            e = e2;
                            ThrowableExtension.printStackTrace(e);
                            c = 0;
                            i = 2;
                        }
                        if (t && m(localComponentInfo, soBuildInfo2)) {
                            Object[] objArr4 = new Object[3];
                            objArr4[0] = localComponentInfo.uniqueName;
                            objArr4[1] = localComponentInfo.version;
                            objArr4[2] = soBuildInfo2.version;
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075yd\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr4);
                            arrayList2.add(new Pair(localComponentInfo.uniqueName, localComponentInfo.version));
                            com.xunmeng.pinduoduo.arch.vita.utils.e.j(localComponentInfo.uniqueName, localComponentInfo.version, soBuildInfo2.version, optString, soBuildInfo2.virtualVersion);
                            c = 0;
                            i = 2;
                        }
                    }
                }
                c = 0;
                i = 2;
            }
        }
        if (com.xunmeng.pinduoduo.arch.vita.utils.a.r()) {
            if (t) {
                Logger.logI("Vita.SoDiff", "skip removeCompInfo size=" + (l.u(arrayList3) - l.u(arrayList2)), "0");
                Iterator V2 = l.V(arrayList2);
                while (V2.hasNext()) {
                    Pair pair = (Pair) V2.next();
                    if (pair != null && !TextUtils.isEmpty((CharSequence) pair.first) && !TextUtils.isEmpty((CharSequence) pair.second) && pair.first != 0) {
                        com.xunmeng.pinduoduo.arch.vita.b.a.d().g().e((String) pair.first, (String) pair.second);
                    }
                }
            } else {
                Logger.logI("Vita.SoDiff", "skip removeCompInfo size=" + l.u(arrayList3), "0");
            }
        } else {
            Iterator V3 = l.V(arrayList3);
            while (V3.hasNext()) {
                kVar.A((String) V3.next());
            }
        }
        kVar.s(hashMap2);
        kVar.g(this, false);
        kVar.q(this);
        HandlerBuilder.getWorkHandler(ThreadBiz.BS).post("ComponentTaskManagerVitaImpl#setSupportImageFormat", c.f25231a);
        kVar.f(arrayList);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075yE", "0");
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            boolean g = p.g(com.xunmeng.pinduoduo.bridge.a.x("scan_debugger.component_scan_debugger_switch"));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075yF\u0005\u0007%b", "0", Boolean.valueOf(g));
            kVar.e().a(g);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.b
    public void e(String str, String str2, String str3) {
    }
}
