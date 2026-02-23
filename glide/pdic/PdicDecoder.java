package com.xunmeng.pinduoduo.glide.pdic;

import android.content.Context;
import android.graphics.Bitmap;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PdicDecoder implements a {
    private boolean c = false;

    public native Bitmap decodeBytesArray(byte[] bArr, int i) throws PdicIOException;

    @Override // com.xunmeng.pinduoduo.glide.pdic.a
    public native int[] getPdicInfo(byte[] bArr) throws PdicIOException;

    @Override // com.xunmeng.pinduoduo.glide.pdic.a
    public native int renderFrame(byte[] bArr, int i, Bitmap bitmap, int i2) throws PdicIOException;

    @Override // com.xunmeng.pinduoduo.glide.pdic.a
    public void a(Context context) {
        if (this.c) {
            return;
        }
        try {
            if (com.xunmeng.pinduoduo.glide.e.a.l(context, "PdicDecoder")) {
                com.xunmeng.pinduoduo.glide.e.a.m(context, "PdicDecoder");
                this.c = true;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073yr", "0");
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073ys", "0");
                this.c = false;
            }
        } catch (Throwable th) {
            Logger.logE("Image.PdicDecoder", "loadLibrary PdicDecoder error:" + th, "0");
            this.c = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.glide.pdic.a
    public boolean b() {
        return this.c;
    }
}
