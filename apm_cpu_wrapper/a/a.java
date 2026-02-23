package com.xunmeng.pinduoduo.apm_cpu_wrapper.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.c;
import com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.CpuTempStorageInfo;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a f;

    /* renamed from: a  reason: collision with root package name */
    public final Map<Integer, com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.a> f6735a = new ConcurrentHashMap();
    private final Context g = NewBaseApplication.getContext();
    private final int h = b.a(Configuration.getInstance().getConfiguration("app_apm.temp_aver_threshold", GalerieService.APPID_OTHERS));

    public static a b() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    private String i(Intent intent, String str) {
        String str2;
        String url;
        if (intent != null) {
            Serializable i = j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
            if ((i instanceof ForwardProps) && (url = ((ForwardProps) i).getUrl()) != null && !TextUtils.isEmpty(url)) {
                str2 = r.a(c.b(url)).getPath();
                if (str2 != null && str2.startsWith("/")) {
                    str2 = i.a(str2, 1);
                }
                if (str2 == null && !TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        }
        str2 = null;
        return str2 == null ? str : str;
    }

    public com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.a d(Intent intent, String str) {
        boolean z;
        com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.a aVar = new com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.a();
        aVar.f6739a = i(intent, str);
        aVar.b = com.xunmeng.pinduoduo.apm_cpu_wrapper.d.b.a();
        if (aVar.b != Float.MIN_VALUE) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            aVar.b = com.xunmeng.pinduoduo.apm_cpu_wrapper.d.b.b();
        }
        aVar.c = com.xunmeng.pinduoduo.apm_current.a.d(this.g);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Wb\u0005\u0007%s\u0005\u0007%s", "0", aVar.f6739a, Boolean.valueOf(aVar.c));
        return aVar;
    }

    public void e(com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.a aVar) {
        int i;
        CpuTempStorageInfo cpuTempStorageInfo = new CpuTempStorageInfo();
        cpuTempStorageInfo.tag = aVar.f6739a;
        float a2 = com.xunmeng.pinduoduo.apm_cpu_wrapper.d.b.a();
        boolean z = true;
        if (a2 != Float.MIN_VALUE) {
            i = 1;
        } else {
            i = 0;
        }
        if (i == 0) {
            a2 = com.xunmeng.pinduoduo.apm_cpu_wrapper.d.b.b();
        }
        cpuTempStorageInfo.from_file = i;
        cpuTempStorageInfo.temp_aver = (aVar.b + a2) / 2.0f;
        if (cpuTempStorageInfo.temp_aver <= this.h) {
            Logger.logI("Pdd.CpuInfoCollector", "recordCpuTemInfo invalid temp_aver:" + cpuTempStorageInfo.temp_aver, "0");
            return;
        }
        cpuTempStorageInfo.temp_dif = a2 - aVar.b;
        if (!aVar.c && !com.xunmeng.pinduoduo.apm_current.a.d(this.g)) {
            z = false;
        }
        cpuTempStorageInfo.charge = z;
        List fromJson2List = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.apm_cpu_wrapper.b.a.a().b().getString("cpu_temperate_info", com.pushsdk.a.d), CpuTempStorageInfo.class);
        fromJson2List.add(cpuTempStorageInfo);
        com.xunmeng.pinduoduo.apm_cpu_wrapper.b.a.a().b().putString("cpu_temperate_info", JSONFormatUtils.toJson(fromJson2List));
        Logger.logI("Pdd.CpuInfoCollector", "recordCpuTemInfo:" + aVar.f6739a, "0");
    }

    private a() {
    }

    private void j() {
        if (!AbTest.instance().isFlowControl("ab_cpu_temperate_report_5980", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Wl", "0");
            return;
        }
        String string = com.xunmeng.pinduoduo.apm_cpu_wrapper.b.a.a().b().getString("cpu_temperate_info", com.pushsdk.a.d);
        if (TextUtils.isEmpty(string)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Wm", "0");
            return;
        }
        com.xunmeng.pinduoduo.apm_cpu_wrapper.b.a.a().b().putString("cpu_temperate_info", com.pushsdk.a.d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Wn", "0");
        Iterator V = l.V(JSONFormatUtils.fromJson2List(string, CpuTempStorageInfo.class));
        while (V.hasNext()) {
            CpuTempStorageInfo cpuTempStorageInfo = (CpuTempStorageInfo) V.next();
            if (cpuTempStorageInfo != null) {
                com.xunmeng.pinduoduo.apm_cpu_wrapper.c.a.a(cpuTempStorageInfo);
            }
        }
    }

    public void c() {
        Activity g;
        j();
        com.xunmeng.pinduoduo.a.a.a().d(new com.xunmeng.pinduoduo.a.b() { // from class: com.xunmeng.pinduoduo.apm_cpu_wrapper.a.a.1
            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(final Activity activity) {
                final Intent intent = activity.getIntent();
                final String simpleName = activity.getClass().getSimpleName();
                ThreadPool.getInstance().ioTask(ThreadBiz.HX, "CpuInfoCollector#onActivityResumed", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.apm_cpu_wrapper.a.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        l.I(a.this.f6735a, Integer.valueOf(l.q(activity)), a.this.d(intent, simpleName));
                    }

                    @Override // com.xunmeng.pinduoduo.threadpool.an
                    public String getSubName() {
                        return ao.a(this);
                    }

                    @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                    public boolean isNoLog() {
                        return z.a(this);
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                final int q = l.q(activity);
                ThreadPool.getInstance().ioTask(ThreadBiz.HX, "CpuInfoCollector#onActivityStopped", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.apm_cpu_wrapper.a.a.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.a aVar = (com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.a) l.h(a.this.f6735a, Integer.valueOf(q));
                        a.this.f6735a.remove(Integer.valueOf(q));
                        if (aVar != null) {
                            a.this.e(aVar);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.threadpool.an
                    public String getSubName() {
                        return ao.a(this);
                    }

                    @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                    public boolean isNoLog() {
                        return z.a(this);
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.a.b
            public String e() {
                return "Pdd.CpuInfoCollector";
            }
        });
        if (!com.aimi.android.common.g.c.f().g() && (g = com.xunmeng.pinduoduo.util.a.f().g()) != null) {
            l.I(this.f6735a, Integer.valueOf(l.q(g)), d(g.getIntent(), g.getClass().getSimpleName()));
        }
    }
}
