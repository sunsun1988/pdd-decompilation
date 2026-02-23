package com.xunmeng.pinduoduo.patch;

import android.app.ActivityManager;
import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import xmg.mobilebase.kenit.loader.shareutil.ShareKenitInternals;
import xmg.mobilebase.kenit.loader.shareutil.SharePatchFileUtil;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b extends xmg.mobilebase.kenit.lib.c.a {
    @Override // xmg.mobilebase.kenit.lib.c.a
    public int a(String str, String str2) {
        File file = new File(str);
        xmg.mobilebase.kenit.lib.util.a.c("Upgrade.SamplePatchListener", "receive a patch file: %s, file size:%d", str, Long.valueOf(SharePatchFileUtil.getFileOrDirectorySize(file)));
        int a2 = super.a(str, str2);
        if (a2 == 0) {
            int memoryClass = ((ActivityManager) l.P(this.b, "activity")).getMemoryClass();
            int b = com.xunmeng.pinduoduo.volantis.kenithelper.b.d.b(62914560L, memoryClass);
            xmg.mobilebase.kenit.lib.util.a.c("Upgrade.SamplePatchListener", "application maxMemory: %s", Integer.valueOf(memoryClass));
            a2 = b;
        }
        if (a2 == 0 && com.xunmeng.pinduoduo.sp_monitor.a.a(this.b, "kenit_share_config", 4, "com.xunmeng.pinduoduo.patch.SamplePatchListener#patchCheck").getInt(str2, 0) >= 3) {
            a2 = -23;
        }
        if (a2 == 0 && ShareKenitInternals.fastGetPatchPackageMeta(file) == null) {
            return -24;
        }
        return a2;
    }

    public b(Context context) {
        super(context);
    }
}
