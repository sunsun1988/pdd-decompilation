package com.xunmeng.pinduoduo.web_network_tool.util;

import java.nio.charset.Charset;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f26163a = Charset.forName("UTF-8");

    public static Charset b(Charset charset) {
        if (charset == null) {
            return Charset.defaultCharset();
        }
        return charset;
    }
}
