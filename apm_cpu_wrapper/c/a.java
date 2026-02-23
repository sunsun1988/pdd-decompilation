package com.xunmeng.pinduoduo.apm_cpu_wrapper.c;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm_cpu_wrapper.entity.CpuTempStorageInfo;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static void a(CpuTempStorageInfo cpuTempStorageInfo) {
        long j;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "from_file", com.pushsdk.a.d + cpuTempStorageInfo.from_file);
        l.I(hashMap, "page", cpuTempStorageInfo.tag);
        l.I(hashMap, "apu_abi", Build.CPU_ABI);
        l.I(hashMap, "apu_abi2", Build.CPU_ABI2);
        l.I(hashMap, "manufacturer", Build.MANUFACTURER);
        l.I(hashMap, "model", Build.MODEL);
        HashMap hashMap3 = new HashMap();
        l.I(hashMap3, "temp_aver", Float.valueOf(cpuTempStorageInfo.temp_aver));
        l.I(hashMap3, "temp_dif", Float.valueOf(cpuTempStorageInfo.temp_dif));
        HashMap hashMap4 = new HashMap();
        if (cpuTempStorageInfo.charge) {
            j = 1;
        } else {
            j = 0;
        }
        l.I(hashMap4, "is_charging", Long.valueOf(j));
        l.I(hashMap4, "sdk_ver", Long.valueOf(Build.VERSION.SDK_INT));
        Logger.logI("Pdd.ApmCpuPmmReporter", "reportCpuTempInfo.page(%s),temp_aver(%s),temp_dif(%s),isCharging(%s),from_file(%s)", "0", cpuTempStorageInfo.tag, Float.valueOf(cpuTempStorageInfo.temp_aver), Float.valueOf(cpuTempStorageInfo.temp_dif), Boolean.valueOf(cpuTempStorageInfo.charge), Integer.valueOf(cpuTempStorageInfo.from_file));
        ITracker.PMMReport().customReport(new c.a().q(70177L).l(hashMap2).n(hashMap).o(hashMap4).p(hashMap3).v());
    }
}
