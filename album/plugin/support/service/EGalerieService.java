package com.xunmeng.pinduoduo.album.plugin.support.service;

import com.xunmeng.pinduoduo.common.upload.b.f;
import com.xunmeng.pinduoduo.common.upload.entity.c;
import com.xunmeng.pinduoduo.common.upload.entity.e;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EGalerieService {
    private static EGalerieService b;

    /* renamed from: a  reason: collision with root package name */
    private GalerieService f6267a = null;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class UploadImageReq {

        /* renamed from: a  reason: collision with root package name */
        boolean f6269a;
        String b;
        IUploadImageCallback c;
        byte[] d;
        String e;
        String f;
        String g;

        /* compiled from: Pdd */
        /* loaded from: classes3.dex */
        public static class Builder {

            /* renamed from: a  reason: collision with root package name */
            boolean f6270a;
            String b;
            IUploadImageCallback c;
            byte[] d;
            String e;
            String f;
            String g;

            public static Builder create() {
                return new Builder();
            }

            public UploadImageReq build() {
                UploadImageReq uploadImageReq = new UploadImageReq();
                uploadImageReq.b = this.b;
                uploadImageReq.c = this.c;
                uploadImageReq.d = this.d;
                uploadImageReq.e = this.e;
                uploadImageReq.f = this.f;
                uploadImageReq.g = this.g;
                uploadImageReq.f6269a = this.f6270a;
                return uploadImageReq;
            }

            public Builder bucketTag(String str) {
                this.b = str;
                return this;
            }

            public Builder callback(IUploadImageCallback iUploadImageCallback) {
                this.c = iUploadImageCallback;
                return this;
            }

            public Builder filePath(String str) {
                this.f = str;
                return this;
            }

            public Builder imageBytes(byte[] bArr) {
                this.d = bArr;
                return this;
            }

            public Builder mediaType(String str) {
                this.e = str;
                return this;
            }

            public Builder needFillAccessToken(boolean z) {
                this.f6270a = z;
                return this;
            }

            public Builder setUploadHost(String str) {
                this.g = str;
                return this;
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes3.dex */
        public interface IUploadImageCallback {
            void onFinish(int i, String str, String str2);
        }
    }

    public static synchronized EGalerieService getInstance() {
        EGalerieService eGalerieService;
        synchronized (EGalerieService.class) {
            if (b == null) {
                EGalerieService eGalerieService2 = new EGalerieService();
                b = eGalerieService2;
                eGalerieService2.f6267a = GalerieService.getInstance();
            }
            eGalerieService = b;
        }
        return eGalerieService;
    }

    public void asyncUpload(final UploadImageReq uploadImageReq) {
        e.a I = e.a.I();
        I.N(uploadImageReq.b);
        I.R(uploadImageReq.d);
        I.O(uploadImageReq.e);
        I.M(uploadImageReq.f);
        I.P(uploadImageReq.g);
        I.L(uploadImageReq.f6269a);
        I.T(new f() { // from class: com.xunmeng.pinduoduo.album.plugin.support.service.EGalerieService.1
            @Override // com.xunmeng.pinduoduo.common.upload.b.f
            public void onFinish(int i, String str, e eVar, c cVar) {
                String str2;
                if (cVar != null) {
                    str2 = cVar.j();
                } else {
                    str2 = null;
                }
                uploadImageReq.c.onFinish(i, str, str2);
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.f
            public void onProgressChange(long j, long j2, e eVar) {
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.f
            public void onStart(e eVar) {
            }
        });
        this.f6267a.asyncUpload(I.J());
    }
}
