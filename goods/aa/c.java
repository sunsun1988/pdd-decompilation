package com.xunmeng.pinduoduo.goods.aa;

import com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> {
    private final ILongVideoManagerService b;

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: a */
    public void update(com.xunmeng.pinduoduo.goods.o.a aVar) {
        if (aVar == null) {
            return;
        }
        int i = aVar.f16111a;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 6 || i == 9) {
                        this.b.pauseVideo();
                        return;
                    }
                    return;
                }
                this.b.onFragmentDestroy();
                return;
            }
            this.b.onFragmentPause();
            return;
        }
        this.b.onFragmentResume();
    }

    public c(ILongVideoManagerService iLongVideoManagerService) {
        this.b = iLongVideoManagerService;
    }
}
