package com.xunmeng.pinduoduo.comment_base.c;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.callback.ICommonCallBack;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.cache.a;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private List<String> f13765a;

        @Override // java.lang.Runnable
        public void run() {
            Iterator V = l.V(this.f13765a);
            while (V.hasNext()) {
                String str = (String) V.next();
                Logger.logI("CommentStorage", "delete file path : " + str, "0");
                if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.sensitive_api.c.y(str) && str.startsWith(StorageApi.p(SceneType.COMMENT).getAbsolutePath())) {
                    StorageApi.h(new File(str), "CommentStorage.deleteCommentCacheFiles");
                } else {
                    return;
                }
            }
        }

        public a(List<String> list) {
            this.f13765a = list;
        }
    }

    public static String a() {
        File file = new File(StorageApi.p(SceneType.COMMENT), "comment_videoFrames");
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#getClipFrameDir");
        }
        return file.getAbsolutePath();
    }

    public static String b() {
        File file = new File(StorageApi.p(SceneType.COMMENT), "video_edit_temp_files");
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#getVideoEditTempDir");
        }
        return file.getAbsolutePath();
    }

    public static String c() {
        File file = new File(StorageApi.p(SceneType.COMMENT), "comment_video");
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#getCommentVideoFilePathWithName");
        }
        return new File(file, System.currentTimeMillis() + ".mp4").getAbsolutePath();
    }

    public static String d() {
        File file = new File(StorageApi.p(SceneType.COMMENT), "comment_video");
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#getCommentInternalVideoPath");
        }
        return file.getAbsolutePath();
    }

    public static String e(int i) {
        File file = new File(StorageApi.p(SceneType.COMMENT), "comment_video");
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#a");
        }
        return new File(file, System.currentTimeMillis() + "_" + i + ".mp4").getAbsolutePath();
    }

    public static String f() {
        return StorageApi.p(SceneType.COMMENT).getAbsolutePath() + File.separator + "comment_image";
    }

    public static String g() {
        File file = new File(StorageApi.p(SceneType.COMMENT), "comment_image");
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#getCommentPictureSavePathV2");
        }
        return file.getAbsolutePath();
    }

    public static String h() {
        File file = new File(StorageApi.p(SceneType.COMMENT), "comment_image");
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#getCommentPictureFilePathWithName");
        }
        return new File(file, System.currentTimeMillis() + ".jpg").getAbsolutePath();
    }

    public static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return com.pushsdk.a.d;
        }
        File file = new File(h());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            Logger.e("CommentStorage", e);
        }
        return file.getAbsolutePath();
    }

    public static void k(String str) {
        Logger.logI("CommentStorage", "delete file path : " + str, "0");
        if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.sensitive_api.c.y(str) && str.startsWith(StorageApi.p(SceneType.COMMENT).getAbsolutePath())) {
            StorageApi.h(new File(str), "CommentStorage.deleteCommentCacheFile");
        }
    }

    public static void l(List<String> list) {
        if (list != null && !list.isEmpty()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "CommentStorage#deleteCommentCacheFiles", new a(list));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073bM", "0");
    }

    public static void q(final String str, final JSONObject jSONObject, final ICommonCallBack iCommonCallBack) {
        if (!str.startsWith(StorageApi.p(SceneType.COMMENT_CAMERA).getAbsolutePath())) {
            try {
                jSONObject.put("msg", "cannot delete files not in comment camera");
            } catch (JSONException e) {
                Logger.logI("CommentStorage", Log.getStackTraceString(e), "0");
            }
            iCommonCallBack.invoke(60000, jSONObject);
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "CommentStorage#deleteCommentCameraFile", new Runnable() { // from class: com.xunmeng.pinduoduo.comment_base.c.e.2
            @Override // java.lang.Runnable
            public void run() {
                int i;
                boolean h = StorageApi.h(new File(str), "CommentStorage#deleteCommentCameraFile");
                try {
                    JSONObject jSONObject2 = jSONObject;
                    if (h) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject2.put("delete_status", i);
                } catch (JSONException e2) {
                    Logger.logI("CommentStorage", Log.getStackTraceString(e2), "0");
                }
                iCommonCallBack.invoke(0, jSONObject);
            }
        });
    }

    public static synchronized void s(String str, String str2) {
        String str3;
        synchronized (e.class) {
            Logger.logI("CommentStorage", "saveDraft.orderSN=" + str + ", content=" + str2, "0");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.basekit.cache.a v = v();
                a.C0485a c0485a = null;
                if (v != null && !v.p()) {
                    try {
                        c0485a = v.r(str);
                        if (c0485a != null) {
                            c0485a.d(0, str2);
                            c0485a.e();
                        } else {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ca", "0");
                        }
                        v.x();
                    } catch (IOException e) {
                        Logger.logI("CommentStorage", Log.getStackTraceString(e), "0");
                        if (c0485a != null) {
                            try {
                                c0485a.f();
                            } catch (IOException e2) {
                                Logger.logI("CommentStorage", Log.getStackTraceString(e2), "0");
                            }
                        }
                    }
                    return;
                }
                if (("saveDraft.diskLruCache state:" + v) == null) {
                    str3 = "null";
                } else {
                    str3 = "isClose";
                }
                Logger.logI("CommentStorage", str3, "0");
            }
        }
    }

    public static synchronized String t(String str) {
        String str2;
        synchronized (e.class) {
            String str3 = null;
            com.xunmeng.pinduoduo.basekit.cache.a v = v();
            if (!TextUtils.isEmpty(str) && v != null && !v.p()) {
                w(v);
                try {
                    a.b n = v.n(str);
                    if (n != null) {
                        str3 = n.d(0);
                    }
                } catch (IOException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                Logger.logI("CommentStorage", "getDraft:" + str3, "0");
                return str3;
            }
            if (("orderSN = " + str + ", saveDraft.diskLruCache state:" + v) == null) {
                str2 = "null";
            } else {
                str2 = "isClose";
            }
            Logger.logI("CommentStorage", str2, "0");
            return null;
        }
    }

    public static synchronized void u(String str) {
        synchronized (e.class) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.xunmeng.pinduoduo.basekit.cache.a v = v();
            if (v != null && !v.p()) {
                try {
                    v.w(str);
                } catch (IOException e) {
                    Logger.logI("CommentStorage", Log.getStackTraceString(e), "0");
                }
            }
        }
    }

    private static synchronized com.xunmeng.pinduoduo.basekit.cache.a v() {
        com.xunmeng.pinduoduo.basekit.cache.a aVar;
        synchronized (e.class) {
            aVar = null;
            try {
                aVar = com.xunmeng.pinduoduo.basekit.cache.a.j(new File(StorageApi.p(SceneType.COMMENT), "comment_draft"), VersionUtils.getVersionCode(NewBaseApplication.getContext()), 1, 104857600L);
            } catch (IOException e) {
                Logger.logI("CommentStorage", Log.getStackTraceString(e), "0");
            }
        }
        return aVar;
    }

    public static String i(Bitmap bitmap, String str) {
        String a2 = a();
        if (bitmap == null) {
            return com.pushsdk.a.d;
        }
        File file = new File(a2);
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#a");
        }
        File file2 = new File(file, str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            Logger.e("CommentStorage", e);
        }
        return file2.getAbsolutePath();
    }

    public static void m(final String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith(StorageApi.p(SceneType.COMMENT).getAbsolutePath())) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "CommentStorage#deleteCommentCacheDirInWorkThread", new Runnable() { // from class: com.xunmeng.pinduoduo.comment_base.c.e.1
                @Override // java.lang.Runnable
                public void run() {
                    StorageApi.i(new File(str), "CommentStorage.deleteCommentCacheDirInWorkThread");
                }
            });
        }
    }

    public static void n(String str, long j, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (l.G(file)) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles == null) {
                    return;
                }
                for (File file2 : listFiles) {
                    n(file2.getAbsolutePath(), j, i);
                }
                return;
            }
            if (TimeStamp.getRealLocalTimeV2() - file.lastModified() >= j) {
                if (i == 0) {
                    k(str);
                } else if (i != 1 && i != 3) {
                    if (i == 2) {
                        StorageApi.h(new File(str), "CommentStorage#deleteCommentCameraFile");
                    } else if (i == 4) {
                        StorageApi.h(new File(str), "CommentStorage#deleteCommentFile");
                    }
                } else {
                    StorageApi.h(new File(str), "CommentStorage.deletePictureEditFiles");
                }
            }
        }
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(StorageApi.p(SceneType.COMMENT).getAbsolutePath());
    }

    public static String p(String str, String str2, String str3) {
        File file;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return null;
        }
        if (TextUtils.equals(str, "expert_publish_content")) {
            file = new File(StorageApi.p(SceneType.COMMENT_CAMERA).getAbsolutePath(), str3);
        } else {
            file = null;
        }
        if (file == null) {
            return null;
        }
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment_base.c.e_1#a");
        }
        return com.xunmeng.pinduoduo.sensitive_api.c.v(str2, file.getAbsolutePath(), true);
    }

    public static boolean r(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return l.G(new File(str));
    }

    private static void w(com.xunmeng.pinduoduo.basekit.cache.a aVar) {
        int i;
        if (!AbTest.instance().isFlowControl("ab_comment_upload_cache_count_66000", true) || DateUtil.isToday(com.xunmeng.pinduoduo.comment_base.c.a.a().s())) {
            return;
        }
        File t = aVar.t();
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        com.xunmeng.pinduoduo.comment_base.c.a.a().r(realLocalTimeV2);
        long j = realLocalTimeV2 - 604800000;
        long j2 = realLocalTimeV2 - 1209600000;
        int i2 = -1;
        if (t.isDirectory()) {
            File[] listFiles = t.listFiles();
            if (listFiles == null) {
                return;
            }
            i = -1;
            for (File file : listFiles) {
                long lastModified = file.lastModified();
                if (lastModified > j) {
                    i2++;
                }
                if (lastModified > j2) {
                    i++;
                }
            }
        } else {
            i = -1;
        }
        com.xunmeng.pinduoduo.comment_base.a.x(String.valueOf(i2), String.valueOf(i));
        Logger.logI("CommentStorage", "caculateCacheCount.oneWeekCount=" + i2 + ", twoWeekCount=" + i, "0");
    }
}
