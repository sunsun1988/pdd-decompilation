package com.xunmeng.pinduoduo.wallet_pandora;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class Pandora {
    private static boolean e;
    private static final boolean f = AbTest.isTrue("ab_wallet_pandora_load_immediately_6940", true);

    private static native void close(byte[] bArr, byte[] bArr2, byte[] bArr3);

    private static native void open(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static boolean a() {
        synchronized (Pandora.class) {
            boolean z = false;
            if (e) {
                return false;
            }
            aa.a("wallet_crypto_box");
            e = true;
            if (!e) {
                z = true;
            }
            return z;
        }
    }

    public static void b() {
        d.i(Collections.singletonList("wallet_crypto_box"), new d.a() { // from class: com.xunmeng.pinduoduo.wallet_pandora.Pandora.1
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str, String str2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075O3\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075O2", "0");
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z, List list) {
                v.a(this, z, list);
            }
        }, f);
    }

    public static String c(String str, String str2, a aVar) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        String str3 = com.pushsdk.a.d;
        if (isEmpty) {
            aVar.h(1);
            return com.pushsdk.a.d;
        } else if (a()) {
            b();
            aVar.h(2);
            return com.pushsdk.a.d;
        } else {
            byte[] b = com.xunmeng.pinduoduo.basekit.commonutil.a.b(str2);
            if (b == null) {
                aVar.h(3);
                return com.pushsdk.a.d;
            }
            byte[] bArr = new byte[b.length];
            try {
                open(com.xunmeng.pinduoduo.basekit.commonutil.a.b(str), b, bArr);
                str3 = com.xunmeng.pinduoduo.basekit.commonutil.a.a(bArr);
            } catch (Throwable th) {
                Logger.e("DDPay.Pandora", th);
            }
            if (TextUtils.isEmpty(str3)) {
                aVar.h(4);
            }
            return str3;
        }
    }

    public static String d(String str, String str2, a aVar) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        String str3 = com.pushsdk.a.d;
        if (isEmpty) {
            aVar.h(1);
            return com.pushsdk.a.d;
        } else if (a()) {
            b();
            aVar.h(2);
            return com.pushsdk.a.d;
        } else {
            byte[] b = com.xunmeng.pinduoduo.basekit.commonutil.a.b(str2);
            if (b == null) {
                aVar.h(3);
                return com.pushsdk.a.d;
            }
            byte[] bArr = new byte[b.length];
            try {
                close(com.xunmeng.pinduoduo.basekit.commonutil.a.b(str), b, bArr);
                str3 = com.xunmeng.pinduoduo.basekit.commonutil.a.a(bArr);
            } catch (Throwable th) {
                Logger.e("DDPay.Pandora", th);
            }
            if (TextUtils.isEmpty(str3)) {
                aVar.h(4);
            }
            return str3;
        }
    }
}
