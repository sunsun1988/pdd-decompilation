package com.xunmeng.pinduoduo.volantis.kenithelper;

import android.content.Context;
import android.content.Intent;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import xmg.mobilebase.kenit.loader.shareutil.SharePatchInfo;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e extends xmg.mobilebase.kenit.lib.e.b {
    private final xmg.mobilebase.kenit.lib.e.d i;

    public e(Context context, xmg.mobilebase.kenit.lib.e.d dVar) {
        super(context);
        this.i = dVar;
    }

    @Override // xmg.mobilebase.kenit.lib.e.b, xmg.mobilebase.kenit.lib.e.d
    public void a(Intent intent) {
        super.a(intent);
        xmg.mobilebase.kenit.lib.e.d dVar = this.i;
        if (dVar != null) {
            dVar.a(intent);
        }
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.c();
    }

    @Override // xmg.mobilebase.kenit.lib.e.b, xmg.mobilebase.kenit.lib.e.d
    public void b(File file, Throwable th) {
        super.b(file, th);
        xmg.mobilebase.kenit.lib.e.d dVar = this.i;
        if (dVar != null) {
            dVar.b(file, th);
        }
        com.xunmeng.pinduoduo.volantis.kenithelper.b.a.a(10031, "onPatchException:" + l.r(th));
        com.xunmeng.pinduoduo.volantis.c.a.b.c("patch_error", "onPatchException:" + l.r(th));
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.g(th.getClass().getSimpleName());
    }

    @Override // xmg.mobilebase.kenit.lib.e.b, xmg.mobilebase.kenit.lib.e.d
    public void c(File file, String str, String str2) {
        super.c(file, str, str2);
        xmg.mobilebase.kenit.lib.e.d dVar = this.i;
        if (dVar != null) {
            dVar.c(file, str, str2);
        }
        com.xunmeng.pinduoduo.volantis.kenithelper.b.a.a(10032, "onPatchInfoCorrupted:" + str + ":" + str2);
        com.xunmeng.pinduoduo.volantis.c.a.b.c("patch_error", "onPatchInfoCorrupted:" + str + ":" + str2);
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.g("patch_info_corrupted");
    }

    @Override // xmg.mobilebase.kenit.lib.e.b, xmg.mobilebase.kenit.lib.e.d
    public void d(File file, int i) {
        super.d(file, i);
        xmg.mobilebase.kenit.lib.e.d dVar = this.i;
        if (dVar != null) {
            dVar.d(file, i);
        }
        com.xunmeng.pinduoduo.volantis.c.a.b.c("patch_error", "onPatchPackageCheckFail");
        com.xunmeng.pinduoduo.volantis.c.a.b.c("errorCode", String.valueOf(i));
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.g("patch_package_check_fail");
    }

    @Override // xmg.mobilebase.kenit.lib.e.b, xmg.mobilebase.kenit.lib.e.d
    public void e(File file, boolean z, long j) {
        super.e(file, z, j);
        xmg.mobilebase.kenit.lib.e.d dVar = this.i;
        if (dVar != null) {
            dVar.e(file, z, j);
        }
        com.xunmeng.pinduoduo.volantis.d.a.b().e(z);
    }

    @Override // xmg.mobilebase.kenit.lib.e.b, xmg.mobilebase.kenit.lib.e.d
    public void f(File file, File file2, String str, int i) {
        super.f(file, file2, str, i);
        xmg.mobilebase.kenit.lib.e.d dVar = this.i;
        if (dVar != null) {
            dVar.f(file, file2, str, i);
        }
        com.xunmeng.pinduoduo.volantis.kenithelper.b.a.a(10033, "onPatchTypeExtractFail:" + i);
        com.xunmeng.pinduoduo.volantis.c.a.b.c("patch_error", "onPatchTypeExtractFail");
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.g("patch_type_extract_fail");
    }

    @Override // xmg.mobilebase.kenit.lib.e.b, xmg.mobilebase.kenit.lib.e.d
    public void g(File file, SharePatchInfo sharePatchInfo, String str) {
        super.g(file, sharePatchInfo, str);
        xmg.mobilebase.kenit.lib.e.d dVar = this.i;
        if (dVar != null) {
            dVar.g(file, sharePatchInfo, str);
        }
        com.xunmeng.pinduoduo.volantis.kenithelper.b.a.a(10034, "onPatchVersionCheckFail:" + str);
        com.xunmeng.pinduoduo.volantis.c.a.b.c("patch_error", "onPatchVersionCheckFail");
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.g("patch_version_check_fail");
    }
}
