package com.xunmeng.pinduoduo.adapter_sdk.utils;

import java.io.Closeable;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotIoUtils {
    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
