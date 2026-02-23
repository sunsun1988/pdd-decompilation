package com.xunmeng.pinduoduo.review.utils;

import android.text.TextUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s {
    public static String a(String str) {
        File file = new File(StorageApi.p(SceneType.GOODS), str);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.review.utils.SensitiveUtils#getVideoFilePath");
        }
        return new File(file, System.currentTimeMillis() + ".mp4").getAbsolutePath();
    }

    public static boolean c(File file) {
        if (file == null) {
            return false;
        }
        return StorageApi.n(StorageApi.Params.p().q(file).z(SceneType.GOODS).u(StorageApi.Params.FileType.IMAGE).x(true).A());
    }

    public static boolean d(File file) {
        if (file == null) {
            return false;
        }
        return StorageApi.n(StorageApi.Params.p().q(file).z(SceneType.GOODS).u(StorageApi.Params.FileType.VIDEO).x(true).A());
    }

    public static void e(List<File> list, String str) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                f((File) V.next(), str);
            }
        }
    }

    public static void f(File file, String str) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            StorageApi.i(file, str);
        } else {
            StorageApi.h(file, str);
        }
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return c(GlideUtils.with(NewBaseApplication.getContext()).load(str).diskCacheStrategy(DiskCacheStrategy.RESULT).downloadOnly());
    }
}
