package com.xunmeng.pinduoduo.image_search.entity;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCBase.Size;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import com.xunmeng.pinduoduo.image_search.h.k;
import com.xunmeng.pinduoduo.image_search.h.q;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    private static String O;
    private ByteBuffer F;
    private ByteBuffer G;
    private int I;
    private ImageSearchBox J;
    private Size K;
    private String L;
    private int P;
    private String S;
    private int H = -1;
    private volatile boolean M = true;
    private int N = 0;
    private ByteBuffer Q = null;
    private boolean R = false;

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.nio.ByteBuffer x(java.nio.ByteBuffer r15, int r16, int r17) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.entity.f.x(java.nio.ByteBuffer, int, int):java.nio.ByteBuffer");
    }

    public synchronized ByteBuffer y(ByteBuffer byteBuffer, int i, int i2) {
        byte[] a2;
        boolean z;
        if (this.R) {
            return this.Q;
        }
        Logger.logI("PicBufferInfoEntity", "w=%d,h=%d,hash=%s", "0", Integer.valueOf(i), Integer.valueOf(i2), String.valueOf(l.q(this)));
        byte[] array = byteBuffer.array();
        try {
            byteBuffer.get(array, 0, byteBuffer.remaining());
        } catch (Exception e) {
            Logger.e("PicBufferInfoEntity", e);
            com.xunmeng.pinduoduo.app_search_common.g.c.a(548885, "PicBufferInfoEntity#handleYUV2RGB");
        }
        if (k.g()) {
            a2 = com.xunmeng.pinduoduo.image_search.h.a.b(i * i2 * 4, "PicBufferInfoEntity#handleYUV2RGB#rgb");
        } else {
            a2 = com.xunmeng.pinduoduo.image_search.h.a.a(i * i2 * 4, "PicBufferInfoEntity#handleYUV2RGB#rgb");
        }
        if (O == null) {
            O = MD5Utils.digest(a2);
        }
        PLog.logI("PicBufferInfoEntity", "callback rgbsize: " + a2.length + "md5 " + O, "0");
        boolean k = com.xunmeng.pinduoduo.image_search.h.d.k();
        PLog.logI("PicBufferInfoEntity", "data type=" + this.H + ",ab " + k, "0");
        int i3 = -54400;
        if (this.P != 0) {
            z = true;
        } else {
            z = false;
        }
        int i4 = this.H;
        if (1 == i4) {
            Size size = this.K;
            if (size != null) {
                i3 = com.xunmeng.pdd_av_foundation.pdd_media_core.b.b.a(array, a2, size.getWidth(), this.K.getHeight(), i, i2, 0, this.I, z);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073II", "0");
            }
        } else if (2 == i4) {
            Size size2 = this.K;
            if (size2 != null) {
                i3 = com.xunmeng.pdd_av_foundation.pdd_media_core.b.b.b(array, a2, size2.getWidth(), this.K.getHeight(), i, i2, 0, this.I, z);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073IQ", "0");
            }
        } else if (k) {
            com.xunmeng.pinduoduo.app_search_common.g.c.a(544445, "videoFrameType=" + this.H);
        }
        if (i3 != 0) {
            String str = "resultCode=" + i3;
            PLog.logE("PicBufferInfoEntity", "error code " + i3, "0");
            if (k) {
                com.xunmeng.pinduoduo.app_search_common.g.c.a(544446, str);
            }
            this.R = true;
            return null;
        }
        ByteBuffer wrap = ByteBuffer.wrap(a2);
        this.Q = wrap;
        this.R = true;
        return wrap;
    }

    private Size T(Size size, int i) {
        int min;
        int min2;
        Size size2 = this.K;
        if (size2 == null) {
            return null;
        }
        if (size2.getWidth() > this.K.getHeight()) {
            min = Math.max(size.getWidth(), size.getHeight());
        } else {
            min = Math.min(size.getWidth(), size.getHeight());
        }
        if (this.K.getHeight() > this.K.getWidth()) {
            min2 = Math.max(size.getWidth(), size.getHeight());
        } else {
            min2 = Math.min(size.getWidth(), size.getHeight());
        }
        if (i % 180 != 0) {
            int i2 = min;
            min = min2;
            min2 = i2;
        }
        return new Size(min, min2);
    }

    public boolean B() {
        if (this.G != null) {
            return true;
        }
        return false;
    }

    public boolean C() {
        return q.e(this.L);
    }

    public f a(int i, int i2) {
        this.K = new Size(i, i2);
        return this;
    }

    public Buffer f() {
        ByteBuffer byteBuffer = this.F;
        if (byteBuffer != null) {
            return byteBuffer.duplicate().rewind();
        }
        return null;
    }

    public Buffer h() {
        ByteBuffer byteBuffer = this.G;
        if (byteBuffer != null) {
            return byteBuffer.duplicate().rewind();
        }
        return null;
    }

    public f o() {
        this.N |= 1;
        return this;
    }

    public boolean q() {
        if ((this.F != null || this.G != null) && this.K != null && !TextUtils.isEmpty(this.L)) {
            return false;
        }
        return true;
    }

    public Bitmap t() {
        Size p;
        ByteBuffer w;
        if (this.G != null) {
            Size T = T(this.K, this.I);
            if (T == null || (w = w(this.G, T.getWidth(), T.getHeight())) == null) {
                return null;
            }
            Bitmap createBitmap = Bitmap.createBitmap(T.getWidth(), T.getHeight(), com.xunmeng.pinduoduo.image_search.h.e.a(w.duplicate().rewind(), T.getWidth(), T.getHeight()));
            createBitmap.copyPixelsFromBuffer(w.duplicate().rewind());
            return createBitmap;
        }
        Buffer f = f();
        if (f == null || (p = p()) == null) {
            return null;
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(p.getWidth(), p.getHeight(), com.xunmeng.pinduoduo.image_search.h.e.a(f, p.getWidth(), p.getHeight()));
        Buffer f2 = f();
        if (f2 == null) {
            return null;
        }
        createBitmap2.copyPixelsFromBuffer(f2);
        return createBitmap2;
    }

    public String toString() {
        return "PicBufferInfoEntity{byteBuffer=" + this.F + ", size=" + this.K + ", picSavePath='" + this.L + "', imageRotation=" + this.M + ", yuvByteBuffer=" + this.G + ", videoFrameType=" + this.H + '}';
    }

    public Bitmap u() {
        Size p;
        ByteBuffer w;
        if (this.G != null) {
            Size T = T(this.K, this.I);
            if (T == null || (w = w(this.G, T.getWidth(), T.getHeight())) == null) {
                return null;
            }
            Bitmap createBitmap = Bitmap.createBitmap(T.getWidth(), T.getHeight(), com.xunmeng.pinduoduo.image_search.h.e.a(w.duplicate().rewind(), T.getWidth(), T.getHeight()));
            createBitmap.copyPixelsFromBuffer(w.duplicate().rewind());
            return createBitmap;
        }
        Buffer f = f();
        if (f == null || (p = p()) == null) {
            return null;
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(p.getWidth(), p.getHeight(), com.xunmeng.pinduoduo.image_search.h.e.a(f, p.getWidth(), p.getHeight()));
        Buffer f2 = f();
        if (f2 == null) {
            return null;
        }
        createBitmap2.copyPixelsFromBuffer(f2);
        return com.xunmeng.pinduoduo.image_search.h.h.b(createBitmap2, 180, true, false, true, null);
    }

    public Bitmap v() {
        ByteBuffer w;
        if (this.G == null) {
            return t();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ih", "0");
        Size T = T(this.K, this.I);
        if (T == null || T.getWidth() == 0 || T.getHeight() == 0 || (w = w(this.G, T.getWidth(), T.getHeight())) == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(T.getWidth(), T.getHeight(), com.xunmeng.pinduoduo.image_search.h.e.a(w.duplicate().rewind(), T.getWidth(), T.getHeight()));
        createBitmap.copyPixelsFromBuffer(w.duplicate().rewind());
        return createBitmap;
    }

    public ByteBuffer w(ByteBuffer byteBuffer, int i, int i2) {
        if (com.xunmeng.pinduoduo.image_search.h.d.H()) {
            return y(byteBuffer, i, i2);
        }
        return x(byteBuffer, i, i2);
    }

    public void E(String str) {
        this.S = str;
    }

    public f b(int i) {
        this.P = i;
        return this;
    }

    public f c(Size size) {
        this.K = size;
        return this;
    }

    public f e(String str) {
        this.L = str;
        return this;
    }

    public f g(ByteBuffer byteBuffer) {
        this.F = byteBuffer;
        return this;
    }

    public f i(ByteBuffer byteBuffer) {
        this.G = byteBuffer;
        return this;
    }

    public f k(int i) {
        this.H = i;
        return this;
    }

    public f l(int i) {
        this.I = i;
        return this;
    }

    public f n(boolean z) {
        this.M = z;
        return this;
    }

    public void s(ImageSearchBox imageSearchBox) {
        this.J = imageSearchBox;
    }

    public int A() {
        return this.P;
    }

    public String D() {
        return this.S;
    }

    public String d() {
        return this.L;
    }

    public int j() {
        return this.H;
    }

    public boolean m() {
        return this.M;
    }

    public Size p() {
        return this.K;
    }

    public ImageSearchBox r() {
        return this.J;
    }

    public int z() {
        return this.I;
    }
}
