package com.xunmeng.pinduoduo.popup.x;

import android.graphics.Point;
import android.graphics.PointF;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.view.UniPopupRoot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static List<String> a(UniPopupRoot uniPopupRoot, List<PointF> list) {
        ArrayList arrayList = new ArrayList();
        if (uniPopupRoot != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                PointF pointF = (PointF) V.next();
                if (pointF == null) {
                    arrayList.add(com.pushsdk.a.d);
                } else {
                    Point b = b(uniPopupRoot, pointF.x, pointF.y);
                    if (b == null) {
                        arrayList.add(com.pushsdk.a.d);
                    } else {
                        try {
                            arrayList.add(h.h("#%08X", Integer.valueOf(a.a(uniPopupRoot, b))));
                        } catch (Exception e) {
                            Logger.logI("UniPopup.TemplateColorPickerUtils", l.s(e), "0");
                            arrayList.add(com.pushsdk.a.d);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static Point b(UniPopupRoot uniPopupRoot, double d, double d2) {
        if (d >= 0.0d && d2 >= 0.0d && d <= 1.0d && d2 <= 1.0d && uniPopupRoot != null) {
            int width = uniPopupRoot.getWidth();
            int height = uniPopupRoot.getHeight();
            int paddingTop = uniPopupRoot.getPaddingTop();
            int paddingBottom = uniPopupRoot.getPaddingBottom();
            double d3 = width - 1;
            Double.isNaN(d3);
            double d4 = ((height - 1) - paddingTop) - paddingBottom;
            Double.isNaN(d4);
            double d5 = paddingTop;
            Double.isNaN(d5);
            return new Point((int) (d3 * d), (int) ((d4 * d2) + d5));
        }
        return null;
    }
}
