package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import android.os.Build;
import android.os.PddSystemProperties;
import android.system.Os;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.secure.ae;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements com.xunmeng.pinduoduo.secure_interface.c {

    /* renamed from: a  reason: collision with root package name */
    Integer f20546a = null;
    Integer b = null;
    Long c = null;

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            try {
                return SecureNative.p(bArr, bArr2);
            } catch (Throwable th) {
                Logger.e("PDD.SecureServiceImpl", "adw error, %s", th);
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public byte[] e(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            try {
                return SecureNative.o(bArr, bArr2);
            } catch (Throwable th) {
                Logger.e("PDD.SecureServiceImpl", "aew error, %s", th);
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public byte[] f(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            try {
                return SecureNative.n(bArr, bArr2);
            } catch (Throwable th) {
                Logger.e("PDD.SecureServiceImpl", "re error, %s", th);
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String k(String str) {
        if (str == null) {
            return null;
        }
        try {
            return SecureNative.j(str);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "eca-str error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String l(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return SecureNative.k(bArr);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "eca error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String m(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return SecureNative.g(bArr);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "ng error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String n(String str) {
        if (str == null) {
            return null;
        }
        try {
            return SecureNative.l(str);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "egv error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public byte[] p(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return SecureNative.v(bArr);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "dv error, %s", th);
            return null;
        }
    }

    private static boolean B() {
        String str = Build.TAGS;
        if (str != null && str.contains("test-keys")) {
            return true;
        }
        return false;
    }

    private static boolean C() {
        String[] k;
        if (Build.VERSION.SDK_INT >= 21) {
            for (String str : com.xunmeng.pinduoduo.aop_defensor.l.k(Os.getenv("PATH"), ":")) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.G(new File(str + File.separatorChar + "su"))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public Map<String, String> A(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e())) {
            return hashMap;
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("RiskControl.get_androidid_path", "[\"mtr_portals.html\", \"mtab_\"]");
        List fromJson2List = JSONFormatUtils.fromJson2List(y, String.class);
        if (str.startsWith("/")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Mx\u0005\u0007%s\u0005\u0007%s", "0", str, y);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fromJson2List);
        while (true) {
            if (!V.hasNext()) {
                break;
            } else if (str.startsWith((String) V.next())) {
                String p = com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.secure.SecureServiceImpl");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "x-rplid", p);
                Random random = new Random(System.currentTimeMillis());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "x-rpltk", com.xunmeng.pinduoduo.secure_interface.d.a().m((random.nextLong() + "|" + p).getBytes()));
                break;
            }
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public void u(String str, byte[] bArr, Map<String, String> map) {
        if (!com.xunmeng.pinduoduo.secure.d.g.b()) {
            return;
        }
        try {
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            String nonNullString = StringUtil.getNonNullString((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "Etag"));
            if (TextUtils.isEmpty(nonNullString)) {
                nonNullString = StringUtil.getNonNullString((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "etag"));
            }
            ae k = new ae.a().g(str).h(bArr).j(Long.valueOf(TimeStamp.getRealLocalTimeV2())).i(nonNullString).k();
            Map<String, Object> sdr = SecureNative.sdr(NewBaseApplication.getContext(), k.h());
            if (sdr != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074M4\u0005\u0007%s", "0", sdr);
            }
            map.put("x-p-t", ae.l(sdr, TimeStamp.getRealLocalTimeV2() - realLocalTimeV2));
            if (ae.i(sdr) == 0) {
                map.put("x-p1", ae.k(sdr, "x-p1"));
            }
            if (com.xunmeng.pinduoduo.secure.d.g.c()) {
                Logger.logI("PDD.SecureServiceImpl", "getApiSign sign:" + k, "0");
                Logger.logI("PDD.SecureServiceImpl", "getApiSign m:" + sdr, "0");
            }
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "gas error, : %s", th);
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public void v(String str, String str2, String str3, Map<String, String> map, String str4, int i) {
        try {
            SecureNative.r(str, str2, str3, map, str4, i);
            if (i > 0 && map.containsKey("rctk")) {
                map.put("sctk", map.remove("rctk"));
            }
        } catch (Throwable th) {
            Logger.logE("PDD.SecureServiceImpl", "ts error" + th, "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public boolean w() {
        if (this.f20546a == null) {
            if (B()) {
                this.f20546a = 1;
                return true;
            }
            try {
                this.f20546a = Integer.valueOf(SecureNative.cr());
            } catch (Throwable th) {
                Logger.logE("PDD.SecureServiceImpl", "get cr error, " + th, "0");
                return false;
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.p.b(this.f20546a) != 1) {
            return false;
        }
        return true;
    }

    public e() {
        ai.c();
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String g(Context context, Long l) {
        long c;
        if (AbTest.instance().isFlowControl("ab_timestamp_v2_5590", true)) {
            c = TimeStamp.getRealLocalTimeV2();
        } else {
            c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        }
        try {
            return SecureNative.t(context, Long.valueOf(c));
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "info error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String h(Context context, Long l) {
        long c;
        if (AbTest.instance().isFlowControl("ab_timestamp_v2_5590", true)) {
            c = TimeStamp.getRealLocalTimeV2();
        } else {
            c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        }
        try {
            return SecureNative.t(context, Long.valueOf(c));
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "info2 error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String i(Context context, String str) {
        long c;
        if (AbTest.instance().isFlowControl("ab_timestamp_v2_5590", true)) {
            c = TimeStamp.getRealLocalTimeV2();
        } else {
            c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        }
        try {
            return SecureNative.u(context, Long.valueOf(c), str);
        } catch (Throwable th) {
            Logger.logE("PDD.SecureServiceImpl", "info3 error:" + th, "0");
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String j(Context context, String str, String str2) {
        try {
            return d.d(context, str, str2);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "addExtraParams error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String o(byte[] bArr) {
        try {
            return SecureNative.m(bArr);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "ecn error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public int q() {
        try {
            return SecureNative.w();
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "gvv error, %s", th);
            return -1;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public byte[] r(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            return SecureNative.x(bArr, bArr2, bArr3);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "ae error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public byte[] s(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            return SecureNative.y(bArr, bArr2, bArr3);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "ad error, %s", th);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public void t(String str, String str2, String str3, String str4, byte[] bArr, byte[] bArr2, boolean z, Map<String, String> map) {
        try {
            SecureNative.q(str, str2, str3, str4, bArr, bArr2, z, map);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "as error, %s", th);
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public boolean x() {
        if (!B() && !com.xunmeng.pinduoduo.aop_defensor.l.R("1", PddSystemProperties.get("ro.debuggable")) && !C()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public String y(int i) {
        try {
            return SecureNative.s(i);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "s error, %s", th);
            return com.pushsdk.a.d;
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.c
    public byte[] z(int i) {
        try {
            return SecureNative.b(i);
        } catch (Throwable th) {
            Logger.e("PDD.SecureServiceImpl", "b error, %s", th);
            return new byte[0];
        }
    }
}
