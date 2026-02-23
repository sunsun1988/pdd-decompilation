package com.xunmeng.pinduoduo.web_network_tool.util;

import java.io.Closeable;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
