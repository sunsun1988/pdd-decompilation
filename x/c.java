package com.xunmeng.pinduoduo.x;

import android.content.Context;
import com.android.meco.base.utils.i;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static final List<String> c = new ArrayList();

    public static boolean b(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tO", "0");
        return i.a(context);
    }

    public static boolean a() {
        return b(NewBaseApplication.getContext());
    }
}
