package com.xunmeng.pinduoduo.deviceinfo;

import android.content.Context;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private String c = "device_info_last_upload_time";
    private Context d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void b(long[] jArr) {
        e(l.c(jArr, 0), l.c(jArr, 1), l.c(jArr, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x02c2 A[LOOP:0: B:43:0x02bc->B:45:0x02c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0309  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e(long r25, long r27, long r29) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.deviceinfo.c.e(long, long, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047 A[Catch: IOException -> 0x004a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x004a, blocks: (B:15:0x0034, B:26:0x0047), top: B:34:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String g() {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = 0
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L44
            java.lang.String r4 = "/proc/cpuinfo"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L44
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L44
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L44
            java.lang.String r2 = r4.readLine()     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3b
            r3 = 0
        L18:
            if (r2 == 0) goto L34
            r0.append(r2)     // Catch: java.io.IOException -> L32 java.lang.Throwable -> L38
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.m(r2)     // Catch: java.io.IOException -> L32 java.lang.Throwable -> L38
            int r3 = r3 + r2
            r2 = 102400(0x19000, float:1.43493E-40)
            if (r3 <= r2) goto L2d
            java.lang.String r0 = "err_s_e"
            r4.close()     // Catch: java.io.IOException -> L2c
        L2c:
            return r0
        L2d:
            java.lang.String r2 = r4.readLine()     // Catch: java.io.IOException -> L32 java.lang.Throwable -> L38
            goto L18
        L32:
            r2 = r4
            goto L45
        L34:
            r4.close()     // Catch: java.io.IOException -> L4a
            goto L4a
        L38:
            r0 = move-exception
            r2 = r4
            goto L3e
        L3b:
            r2 = r4
            goto L44
        L3d:
            r0 = move-exception
        L3e:
            if (r2 == 0) goto L43
            r2.close()     // Catch: java.io.IOException -> L43
        L43:
            throw r0
        L44:
            r3 = 0
        L45:
            if (r2 == 0) goto L4a
            r2.close()     // Catch: java.io.IOException -> L4a
        L4a:
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2[r1] = r3
            java.lang.String r1 = ""
            java.lang.String r3 = "\u0005\u00073jt\u0005\u0007%s"
            java.lang.String r4 = "0"
            com.xunmeng.core.log.Logger.logI(r1, r3, r4, r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.deviceinfo.c.g():java.lang.String");
    }

    private void j(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        if (jSONObject.length() > 0) {
            com.xunmeng.pinduoduo.ag.a.d("device_info", true, "CS").putString("config_map", jSONObject.toString());
        }
    }

    public c(Context context) {
        this.d = context;
    }

    private void f(EventTrackSafetyUtils.Builder builder) {
        builder.append("chipname", com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.chipname", "unknown"));
        builder.append("board_platform", com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.board.platform", "unknown"));
        builder.append("product_board", com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.product.board", "unknown"));
        builder.append("mediatek_platform", com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.mediatek.platform", "unknown"));
        builder.append("build_arch", com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.arch", "unknown"));
        builder.append("soc_model", com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.soc.model", "unknown"));
        builder.append("cpu_info", g());
    }

    private boolean h() {
        if (!a.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ju", "0");
            return false;
        }
        long j = com.xunmeng.pinduoduo.ag.a.f("report", "CS").getLong(this.c, 0L);
        long currentTimeMillis = System.currentTimeMillis();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073jw\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(currentTimeMillis));
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("report.device_info_min_time_threshold", "604800000"));
        if (j != 0 && currentTimeMillis - j < b) {
            return false;
        }
        com.xunmeng.pinduoduo.ag.a.f("report", "CS").putLong(this.c, currentTimeMillis);
        return true;
    }

    private String i(String str) {
        if (!TextUtils.isEmpty(str) && !l.S("null", str)) {
            if (RomOsUtil.a() && str.startsWith("EmotionUI_")) {
                return "huawei/" + i.a(str, 10);
            } else if (RomOsUtil.d() && str.startsWith("V")) {
                return "oppo/" + i.a(str, 1);
            } else if (RomOsUtil.c()) {
                return "vivo/" + str;
            } else if (RomOsUtil.b() && str.startsWith("V")) {
                return "xiaomi/" + i.a(str, 1);
            } else {
                return str;
            }
        }
        return com.pushsdk.a.d;
    }

    public void a() {
        if (!AbTest.instance().isFlowControl("ab_upload_device_info_5650", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073iv", "0");
        } else {
            com.xunmeng.pinduoduo.app_storage_base.c.a(this.d, new com.xunmeng.pinduoduo.app_storage_base.a(this) { // from class: com.xunmeng.pinduoduo.deviceinfo.d

                /* renamed from: a  reason: collision with root package name */
                private final c f14319a;

                @Override // com.xunmeng.pinduoduo.app_storage_base.a
                public void b(long[] jArr) {
                    this.f14319a.b(jArr);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14319a = this;
                }
            });
        }
    }
}
