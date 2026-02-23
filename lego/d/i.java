package com.xunmeng.pinduoduo.lego.d;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    public static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }
}
