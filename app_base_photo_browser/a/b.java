package com.xunmeng.pinduoduo.app_base_photo_browser.a;

import android.text.TextUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static boolean b(File file) {
        if (file == null) {
            return false;
        }
        return StorageApi.n(StorageApi.Params.p().q(file).z(SceneType.BASIC_SUPPORT).u(StorageApi.Params.FileType.IMAGE).x(true).A());
    }

    public static boolean c(File file) {
        if (file == null) {
            return false;
        }
        return StorageApi.n(StorageApi.Params.p().q(file).z(SceneType.BASIC_SUPPORT).u(StorageApi.Params.FileType.VIDEO).x(true).A());
    }

    public static String d(String str) {
        File file = new File(StorageApi.p(SceneType.BASIC_SUPPORT), str);
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.app_base_photo_browser.a.c_3#b");
        }
        return new File(file, System.currentTimeMillis() + ".mp4").getAbsolutePath();
    }

    public static void e(List<File> list, String str) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                f((File) V.next(), str);
            }
        }
    }

    public static void f(File file, String str) {
        if (file != null) {
            if (file.isDirectory()) {
                StorageApi.i(file, str);
            } else {
                StorageApi.h(file, str);
            }
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return b(GlideUtils.with(NewBaseApplication.getContext()).load(str).diskCacheStrategy(DiskCacheStrategy.RESULT).downloadOnly());
    }
}
