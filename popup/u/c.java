package com.xunmeng.pinduoduo.popup.u;

import android.app.Activity;
import com.aimi.android.common.util.BarUtils;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static com.xunmeng.pinduoduo.popup.entity.a a(Activity activity) {
        com.xunmeng.pinduoduo.popup.entity.a aVar = new com.xunmeng.pinduoduo.popup.entity.a();
        try {
            aVar.b = c(activity);
            aVar.f19414a = b(activity);
        } catch (Exception e) {
            PLog.logE("Pdd.DeviceBarUtils", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
        return aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0050, code lost:
        if (r5.bottom != r4.y) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
        if (r4 == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003e, code lost:
        if (r4.x != r0.findViewById(16908290).getWidth()) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int b(android.app.Activity r7) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 17
            r2 = 1
            r3 = 0
            if (r0 < r1) goto L56
            android.view.Window r0 = r7.getWindow()
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r4 = new android.graphics.Point
            r4.<init>()
            r0.getRealSize(r4)
            android.view.Window r0 = r7.getWindow()
            android.view.View r0 = r0.getDecorView()
            android.content.res.Resources r5 = r7.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            r6 = 2
            int r5 = r5.orientation
            if (r6 != r5) goto L44
            r5 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r5)
            int r4 = r4.x
            int r0 = r0.getWidth()
            if (r4 == r0) goto L42
        L40:
            r0 = 1
            goto L53
        L42:
            r0 = 0
            goto L53
        L44:
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r0.getWindowVisibleDisplayFrame(r5)
            int r0 = r5.bottom
            int r4 = r4.y
            if (r0 == r4) goto L42
            goto L40
        L53:
            if (r0 != 0) goto L68
            return r3
        L56:
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r7)
            boolean r0 = r0.hasPermanentMenuKey()
            r4 = 4
            boolean r4 = android.view.KeyCharacterMap.deviceHasKey(r4)
            if (r0 != 0) goto La4
            if (r4 == 0) goto L68
            goto La4
        L68:
            java.lang.String r0 = "ab_opt_mi_os_get_navigation_bar_height_6900"
            boolean r0 = com.xunmeng.core.ab.AbTest.isTrue(r0, r3)
            if (r0 != 0) goto L8f
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r4 = "Xiaomi"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r4, r0)
            if (r0 == 0) goto L8b
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 <= r1) goto L8b
            android.content.ContentResolver r0 = r7.getContentResolver()
            java.lang.String r1 = "force_fsg_nav_bar"
            int r0 = android.provider.Settings.Global.getInt(r0, r1, r3)
            if (r0 == 0) goto L8b
            goto L8c
        L8b:
            r2 = 0
        L8c:
            if (r2 == 0) goto L8f
            return r3
        L8f:
            android.content.res.Resources r7 = r7.getResources()
            java.lang.String r0 = "navigation_bar_height"
            java.lang.String r1 = "dimen"
            java.lang.String r2 = "android"
            int r0 = r7.getIdentifier(r0, r1, r2)
            if (r0 <= 0) goto La4
            int r7 = r7.getDimensionPixelSize(r0)
            return r7
        La4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.popup.u.c.b(android.app.Activity):int");
    }

    private static int c(Activity activity) {
        return Math.max(BarUtils.l(activity), 0);
    }
}
