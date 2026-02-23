package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.bean.AlmightyAiCode;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCBase.Size;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public boolean f16572a;
    private com.xunmeng.almighty.service.ai.a m;
    private int[] n;
    private volatile boolean o;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final p f16573a = new p();
    }

    public void f() {
        this.o = false;
        this.f16572a = false;
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.m, r.f16575a);
    }

    public void c(com.xunmeng.almighty.service.ai.a aVar, final com.xunmeng.almighty.service.ai.bean.b bVar, final com.xunmeng.pinduoduo.arch.foundation.a.a<Boolean> aVar2) {
        this.m = aVar;
        aVar.n(NewBaseApplication.getContext(), bVar, new com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.b>() { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.p.1
            @Override // com.xunmeng.almighty.bean.AlmightyCallback
            /* renamed from: e */
            public void callback(com.xunmeng.almighty.bean.b bVar2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ka\u0005\u0007%s\u0005\u0007%s", "0", String.valueOf(com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar2)), bVar.f2043a);
                if (com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar2) != AlmightyAiCode.SUCCESS.getValue()) {
                    if (com.xunmeng.pinduoduo.image_search.h.d.k()) {
                        com.xunmeng.pinduoduo.app_search_common.g.c.a(546664, String.valueOf(com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar2)));
                    }
                    aVar2.a(false);
                    return;
                }
                p.this.f16572a = true;
                aVar2.a(true);
            }

            @Override // com.xunmeng.almighty.bean.c
            public void a() {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073JD", "0");
            }
        });
    }

    public void d(int i, com.xunmeng.pinduoduo.image_search.entity.f fVar, final com.xunmeng.pinduoduo.arch.foundation.a.a<com.xunmeng.almighty.service.ai.c.a> aVar) {
        boolean z;
        int length;
        ByteBuffer wrap;
        boolean z2;
        HashMap hashMap = new HashMap();
        Size p = fVar.p();
        if (p == null) {
            return;
        }
        int[] iArr = {1, 3, p.getHeight(), p.getWidth()};
        Buffer h = fVar.h();
        if (!(h instanceof ByteBuffer)) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h;
        if (com.xunmeng.pinduoduo.image_search.h.d.G()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073K4", "0");
            byte[] array = byteBuffer.array();
            int j = fVar.j();
            int z3 = fVar.z();
            if (fVar.A() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image", new com.xunmeng.almighty.service.ai.a.l(array, iArr, j, z3, z2, false));
        } else {
            byte[] a2 = com.xunmeng.pinduoduo.image_search.h.a.a(byteBuffer.capacity(), "LocalFocusAlmightyManager#detectByYuv");
            byteBuffer.get(a2);
            int j2 = fVar.j();
            int z4 = fVar.z();
            if (fVar.A() != 0) {
                z = true;
            } else {
                z = false;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image", new com.xunmeng.almighty.service.ai.a.l(a2, iArr, j2, z4, z, false));
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.order(ByteOrder.nativeOrder());
        allocate.putInt(i);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "frame_id", new com.xunmeng.almighty.service.ai.a.h(allocate, this.n, 3));
        ByteBuffer allocate2 = ByteBuffer.allocate(4);
        allocate2.order(ByteOrder.nativeOrder());
        allocate2.putFloat(com.xunmeng.pinduoduo.image_search.new_version.y.a().h());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "download_init_time", new com.xunmeng.almighty.service.ai.a.h(allocate2, this.n, 3));
        String phoneModelWithManufacturer = DeviceUtil.getPhoneModelWithManufacturer();
        try {
            byte[] bytes = phoneModelWithManufacturer.getBytes("utf-8");
            length = bytes.length;
            wrap = ByteBuffer.wrap(bytes);
        } catch (UnsupportedEncodingException e) {
            Logger.e("PDD.LocalFocusAlmightyManager", e);
            byte[] bytes2 = phoneModelWithManufacturer.getBytes();
            length = bytes2.length;
            wrap = ByteBuffer.wrap(bytes2);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "device", new com.xunmeng.almighty.service.ai.a.h(wrap, new int[]{1, 1, 1, length}, 3));
        final com.xunmeng.almighty.service.ai.b.a a3 = com.xunmeng.almighty.service.ai.b.a.c().a(hashMap);
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.m, new com.xunmeng.pinduoduo.chat.api.foundation.c(a3, aVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.q

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.almighty.service.ai.b.a f16574a;
            private final com.xunmeng.pinduoduo.arch.foundation.a.a b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.almighty.service.ai.a) obj).v(this.f16574a, new AlmightyCallback(this.b) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.s

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.arch.foundation.a.a f16576a;

                    @Override // com.xunmeng.almighty.bean.AlmightyCallback
                    public void callback(Object obj2) {
                        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f16576a, new com.xunmeng.pinduoduo.chat.api.foundation.c((com.xunmeng.almighty.service.ai.c.a) obj2) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.t

                            /* renamed from: a  reason: collision with root package name */
                            private final com.xunmeng.almighty.service.ai.c.a f16577a;

                            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                            public void accept(Object obj3) {
                                ((com.xunmeng.pinduoduo.arch.foundation.a.a) obj3).a(this.f16577a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f16577a = r1;
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16576a = r1;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16574a = a3;
                this.b = aVar;
            }
        });
    }

    public boolean e() {
        if (this.f16572a && i.e()) {
            return true;
        }
        return false;
    }

    private p() {
        this.f16572a = false;
        this.n = new int[]{1, 1, 1, 4};
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073JH", "0");
    }

    public void h(boolean z) {
        this.o = z;
    }

    public static p b() {
        return a.f16573a;
    }

    public boolean g() {
        return this.o;
    }
}
