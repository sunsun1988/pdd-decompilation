package com.xunmeng.pinduoduo.wallet.common.util;

import android.content.res.Resources;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l {
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.widget.TextView r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.common.util.l.c(android.widget.TextView, java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    public static void d(TextView textView, String str, String str2) {
        if (textView != null && str != null) {
            String str3 = str + str2;
            Resources resources = textView.getResources();
            TextPaint paint = textView.getPaint();
            if (resources != null && paint != null) {
                int a2 = (a() - (resources.getDimensionPixelOffset(R.dimen.pdd_res_0x7f0801c7) * 2)) - ScreenUtil.dip2px(150.0f);
                boolean z = true;
                if (a2 > 0 && new StaticLayout(str3, paint, a2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount() <= 1) {
                    z = false;
                }
                if (z) {
                    int measureText = a2 - ((int) paint.measureText("..." + str2));
                    int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
                    int i = 0;
                    while (i < m) {
                        int i2 = i + 1;
                        if (paint.measureText(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i2)) >= measureText) {
                            break;
                        }
                        i = i2;
                    }
                    str3 = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i) + "..." + str2;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str3);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str3);
        }
    }

    public static int a() {
        Resources resources = NewBaseApplication.getContext().getResources();
        if (resources == null) {
            return ScreenUtil.dip2px(320.0f);
        }
        int displayWidth = ScreenUtil.getDisplayWidth(NewBaseApplication.getContext());
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.pdd_res_0x7f0801bd);
        if (displayWidth < dimensionPixelSize) {
            return displayWidth - (resources.getDimensionPixelOffset(R.dimen.pdd_res_0x7f0801bb) * 2);
        }
        return dimensionPixelSize;
    }

    public static void b(TextView textView, String str, String str2, String str3) {
        c(textView, str, str2, str3, NewBaseApplication.getContext().getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f0801b4));
    }
}
