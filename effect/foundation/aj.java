package com.xunmeng.pinduoduo.effect.foundation;

import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCBase.TronApi;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aj implements com.xunmeng.effect_core_api.foundation.p {
    private static final boolean d = com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_use_convertNV12ToRGBA_69600", true);

    @Override // com.xunmeng.effect_core_api.foundation.p
    public int b(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        if (d) {
            return TronApi.convertNv12ToRGBA(bArr, bArr2, i, i2, i3, i4, i5, i6, z);
        }
        int i7 = i * i2;
        int i8 = (i7 * 3) / 2;
        while (i7 < i8) {
            byte b = bArr[i7];
            int i9 = i7 + 1;
            bArr[i7] = bArr[i9];
            bArr[i9] = b;
            i7 += 2;
        }
        return com.xunmeng.pdd_av_foundation.pdd_media_core.b.b.a(bArr, bArr2, i, i2, i3, i4, i5, i6, z);
    }

    @Override // com.xunmeng.effect_core_api.foundation.p
    public int a(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        return com.xunmeng.pdd_av_foundation.pdd_media_core.b.b.b(bArr, bArr2, i, i2, i3, i4, i5, i6, z);
    }

    @Override // com.xunmeng.effect_core_api.foundation.p
    public int c(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        return com.xunmeng.pdd_av_foundation.pdd_media_core.b.b.a(bArr, bArr2, i, i2, i3, i4, i5, i6, z);
    }
}
