package com.xunmeng.pinduoduo.image_search.new_version.localFocus.video;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static VideoSearchOutput a(com.xunmeng.almighty.service.ai.c.a aVar) {
        if (aVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ku", "0");
            return null;
        }
        Map<String, com.xunmeng.almighty.service.ai.a.a> e = aVar.e();
        if (e == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kv", "0");
            return null;
        }
        com.xunmeng.almighty.service.ai.a.a aVar2 = (com.xunmeng.almighty.service.ai.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(e, "video_result");
        if (aVar2 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kw", "0");
            return null;
        }
        ByteBuffer a2 = aVar2.a();
        if (a2 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kx", "0");
            return null;
        }
        a2.rewind();
        if (aVar2.b().length < 4) {
            return null;
        }
        byte[] a3 = com.xunmeng.pinduoduo.image_search.h.a.a(com.xunmeng.pinduoduo.aop_defensor.l.b(aVar2.b(), 0) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar2.b(), 1) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar2.b(), 2) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar2.b(), 3), "ImageSearchVideoOutputParser#parse");
        a2.get(a3);
        VideoSearchOutput videoSearchOutput = (VideoSearchOutput) com.xunmeng.pinduoduo.chat.api.foundation.f.a(new String(a3), VideoSearchOutput.class);
        videoSearchOutput.setImages(d(e));
        return videoSearchOutput;
    }

    public static String b(com.xunmeng.almighty.service.ai.c.a aVar) {
        if (aVar == null) {
            return com.pushsdk.a.d;
        }
        return c(aVar.e());
    }

    private static String c(Map<String, com.xunmeng.almighty.service.ai.a.a> map) {
        com.xunmeng.almighty.service.ai.a.a aVar = (com.xunmeng.almighty.service.ai.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "video_info");
        if (aVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073KC", "0");
            return com.pushsdk.a.d;
        }
        ByteBuffer a2 = aVar.a();
        if (a2 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073KD", "0");
            return com.pushsdk.a.d;
        }
        a2.rewind();
        if (aVar.b().length < 4) {
            return com.pushsdk.a.d;
        }
        byte[] a3 = com.xunmeng.pinduoduo.image_search.h.a.a(com.xunmeng.pinduoduo.aop_defensor.l.b(aVar.b(), 0) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar.b(), 1) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar.b(), 2) * com.xunmeng.pinduoduo.aop_defensor.l.b(aVar.b(), 3), "ImageSearchVideoOutputParser#getInfo");
        a2.get(a3);
        return new String(a3);
    }

    private static List<byte[]> d(Map<String, com.xunmeng.almighty.service.ai.a.a> map) {
        ArrayList arrayList = null;
        if (((com.xunmeng.almighty.service.ai.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "frames_jpeg")) == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073L5", "0");
            return null;
        }
        com.xunmeng.almighty.service.ai.a.a aVar = (com.xunmeng.almighty.service.ai.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "frames_jpeg");
        if (aVar != null) {
            arrayList = new ArrayList();
            if (aVar instanceof com.xunmeng.almighty.service.ai.a.i) {
                Object g = ((com.xunmeng.almighty.service.ai.a.i) aVar).g();
                if (g instanceof com.xunmeng.almighty.service.ai.a.a[]) {
                    for (com.xunmeng.almighty.service.ai.a.a aVar2 : (com.xunmeng.almighty.service.ai.a.a[]) g) {
                        ByteBuffer a2 = aVar2.a();
                        if (a2 != null) {
                            if (com.xunmeng.pinduoduo.image_search.h.d.G()) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00073L6", "0");
                                arrayList.add(a2.array());
                            } else {
                                a2.rewind();
                                byte[] a3 = com.xunmeng.pinduoduo.image_search.h.a.a(a2.limit(), "ImageSearchVideoOutputParser#getFramesJpeg");
                                a2.get(a3);
                                arrayList.add(a3);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
