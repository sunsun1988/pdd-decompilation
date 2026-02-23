package com.xunmeng.pinduoduo.amui.b;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.amui.b.d;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(String str, String str2, boolean z, boolean z2) {
        String str3;
        d.a a2 = d.a("amuilibrary", "popupwindow");
        if (TextUtils.isEmpty(str)) {
            str = EBizType.UNKNOWN_BIZCODE;
        }
        d.a e = a2.e(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, str);
        if (TextUtils.isEmpty(str2)) {
            str2 = EBizType.UNKNOWN_BIZCODE;
        }
        d.a e2 = e.e("host_tag", str2);
        String str4 = "true";
        if (z) {
            str3 = "true";
        } else {
            str3 = "false";
        }
        d.a f = e2.f("is_activity_finished", str3);
        if (!z2) {
            str4 = "false";
        }
        f.f("is_anchor_view_attached", str4).h();
    }
}
