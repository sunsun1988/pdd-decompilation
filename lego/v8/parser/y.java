package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.parser.y$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16935a;

        static {
            int[] iArr = new int[FontStyle.values().length];
            f16935a = iArr;
            try {
                iArr[FontStyle.ITALIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16935a[FontStyle.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static FontStyle a(int i) {
        if (i != 0) {
            if (i == 1) {
                return FontStyle.ITALIC;
            }
            throw com.xunmeng.el.v8.function.d.c("FontStyleParser", "Unknown enum value: " + i);
        }
        return FontStyle.NORMAL;
    }

    public static String b(FontStyle fontStyle) {
        if (fontStyle == null) {
            return com.pushsdk.a.d;
        }
        int i = AnonymousClass1.f16935a[fontStyle.ordinal()];
        if (i != 1) {
            return i != 2 ? com.pushsdk.a.d : FloatingData.BIZ_TYPE_NORMAL;
        }
        return "italic";
    }
}
