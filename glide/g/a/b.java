package com.xunmeng.pinduoduo.glide.g.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap a(android.content.Context r7, android.graphics.Bitmap r8, int r9) throws android.renderscript.RSRuntimeException {
        /*
            r0 = 23
            r1 = 0
            android.renderscript.RenderScript r7 = android.renderscript.RenderScript.create(r7)     // Catch: java.lang.Throwable -> L6c
            android.renderscript.RenderScript$RSMessageHandler r2 = new android.renderscript.RenderScript$RSMessageHandler     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r7.setMessageHandler(r2)     // Catch: java.lang.Throwable -> L66
            android.renderscript.Allocation$MipmapControl r2 = android.renderscript.Allocation.MipmapControl.MIPMAP_NONE     // Catch: java.lang.Throwable -> L66
            r3 = 1
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createFromBitmap(r7, r8, r2, r3)     // Catch: java.lang.Throwable -> L66
            android.renderscript.Type r3 = r2.getType()     // Catch: java.lang.Throwable -> L63
            android.renderscript.Allocation r3 = android.renderscript.Allocation.createTyped(r7, r3)     // Catch: java.lang.Throwable -> L63
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L5e
            r5 = 17
            if (r4 < r5) goto L56
            android.renderscript.Element r4 = android.renderscript.Element.U8_4(r7)     // Catch: java.lang.Throwable -> L5e
            android.renderscript.ScriptIntrinsicBlur r1 = android.renderscript.ScriptIntrinsicBlur.create(r7, r4)     // Catch: java.lang.Throwable -> L5e
            r1.setInput(r2)     // Catch: java.lang.Throwable -> L5e
            float r9 = (float) r9     // Catch: java.lang.Throwable -> L5e
            r1.setRadius(r9)     // Catch: java.lang.Throwable -> L5e
            r1.forEach(r3)     // Catch: java.lang.Throwable -> L5e
            r3.copyTo(r8)     // Catch: java.lang.Throwable -> L5e
            if (r7 == 0) goto L46
            int r9 = android.os.Build.VERSION.SDK_INT
            if (r9 < r0) goto L43
            android.renderscript.RenderScript.releaseAllContexts()
            goto L46
        L43:
            r7.destroy()
        L46:
            if (r2 == 0) goto L4b
            r2.destroy()
        L4b:
            if (r3 == 0) goto L50
            r3.destroy()
        L50:
            if (r1 == 0) goto L55
            r1.destroy()
        L55:
            return r8
        L56:
            android.renderscript.RSRuntimeException r8 = new android.renderscript.RSRuntimeException     // Catch: java.lang.Throwable -> L5e
            java.lang.String r9 = "Build.VERSION.SDK_INT is lower than 17"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L5e
            throw r8     // Catch: java.lang.Throwable -> L5e
        L5e:
            r8 = move-exception
            r6 = r1
            r1 = r7
            r7 = r6
            goto L70
        L63:
            r8 = move-exception
            r3 = r1
            goto L69
        L66:
            r8 = move-exception
            r2 = r1
            r3 = r2
        L69:
            r1 = r7
            r7 = r3
            goto L70
        L6c:
            r8 = move-exception
            r7 = r1
            r2 = r7
            r3 = r2
        L70:
            if (r1 == 0) goto L7d
            int r9 = android.os.Build.VERSION.SDK_INT
            if (r9 < r0) goto L7a
            android.renderscript.RenderScript.releaseAllContexts()
            goto L7d
        L7a:
            r1.destroy()
        L7d:
            if (r2 == 0) goto L82
            r2.destroy()
        L82:
            if (r3 == 0) goto L87
            r3.destroy()
        L87:
            if (r7 == 0) goto L8c
            r7.destroy()
        L8c:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.glide.g.a.b.a(android.content.Context, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }
}
