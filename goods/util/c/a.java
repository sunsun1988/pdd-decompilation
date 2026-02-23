package com.xunmeng.pinduoduo.goods.util.c;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.m.a.c;
import com.xunmeng.pinduoduo.widget.IconSVGView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static String b(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return Integer.toHexString(Integer.parseInt(str));
        } catch (Exception e) {
            c.f(str2 + "#getSvgUnicode", e);
            Logger.logE(str2 + "#getSvgUnicode", str, "0");
            return null;
        }
    }

    public static void a(FrameLayout frameLayout, int i, String str, String str2, String str3, boolean z, String str4) {
        String b = b(str, str4);
        if (!TextUtils.isEmpty(b)) {
            IconSVGView iconSVGView = null;
            if (frameLayout.getChildCount() > 0) {
                View childAt = frameLayout.getChildAt(0);
                if (childAt instanceof IconSVGView) {
                    iconSVGView = (IconSVGView) childAt;
                }
            }
            if (iconSVGView == null) {
                iconSVGView = new IconSVGView(frameLayout.getContext());
            }
            float f = i;
            if (!z) {
                str3 = str2;
            }
            iconSVGView.setSVG(b, f, str2, str3);
            iconSVGView.setDuplicateParentStateEnabled(true);
            frameLayout.setVisibility(0);
            frameLayout.removeAllViewsInLayout();
            frameLayout.addView(iconSVGView);
            return;
        }
        frameLayout.setVisibility(8);
    }
}
