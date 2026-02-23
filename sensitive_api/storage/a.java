package com.xunmeng.pinduoduo.sensitive_api.storage;

import android.app.WallpaperManager;
import android.graphics.drawable.Drawable;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.sensitive_api.storage.l;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static f d;

    private static f e() {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = f();
                }
            }
        }
        return d;
    }

    private static f f() {
        if (l.b.f20570a != null) {
            try {
                return l.b.f20570a.newInstance();
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return new l.a();
    }

    public static File a(String str) {
        return e().g(str);
    }

    public static File b(String str, String str2) {
        return e().h(str, str2);
    }

    public static Drawable c(WallpaperManager wallpaperManager, String str) {
        return e().i(wallpaperManager, str);
    }
}
