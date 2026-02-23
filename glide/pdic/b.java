package com.xunmeng.pinduoduo.glide.pdic;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static boolean d;
    private static boolean e;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void b(String str);

        void c(String str, String str2);
    }

    public static void a() {
        if (d) {
            return;
        }
        synchronized (b.class) {
            if (d) {
                return;
            }
            final Context context = NewBaseApplication.getContext();
            if (com.xunmeng.pinduoduo.glide.e.a.l(context, "PdicDecoder")) {
                c(context);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073yq", "0");
                com.xunmeng.pinduoduo.glide.e.a.A("PdicDecoder", new a() { // from class: com.xunmeng.pinduoduo.glide.pdic.b.1
                    @Override // com.xunmeng.pinduoduo.glide.pdic.b.a
                    public void b(String str) {
                        b.c(context);
                    }

                    @Override // com.xunmeng.pinduoduo.glide.pdic.b.a
                    public void c(String str, String str2) {
                        Logger.logW("Image.PdicInit", "lib PdicDecoder download failed:" + str2, "0");
                    }
                });
            }
            d = true;
        }
    }

    public static void c(Context context) {
        try {
            com.xunmeng.pinduoduo.glide.e.a.m(context, "PdicDecoder");
            Glide.setPdicDecoder(new PdicDecoder());
            e = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073yL", "0");
        } catch (Throwable th) {
            Logger.logE("Image.PdicInit", "loadLibrary PdicDecoder error:" + th, "0");
        }
    }

    public static boolean b() {
        return e;
    }
}
