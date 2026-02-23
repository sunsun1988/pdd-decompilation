package com.xunmeng.pinduoduo.timeline.friends_selection.f;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.timeline.extension.selection.d;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static String c(d dVar, int i) {
        if (i == 0) {
            return ImString.getString(R.string.app_timeline_friends_selector_max_toast_text_v3, Integer.valueOf(l.u(dVar.G())));
        }
        if (dVar.n != Selection.ChatShowType.NONE) {
            return ImString.getString(R.string.app_timeline_friends_selector_max_toast_text, Integer.valueOf(i));
        }
        return ImString.getString(R.string.app_timeline_friends_selector_max_toast_text_v2, Integer.valueOf(i));
    }

    public static String a(d dVar) {
        if (dVar.n != Selection.ChatShowType.NONE) {
            return ImString.getString((int) R.string.app_timeline_friends_selector_select_none_toast);
        }
        return ImString.getString((int) R.string.app_timeline_friends_selector_select_none_toast_v2);
    }

    public static String b(d dVar, int i) {
        if (dVar.n != Selection.ChatShowType.NONE) {
            return ImString.getString(R.string.app_timeline_friends_selector_select_none_toast_v3, Integer.valueOf(dVar.k - i));
        }
        return ImString.getString(R.string.app_timeline_friends_selector_select_none_toast_v4, Integer.valueOf(dVar.k - i));
    }
}
