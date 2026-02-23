package com.xunmeng.pinduoduo.chat.chatBiz.a;

import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int c(Photo photo, Photo photo2) {
        if (photo == null && photo2 == null) {
            return 0;
        }
        if (photo == null) {
            return 1;
        }
        if (photo2 == null) {
            return -1;
        }
        long ts = photo.getTs();
        long ts2 = photo2.getTs();
        if (ts > ts2) {
            return -1;
        }
        if (ts < ts2) {
            return 1;
        }
        return (com.xunmeng.pinduoduo.basekit.commonutil.b.b(photo2.getMsgId()) > com.xunmeng.pinduoduo.basekit.commonutil.b.b(photo.getMsgId()) ? 1 : (com.xunmeng.pinduoduo.basekit.commonutil.b.b(photo2.getMsgId()) == com.xunmeng.pinduoduo.basekit.commonutil.b.b(photo.getMsgId()) ? 0 : -1));
    }

    public void b(List<Photo> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Collections.sort(list, p.f9775a);
        }
    }

    public void a(List<Photo> list) {
        b(list);
    }
}
