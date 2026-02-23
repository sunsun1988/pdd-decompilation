package com.xunmeng.pinduoduo.face_anti_spoofing_ui.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.upload.entity.d;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.faceantispoofing.b.m;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g implements com.xunmeng.pinduoduo.common.upload.b.e {
    private f e;

    public void a(String str, boolean z, f fVar) {
        String str2;
        this.e = fVar;
        if (z) {
            str2 = "northstar-tag";
        } else {
            str2 = "los-face-unlogin-input-tag";
        }
        GalerieService.getInstance().asyncUpload(d.a.M().V(str).W(str2).X("application/zip").T(z).ai(true).ag(this).N());
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.e
    public void d(int i, String str, com.xunmeng.pinduoduo.common.upload.entity.d dVar, String str2) {
        Logger.logI("FaceAntiSpoofing.UploadFileService", "response url: " + str2, "0");
        this.e.a(str2);
        m.h(dVar.aC());
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.e
    public void b(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        Logger.logI("FaceAntiSpoofing.UploadFileService", String.valueOf(dVar), "0");
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.e
    public void c(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
    }
}
