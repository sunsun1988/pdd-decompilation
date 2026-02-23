package com.xunmeng.pinduoduo.event_impl.d;

import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.basekit.util.j;
import java.io.IOException;
import java.security.GeneralSecurityException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import okhttp3.aa;
import okhttp3.ag;
import okio.ByteString;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static String d;
    private static String e;
    private static aa c = aa.b(TitanApiRequest.OCTET_STREAM);

    /* renamed from: a  reason: collision with root package name */
    public static byte[] f14667a = {51, 56, 50, 57, 100, 52, 97, 52, 55, 54, 99, 56, 51, 54, 50, 54, 48, 101, 50, 52, 54, 99, 51, 55, 97, 52};

    static {
        d = com.pushsdk.a.d;
        e = com.pushsdk.a.d;
        d = "651";
        e = "292";
    }

    public static void b(QuickCall.a aVar, String str) throws IOException, GeneralSecurityException {
        ByteString of = ByteString.of(c.c());
        Cipher a2 = c.a(1, ByteString.decodeHex(d + e + new String(f14667a, "UTF-8")), of);
        okio.c cVar = new okio.c();
        ag.l(QuickCall.b, str).c(cVar);
        try {
            byte[] doFinal = a2.doFinal(j.a(cVar.L()));
            aVar.u(ag.m(c, doFinal));
            aVar.o("nonce", of.hex());
            aVar.o("sver", "0.0.1");
            aVar.o("t-len", String.valueOf(doFinal.length));
        } catch (BadPaddingException e2) {
            throw new IOException(e2);
        } catch (IllegalBlockSizeException e3) {
            throw new IOException(e3);
        }
    }
}
