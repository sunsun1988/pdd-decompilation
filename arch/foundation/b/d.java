package com.xunmeng.pinduoduo.arch.foundation.b;

import java.io.Closeable;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
