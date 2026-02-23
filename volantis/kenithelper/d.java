package com.xunmeng.pinduoduo.volantis.kenithelper;

import android.app.ActivityManager;
import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import xmg.mobilebase.kenit.loader.shareutil.SharePatchFileUtil;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d extends xmg.mobilebase.kenit.lib.c.a {
    private final int h;

    @Override // xmg.mobilebase.kenit.lib.c.a
    public int a(String str, String str2) {
        xmg.mobilebase.kenit.lib.util.a.c("Pdd.PDDPatchListener", "receive a patch file: %s, file size:%d", str, Long.valueOf(SharePatchFileUtil.getFileOrDirectorySize(new File(str))));
        int a2 = super.a(str, str2);
        if (a2 == 0) {
            a2 = com.xunmeng.pinduoduo.volantis.kenithelper.b.d.b(62914560L, this.h);
        }
        if (a2 == 0 && com.xunmeng.pinduoduo.sp_monitor.a.a(this.b, "kenit_share_config", 4, "com.xunmeng.pinduoduo.volantis.kenithelper.c_4#patchCheck").getInt(str2, 0) >= 3) {
            a2 = -23;
        }
        com.xunmeng.pinduoduo.volantis.kenithelper.a.a.a("Pdd.PDDPatchListener", "patchCheck returnCode:" + a2);
        return a2;
    }

    public d(Context context) {
        super(context);
        int memoryClass = ((ActivityManager) l.P(context, "activity")).getMemoryClass();
        this.h = memoryClass;
        xmg.mobilebase.kenit.lib.util.a.c("Pdd.PDDPatchListener", "application maxMemory:" + memoryClass, new Object[0]);
    }
}
