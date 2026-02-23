package com.xunmeng.pinduoduo.arch.config.e;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.exception.FrozenUpgradeException;
import com.xunmeng.pinduoduo.arch.config.exception.RetryStrategy;
import java.io.IOException;
import okhttp3.ah;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i implements z {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8158a;

    public static void c(Pair<ah, byte[]> pair) throws FrozenUpgradeException {
        if (com.android.efix.d.c(new Object[]{pair}, null, f8158a, true, 20991).f1422a) {
            return;
        }
        byte[] bArr = (byte[]) pair.second;
        String t = ((ah) pair.first).t("x-cos-meta-config-ms");
        if (!TextUtils.isEmpty(t)) {
            if (a.l(bArr, t, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAl4r+YyI85RfCCHvJdPVkgsd86utSpN0x3ekKC9OIOKrNovqsIvPMJkglgnJV2sKKFdo6ktv8uY05nxMTgv/A9bnd3wR1+bQkAmR+sDeWZ7/WF+Ao2N3m3Mkwsiha6wYrdF9LvyNB1pp2Se5zGvkzvcDIUESDaWzrHdiZU6DBBvZLuufsUQV7qsL0nrb5r3x+YRLNAu3K7iOsvJrqtjUMa9fz0RLeXnJ2hxeu1i705Ons3hI9ZMM145BZeOizQ4SIwPXdOXkdBCAFD/21YOjDkcoDi1Z2O0x0sXVuR0v9bscs2g3JDA7bIhcnRUkZk2u6Vh4mWTiVhR1XaO5yYX95AQIDAQAB")) {
                return;
            }
            throw FrozenUpgradeException.create(ErrorCode.SignVerifyFailure, RetryStrategy.c(RetryStrategy.StrategyCode.NO_MORE), "sign verify fails");
        }
        throw FrozenUpgradeException.create(ErrorCode.SignVerifyFailure, RetryStrategy.c(RetryStrategy.StrategyCode.SLEEP), "empty x-cos-meta-config-ms");
    }

    public static void d(com.xunmeng.pinduoduo.arch.config.b.e eVar) throws FrozenUpgradeException {
        if (com.android.efix.d.c(new Object[]{eVar}, null, f8158a, true, 20992).f1422a) {
            return;
        }
        byte[] a2 = eVar.a();
        String e = eVar.e();
        if (!TextUtils.isEmpty(e)) {
            if (a.l(a2, e, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAl4r+YyI85RfCCHvJdPVkgsd86utSpN0x3ekKC9OIOKrNovqsIvPMJkglgnJV2sKKFdo6ktv8uY05nxMTgv/A9bnd3wR1+bQkAmR+sDeWZ7/WF+Ao2N3m3Mkwsiha6wYrdF9LvyNB1pp2Se5zGvkzvcDIUESDaWzrHdiZU6DBBvZLuufsUQV7qsL0nrb5r3x+YRLNAu3K7iOsvJrqtjUMa9fz0RLeXnJ2hxeu1i705Ons3hI9ZMM145BZeOizQ4SIwPXdOXkdBCAFD/21YOjDkcoDi1Z2O0x0sXVuR0v9bscs2g3JDA7bIhcnRUkZk2u6Vh4mWTiVhR1XaO5yYX95AQIDAQAB")) {
                return;
            }
            throw FrozenUpgradeException.create(ErrorCode.SignVerifyFailure, RetryStrategy.c(RetryStrategy.StrategyCode.NO_MORE), "sign verify fails");
        }
        throw FrozenUpgradeException.create(ErrorCode.SignVerifyFailure, RetryStrategy.c(RetryStrategy.StrategyCode.SLEEP), "empty x-cos-meta-config-ms");
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, f8158a, false, 20987);
        if (c.f1422a) {
            return (ah) c.b;
        }
        ah b = aVar.b(aVar.a());
        if (!b.q()) {
            return b;
        }
        byte[] j = b.x().j();
        c(Pair.create(b, j));
        return a.m(b, j);
    }
}
