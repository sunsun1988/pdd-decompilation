package com.xunmeng.pinduoduo.glide.util;

import com.bumptech.glide.i.j;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final Set<Integer> b = new HashSet<Integer>() { // from class: com.xunmeng.pinduoduo.glide.util.ImageTypeParserUtil$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            add(1751476579);
            add(1835623985);
            add(1836279345);
            add(1751479928);
            add(1751479907);
            add(1751476600);
        }
    };
    private final j c;

    public ImageType a() throws IOException {
        String str;
        int b2 = this.c.b();
        if (b2 == 65496) {
            return ImageType.JPEG;
        }
        int b3 = ((b2 << 16) & (-65536)) | (this.c.b() & 65535);
        if (b3 == -1991225785) {
            this.c.d(21L);
            if (this.c.f() >= 3) {
                return ImageType.PNG_A;
            }
            return ImageType.PNG;
        } else if (b3 == 1885628771) {
            return ImageType.PDIC;
        } else {
            if (b3 == 1380533830) {
                return ImageType.WEBP_STATIC;
            }
            if ((b3 >> 8) == 4671814) {
                return ImageType.GIF;
            }
            int b4 = ((this.c.b() << 16) & (-65536)) | (this.c.b() & 65535);
            int b5 = ((-65536) & (this.c.b() << 16)) | (65535 & this.c.b());
            if (b4 == 1718909296 && b.contains(Integer.valueOf(b5))) {
                return ImageType.HEIC;
            }
            try {
                str = String.format("%08x%08x%08x", Integer.valueOf(b3), Integer.valueOf(b4), Integer.valueOf(b5));
            } catch (Exception e) {
                Logger.logE("Image.TypeParserUtil", "String.format occur e:" + e + ", " + b3 + ", " + b4 + ", " + b5, "0");
                str = com.pushsdk.a.d;
            }
            Logger.logI("Image.TypeParserUtil", "unknown image type, first12Bytes:" + str, "0");
            HashMap hashMap = new HashMap(2);
            l.I(hashMap, "imageHeader", str);
            com.xunmeng.pinduoduo.glide.monitor.d.c(com.xunmeng.pinduoduo.glide.monitor.l.c(), -4, hashMap);
            return ImageType.UNKNOWN;
        }
    }

    public a(InputStream inputStream) {
        this.c = new j(inputStream);
    }
}
