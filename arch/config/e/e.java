package com.xunmeng.pinduoduo.arch.config.e;

import com.xunmeng.pinduoduo.arch.config.bean.UpgradeEntity;
import com.xunmeng.pinduoduo.arch.config.exception.FrozenUpgradeException;
import java.io.IOException;
import okhttp3.ah;
import okhttp3.ai;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements z {
    public static byte[] a(byte[] bArr, UpgradeEntity upgradeEntity, String str) {
        byte[] h;
        byte[] k = a.k(str);
        if (k != null && (h = a.h(k, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAl4r+YyI85RfCCHvJdPVkgsd86utSpN0x3ekKC9OIOKrNovqsIvPMJkglgnJV2sKKFdo6ktv8uY05nxMTgv/A9bnd3wR1+bQkAmR+sDeWZ7/WF+Ao2N3m3Mkwsiha6wYrdF9LvyNB1pp2Se5zGvkzvcDIUESDaWzrHdiZU6DBBvZLuufsUQV7qsL0nrb5r3x+YRLNAu3K7iOsvJrqtjUMa9fz0RLeXnJ2hxeu1i705Ons3hI9ZMM145BZeOizQ4SIwPXdOXkdBCAFD/21YOjDkcoDi1Z2O0x0sXVuR0v9bscs2g3JDA7bIhcnRUkZk2u6Vh4mWTiVhR1XaO5yYX95AQIDAQAB")) != null) {
            return a.j(bArr, h);
        }
        return null;
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        ah b = aVar.b(aVar.a());
        if (!b.q()) {
            return b;
        }
        try {
            return b.y().v(ai.n(b.x().a(), a(b.x().j(), null, b.t("x-cos-meta-config-s")))).C();
        } catch (FrozenUpgradeException e) {
            throw new IOException(e.errMsg);
        }
    }
}
