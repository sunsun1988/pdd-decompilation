package com.xunmeng.pinduoduo.chat.biz.selectFile;

import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n {
    public static void a(Fragment fragment, int i) {
        RouterService.getInstance().builder(fragment.getContext(), "select_file.html").x(i, fragment).r();
    }
}
