package com.xunmeng.pinduoduo.apm.leak;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.memorydump.JavaHeapDumper;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6658a;

    public static int b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f6658a, true, 20245);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        try {
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.leak.HprofFileUtil", "getHprofFileType error!", e);
        }
        if (TextUtils.isEmpty(str) || !str.endsWith(".zip")) {
            return -1;
        }
        String[] split = str.split("_");
        if (split.length < 3) {
            return -1;
        }
        if (split.length == 3) {
            return 1;
        }
        if (split.length != 6) {
            return -1;
        }
        return 2;
    }

    public static long c(f fVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fVar}, null, f6658a, true, 20274);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (fVar == null) {
            return 104857600L;
        }
        return d(fVar.a());
    }

    public static long d(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, null, f6658a, true, 20275);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (i == 1) {
            try {
                com.xunmeng.pinduoduo.apm.leak.a.e e = b.b().e();
                if (e == null) {
                    return 104857600L;
                }
                return Math.min(e.l(), 104857600L);
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.apm.common.b.h("Papm.leak.HprofFileUtil", "getMaxUploadHprofZipSize error!", e2);
            }
        }
        return 104857600L;
    }

    private static boolean f(f fVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fVar}, null, f6658a, true, 20276);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (fVar != null) {
            try {
                if (h.t().E() != null) {
                    int a2 = fVar.a();
                    if (a2 == 1) {
                        return h.t().E().g();
                    }
                    if (a2 == 2) {
                        return h.t().E().h();
                    }
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.apm.common.b.h("Papm.leak.HprofFileUtil", "check enableHprofCrop error!", e);
            }
        }
        return false;
    }

    public static File e(File file, f fVar) {
        long j;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{file, fVar}, null, f6658a, true, 20277);
        if (c.f1422a) {
            return (File) c.b;
        }
        if (file != null && fVar != null) {
            try {
                if (file.exists() && f(fVar)) {
                    String parent = file.getParent();
                    File file2 = new File(parent, "crop_" + file.getName());
                    long currentTimeMillis = System.currentTimeMillis();
                    long length = file.length();
                    JavaHeapDumper.f(file.getPath(), file2.getPath());
                    boolean exists = file2.exists();
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (exists) {
                        j = file2.length();
                    } else {
                        j = 0;
                    }
                    com.xunmeng.pinduoduo.apm.leak.a.f d = b.b().d();
                    if (d != null) {
                        d.d(fVar.a(), exists, currentTimeMillis2, length, j);
                    }
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.leak.HprofFileUtil", "doShrinkHprof hprof file size: " + length + " / " + j);
                    com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
                    if (!exists) {
                        com.xunmeng.pinduoduo.apm.common.b.g("Papm.leak.HprofFileUtil", "doShrinkHprof crop hprof file not exist, return.");
                        return null;
                    }
                    return file2;
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.apm.common.b.h("Papm.leak.HprofFileUtil", "cropHprofIfNeeded error!", e);
            }
        }
        return file;
    }
}
