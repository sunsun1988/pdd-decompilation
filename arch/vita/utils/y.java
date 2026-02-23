package com.xunmeng.pinduoduo.arch.vita.utils;

import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class y {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.utils.y$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8595a;

        static {
            int[] iArr = new int[VitaClient.Env.values().length];
            f8595a = iArr;
            try {
                iArr[VitaClient.Env.HTJ_TEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8595a[VitaClient.Env.HTJ_PROD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8595a[VitaClient.Env.ONLINE_TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8595a[VitaClient.Env.ONLINE_PROD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static String a() {
        int i = AnonymousClass1.f8595a[com.xunmeng.pinduoduo.arch.vita.b.a.b().e().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "PROD";
                }
                return "TEST";
            }
            return "DEVPROD";
        }
        return "DEVTEST";
    }

    public static String b() {
        int i = AnonymousClass1.f8595a[com.xunmeng.pinduoduo.arch.vita.b.a.b().e().ordinal()];
        if (i != 1 && i != 3) {
            return "prod";
        }
        return "test";
    }

    public static boolean c() {
        int i = AnonymousClass1.f8595a[com.xunmeng.pinduoduo.arch.vita.b.a.b().e().ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }
}
