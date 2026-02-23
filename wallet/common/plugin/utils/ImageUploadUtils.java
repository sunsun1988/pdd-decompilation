package com.xunmeng.pinduoduo.wallet.common.plugin.utils;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.image_compress.a.a;
import com.xunmeng.pdd_av_foundation.image_compress.config.ImageCompressConfig;
import com.xunmeng.pinduoduo.common.upload.entity.c;
import com.xunmeng.pinduoduo.common.upload.entity.e;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.wallet.common.plugin.proxy.ProxyApi;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ImageUploadUtils {
    private final ImageCompressConfig mCompressConfig;
    private a mImageCompressProcessor;

    private a getImageCompressProcessor() {
        if (this.mImageCompressProcessor == null) {
            this.mImageCompressProcessor = new a(NewBaseApplication.getContext(), this.mCompressConfig);
        }
        return this.mImageCompressProcessor;
    }

    private static String getInternalTempPath(a aVar, String str) {
        return aVar.g() + File.separator + "wallet-" + str;
    }

    public static String uploadImage(String str, String str2, String str3, int[] iArr) {
        Logger.logI(str, "\u0005\u00075Ie", "0");
        e J = e.a.I().L(true).N(str2).U(true).O("image/jpeg").M(str3).J();
        J.at(true);
        c syncUpload = GalerieService.getInstance().syncUpload(J);
        Logger.logI(str, "\u0005\u00075Is\u0005\u0007%s\u0005\u0007%s", "0", str3, syncUpload);
        if (syncUpload != null) {
            iArr[0] = (int) syncUpload.k();
            iArr[1] = (int) syncUpload.l();
            return syncUpload.j();
        }
        return null;
    }

    public String processCompressImage(String str, String str2, String str3) {
        String str4 = com.pushsdk.a.d;
        try {
            str4 = com.xunmeng.pinduoduo.sensitive_api.c.v(str3, getInternalTempPath(getImageCompressProcessor(), str2), true);
            String c = getImageCompressProcessor().c(str4);
            Logger.logI(str, "\u0005\u00075HW\u0005\u0007%s\u0005\u0007%s", "0", str4, c);
            if (getImageCompressProcessor().l()) {
                return null;
            }
            return c;
        } finally {
            ProxyApi.deleteFile(str, str4);
        }
    }

    public void release() {
        a aVar = this.mImageCompressProcessor;
        if (aVar != null) {
            aVar.n();
        }
    }

    public ImageUploadUtils(ImageCompressConfig imageCompressConfig) {
        this.mCompressConfig = imageCompressConfig == null ? new ImageCompressConfig() : imageCompressConfig;
    }
}
