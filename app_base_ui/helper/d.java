package com.xunmeng.pinduoduo.app_base_ui.helper;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static void a(String str, View view) {
        if (str != null && view != null) {
            Context context = view.getContext();
            char c = 65535;
            switch (l.i(str)) {
                case -1549968471:
                    if (l.R(str, "\\ue7ec")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1549967991:
                    if (l.R(str, "\\ue984")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1549967990:
                    if (l.R(str, "\\ue985")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3062384:
                    if (l.R(str, "e621")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3064927:
                    if (l.R(str, "e7e2")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3064956:
                    if (l.R(str, "e7f0")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3064976:
                    if (l.R(str, "e7ec")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                    view.setContentDescription(ImString.getStringForAop(context, R.string.app_base_ui_read_str_back));
                    return;
                case 3:
                case 4:
                    view.setContentDescription(ImString.getStringForAop(context, R.string.app_base_ui_read_str_share));
                    return;
                case 5:
                    view.setContentDescription(ImString.getStringForAop(context, R.string.app_base_ui_read_str_camera));
                    return;
                case 6:
                    view.setContentDescription(ImString.getStringForAop(context, R.string.app_base_ui_read_str_delete));
                    return;
                default:
                    return;
            }
        }
    }
}
