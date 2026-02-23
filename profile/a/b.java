package com.xunmeng.pinduoduo.profile.a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.concurrent.Callable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements Callable<com.xunmeng.pinduoduo.profile.entity.c> {
    private String b;

    private byte[] c(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    private void d(String str) {
        Logger.logI("profile.UpdateAvatarTask", "saveAlbum:" + str, "0");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StorageApi.l(StorageApi.Params.p().q(new File(str)).z(SceneType.PROFILE).x(true).w(".jpg").u(StorageApi.Params.FileType.IMAGE).y(false).A(), new com.xunmeng.pinduoduo.sensitive_api.storage.e() { // from class: com.xunmeng.pinduoduo.profile.a.b.1
            @Override // com.xunmeng.pinduoduo.sensitive_api.storage.e
            public void a(int i) {
                Logger.logI("profile.UpdateAvatarTask", "result:" + i, "0");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
    @Override // java.util.concurrent.Callable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.profile.entity.c call() {
        /*
            Method dump skipped, instructions count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.profile.a.b.call():com.xunmeng.pinduoduo.profile.entity.c");
    }

    public b(String str) {
        this.b = str;
    }
}
