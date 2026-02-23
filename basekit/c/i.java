package com.xunmeng.pinduoduo.basekit.c;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.PddSystemProperties;
import android.provider.Settings;
import android.view.WindowManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.c.a;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i extends a {
    private static volatile i i;
    private volatile boolean j;
    private static final String h = "CommonFoldCompat";
    private static volatile Boolean k = null;
    private static final List<String> l = Arrays.asList("SM-F9.{3}$", "^SM-W202.{1}$", "^SM-W90.{2}$", "^SM-F7.{3}$", "^SM-W70.{2}$");
    public int c = -1;
    public final List<a.InterfaceC0484a> d = new CopyOnWriteArrayList();
    private final ComponentCallbacks m = new ComponentCallbacks() { // from class: com.xunmeng.pinduoduo.basekit.c.i.1
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            boolean z;
            int f = i.f();
            if (f != i.this.c) {
                i.this.c = f;
                Iterator V = l.V(i.this.d);
                while (V.hasNext()) {
                    a.InterfaceC0484a interfaceC0484a = (a.InterfaceC0484a) V.next();
                    if (f == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC0484a.b(z);
                }
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    };

    private void n() {
        this.j = false;
        NewBaseApplication.getContext().unregisterComponentCallbacks(this.m);
    }

    public static i e() {
        if (i == null) {
            synchronized (i.class) {
                if (i == null) {
                    i = new i();
                }
            }
        }
        return i;
    }

    private void o() {
        if (this.j) {
            return;
        }
        this.j = true;
        Context context = NewBaseApplication.getContext();
        this.c = f();
        context.registerComponentCallbacks(this.m);
    }

    private static int p() {
        if (Build.VERSION.SDK_INT >= 17) {
            int i2 = Settings.Global.getInt(com.xunmeng.pinduoduo.sa.e.c.a(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.basekit.device.a_4"), "device_posture", 0);
            if (i2 == 1) {
                return 0;
            }
            if (i2 == 3) {
                return 1;
            }
            if (i2 == 2) {
                return 2;
            }
            return -1;
        }
        return -1;
    }

    private static boolean s() {
        if (l.S("samsung", Build.MANUFACTURER)) {
            if (k != null) {
                return p.g(k);
            }
            String str = Build.MODEL;
            Iterator V = l.V(l);
            while (V.hasNext()) {
                if (Pattern.compile((String) V.next()).matcher(str).find()) {
                    k = true;
                    return true;
                }
            }
        }
        k = false;
        return false;
    }

    private i() {
    }

    public static int f() {
        WindowManager windowManager;
        float f;
        if (!g()) {
            return -1;
        }
        if (RomOsUtil.r()) {
            return p();
        }
        if (Build.VERSION.SDK_INT < 30 || (windowManager = (WindowManager) l.P(NewBaseApplication.getContext(), "window")) == null) {
            return -1;
        }
        Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
        int height = bounds.height();
        int width = bounds.width();
        if (height > width) {
            f = (height * 1.0f) / width;
        } else {
            f = (width * 1.0f) / height;
        }
        if (f > 1.67f) {
            return 0;
        }
        return 1;
    }

    public static boolean g() {
        if (!r() && !s() && !q()) {
            return false;
        }
        return true;
    }

    private static boolean q() {
        if (!RomOsUtil.r() || PddSystemProperties.getInt("persist.sys.muiltdisplay_type", 0) != 2) {
            return false;
        }
        return true;
    }

    private static boolean r() {
        if (RomOsUtil.n()) {
            try {
                String str = (String) Class.forName("android.util.FtDeviceInfo").getDeclaredMethod("getDeviceType", new Class[0]).invoke(null, new Object[0]);
                byte[] bArr = {102, 108, 105, 112};
                if (!"foldable".equalsIgnoreCase(str)) {
                    if (!new String(bArr).equals(str)) {
                        return false;
                    }
                }
                return true;
            } catch (Exception e) {
                Logger.e(h, e);
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.basekit.c.a
    public void a(a.InterfaceC0484a interfaceC0484a) {
        if (!g() || this.d.contains(interfaceC0484a)) {
            return;
        }
        this.d.add(interfaceC0484a);
        o();
    }

    @Override // com.xunmeng.pinduoduo.basekit.c.a
    public void b(a.InterfaceC0484a interfaceC0484a) {
        if (!g()) {
            return;
        }
        this.d.remove(interfaceC0484a);
        if (l.u(this.d) <= 0) {
            n();
        }
    }
}
