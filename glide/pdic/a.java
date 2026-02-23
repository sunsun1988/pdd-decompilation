package com.xunmeng.pinduoduo.glide.pdic;

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface a {
    void a(Context context);

    boolean b();

    int[] getPdicInfo(byte[] bArr) throws PdicIOException;

    int renderFrame(byte[] bArr, int i, Bitmap bitmap, int i2) throws PdicIOException;
}
