package com.xunmeng.pinduoduo.command_center.internal;

import android.content.Context;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.sensitive_api.storage.l;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BSUtils {
    public static final long GROUP_ID = 90822;
    public static com.android.efix.a efixTag;

    public static File getCacheDir(Context context) {
        e c = d.c(new Object[]{context}, null, efixTag, true, 21679);
        if (c.f1422a) {
            return (File) c.b;
        }
        return l.b(context, SceneType.BASIC_SUPPORT);
    }
}
