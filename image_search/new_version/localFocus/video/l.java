package com.xunmeng.pinduoduo.image_search.new_version.localFocus.video;

import android.graphics.Bitmap;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.bean.AlmightyAiCode;
import com.xunmeng.almighty.service.ai.config.AiMode;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.almighty.service.ai.a f16586a = com.xunmeng.almighty.service.ai.a.V();

    public void b(String str, int i, final com.xunmeng.pinduoduo.arch.foundation.a.a<Boolean> aVar) {
        String str2;
        if (this.f16586a == null) {
            return;
        }
        if (i == 1) {
            str2 = "image_search_mobile_video";
        } else {
            str2 = "thin_image_search_mobile_video";
        }
        final com.xunmeng.almighty.service.ai.bean.b b = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.b(str2, AiMode.REALTIME, str);
        this.f16586a.n(NewBaseApplication.getContext(), b, new com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.b>() { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.l.1
            @Override // com.xunmeng.almighty.bean.AlmightyCallback
            /* renamed from: e */
            public void callback(com.xunmeng.almighty.bean.b bVar) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kk\u0005\u0007%s\u0005\u0007%s", "0", String.valueOf(com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar)), b.f2043a);
                if (com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar) != AlmightyAiCode.SUCCESS.getValue()) {
                    aVar.a(false);
                } else {
                    aVar.a(true);
                }
            }

            @Override // com.xunmeng.almighty.bean.c
            public void a() {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kj", "0");
            }
        });
    }

    public com.xunmeng.almighty.service.ai.c.a c(int i, Bitmap bitmap) {
        int length;
        ByteBuffer wrap;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image", new com.xunmeng.almighty.service.ai.a.e(bitmap));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.order(ByteOrder.nativeOrder());
        allocate.putInt(i);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "frame_id", new com.xunmeng.almighty.service.ai.a.h(allocate, new int[]{1, 1, 1, 4}, 3));
        String phoneModelWithManufacturer = DeviceUtil.getPhoneModelWithManufacturer();
        try {
            byte[] bytes = phoneModelWithManufacturer.getBytes("utf-8");
            length = bytes.length;
            wrap = ByteBuffer.wrap(bytes);
        } catch (UnsupportedEncodingException e) {
            ThrowableExtension.printStackTrace(e);
            byte[] bytes2 = phoneModelWithManufacturer.getBytes();
            length = bytes2.length;
            wrap = ByteBuffer.wrap(bytes2);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "device", new com.xunmeng.almighty.service.ai.a.h(wrap, new int[]{1, 1, 1, length}, 3));
        com.xunmeng.almighty.service.ai.b.a a2 = com.xunmeng.almighty.service.ai.b.a.c().a(hashMap);
        com.xunmeng.almighty.service.ai.a aVar = this.f16586a;
        if (aVar != null) {
            return aVar.u(a2);
        }
        return null;
    }

    public void d() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f16586a, m.f16587a);
    }
}
