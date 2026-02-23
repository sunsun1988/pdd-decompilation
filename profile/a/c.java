package com.xunmeng.pinduoduo.profile.a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.live_base_interface.ILiveModuleService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.upload.b.f;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.entity.e;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.router.Router;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements Callable<com.xunmeng.pinduoduo.profile.entity.c> {

    /* renamed from: a  reason: collision with root package name */
    public final String f19616a;

    private byte[] g(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b */
    public com.xunmeng.pinduoduo.profile.entity.c call() {
        final com.xunmeng.pinduoduo.profile.entity.c cVar = new com.xunmeng.pinduoduo.profile.entity.c();
        byte[] f = f();
        if (f != null && f.length > 0) {
            e.a I = e.a.I();
            I.L(true);
            GalerieService.getInstance().syncUpload(I.R(f).N("pddavatar").S(UploadFileConstant.SpecificImageUploadType.AVA_TAR_IMAGE).T(new f() { // from class: com.xunmeng.pinduoduo.profile.a.c.1
                @Override // com.xunmeng.pinduoduo.common.upload.b.f
                public void onFinish(int i, String str, com.xunmeng.pinduoduo.common.upload.entity.e eVar, com.xunmeng.pinduoduo.common.upload.entity.c cVar2) {
                    String str2;
                    Logger.logI("profile.UpdateAvatarTaskV2", "UploadImageReq onFinish, errorCode: " + i + ", errorMsg: " + str + ", imageUploadResponse = " + cVar2, "0");
                    if (cVar2 != null) {
                        str2 = cVar2.j();
                    } else {
                        str2 = null;
                    }
                    if (TextUtils.isEmpty(str2)) {
                        cVar.f19620a = false;
                        cVar.b = "upload failed";
                        return;
                    }
                    cVar.f19620a = true;
                    cVar.b = str2;
                    boolean k = a.k();
                    Logger.logI("profile.UpdateAvatarTaskV2", "abDefendSaveAlbum:" + k, "0");
                    if (k) {
                        boolean liveAutoSaveAlbumSettingValue = ((ILiveModuleService) Router.build("ILiveModuleService").getModuleService(ILiveModuleService.class)).getLiveAutoSaveAlbumSettingValue();
                        Logger.logI("profile.UpdateAvatarTaskV2", "autoSaveAlbumEnable:" + liveAutoSaveAlbumSettingValue, "0");
                        if (liveAutoSaveAlbumSettingValue) {
                            c cVar3 = c.this;
                            cVar3.d(cVar3.f19616a);
                        }
                    }
                    if (i != 0) {
                        HashMap<String, String> hashMap = new HashMap<>();
                        l.K(hashMap, "custom_errorCode", String.valueOf(i));
                        l.K(hashMap, "custom_errorMsg", str);
                        c.this.c(hashMap);
                    }
                }

                @Override // com.xunmeng.pinduoduo.common.upload.b.f
                public void onStart(com.xunmeng.pinduoduo.common.upload.entity.e eVar) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bz", "0");
                }

                @Override // com.xunmeng.pinduoduo.common.upload.b.f
                public void onProgressChange(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.e eVar) {
                }
            }).J());
        } else {
            cVar.f19620a = false;
            cVar.b = "image data is null";
        }
        return cVar;
    }

    public void c(HashMap<String, String> hashMap) {
        ITracker.PMMReport().customReport(new c.a().q(90916L).n(hashMap).v());
    }

    public void d(String str) {
        Logger.logI("profile.UpdateAvatarTaskV2", "saveAlbum:" + str, "0");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StorageApi.l(StorageApi.Params.p().q(new File(str)).z(SceneType.PROFILE).x(true).w(".jpg").u(StorageApi.Params.FileType.IMAGE).y(false).A(), d.b);
    }

    public c(String str) {
        this.f19616a = str;
    }

    private byte[] f() {
        Bitmap g;
        Object obj;
        if (a.l()) {
            Bitmap e = com.xunmeng.pinduoduo.basekit.util.d.e(NewBaseApplication.b, this.f19616a, null);
            int height = e.getHeight();
            int width = e.getWidth();
            Logger.logI("profile.UpdateAvatarTaskV2", "abDefendAvatarCompress, before compress, Byte count:" + (e.getByteCount() / 8) + ", height:" + height + ", width:" + width, "0");
            float g2 = com.xunmeng.pinduoduo.basekit.commonutil.b.g(a.m(), 960.0f);
            if (g2 == height && g2 == width) {
                g = e;
            } else {
                g = com.xunmeng.pinduoduo.basekit.util.d.g(e, g2, g2);
            }
            byte[] g3 = g(g);
            StringBuilder sb = new StringBuilder();
            sb.append("after compress, Byte count:");
            if (g != null) {
                obj = Integer.valueOf(g.getByteCount() / 8);
            } else {
                obj = com.pushsdk.a.d;
            }
            sb.append(obj);
            sb.append(", scale ratio:");
            sb.append(g2 / e.getWidth());
            Logger.logI("profile.UpdateAvatarTaskV2", sb.toString(), "0");
            return g3;
        }
        return com.xunmeng.pinduoduo.basekit.util.d.h(com.xunmeng.pinduoduo.basekit.util.d.e(NewBaseApplication.b, this.f19616a, null), 204800L);
    }
}
