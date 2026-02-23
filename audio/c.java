package com.xunmeng.pinduoduo.audio;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.cache.DiskCache;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.http.entity.FileProps;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.io.File;
import java.io.FilenameFilter;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static com.xunmeng.pinduoduo.av.b e = new com.xunmeng.pinduoduo.av.b(ThreadBiz.AVSDK);

    public static synchronized void c(String str, String str2, String str3) {
        synchronized (c.class) {
            DiskCache diskCache = com.aimi.android.common.util.c.f1119a;
            String str4 = diskCache.get("pdd_audio_url_" + str);
            DiskCache diskCache2 = com.aimi.android.common.util.c.f1119a;
            String str5 = diskCache2.get("pdd_audio_file_" + str);
            if (!l.R(str2, str4) && !TextUtils.isEmpty(str5)) {
                File file = new File(str5);
                if (l.G(file)) {
                    StorageApi.a.a(file, "com.xunmeng.pinduoduo.audio.AudioUtil");
                }
            }
            DiskCache diskCache3 = com.aimi.android.common.util.c.f1119a;
            diskCache3.put("pdd_audio_url_" + str, str2);
            DiskCache diskCache4 = com.aimi.android.common.util.c.f1119a;
            diskCache4.put("pdd_audio_file_" + str, str3);
        }
    }

    private static File f(Context context, String str) {
        File file = new File(StorageApi.p(SceneType.LIVE), "audio");
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.audio.AudioUtil#createTemporaryAudioFile");
        }
        String str2 = "audio_" + str;
        File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.audio.c.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str3) {
                return str3.startsWith("audio_");
            }
        });
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2 != null) {
                    StorageApi.a.a(file2, "com.xunmeng.pinduoduo.audio.AudioUtil");
                }
            }
        }
        return new File(file, str2);
    }

    public static File a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = System.currentTimeMillis() + ".m4a";
        }
        return f(context, str);
    }

    public static void b(String str, String str2, final ICommonCallBack iCommonCallBack) {
        File file;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            final Context context = NewBaseApplication.getContext();
            String str3 = com.aimi.android.common.util.c.f1119a.get("pdd_audio_url_" + str);
            String str4 = com.aimi.android.common.util.c.f1119a.get("pdd_audio_file_" + str);
            if (!TextUtils.isEmpty(str4)) {
                file = new File(str4);
            } else {
                file = null;
            }
            if (l.R(str2, str3) && file != null && l.G(file) && file.length() != 0) {
                if (iCommonCallBack != null) {
                    iCommonCallBack.invoke(0, null);
                    return;
                }
                return;
            }
            e.a(new com.xunmeng.pinduoduo.av.a<String, Integer>("AudioUtil") { // from class: com.xunmeng.pinduoduo.audio.c.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.xunmeng.pinduoduo.av.a
                /* renamed from: d */
                public Integer b(String... strArr) {
                    if (strArr != null && strArr.length >= 2) {
                        String str5 = strArr[0];
                        String str6 = strArr[1];
                        File a2 = c.a(context, c.d(str6));
                        File downloadFile = HttpCall.get().url(str6).fileProps(new FileProps(a2.getParent(), a2.getName())).build().downloadFile();
                        if (downloadFile != null && l.G(downloadFile) && downloadFile.length() > 0) {
                            c.c(str5, str6, downloadFile.getAbsolutePath());
                            return 0;
                        }
                    }
                    return -1;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.xunmeng.pinduoduo.av.a
                /* renamed from: e */
                public void g(Integer num) {
                    super.g(num);
                    if (iCommonCallBack != null) {
                        if (p.b(num) == 0) {
                            iCommonCallBack.invoke(0, null);
                        } else {
                            iCommonCallBack.invoke(60000, null);
                        }
                    }
                }
            }, str, str2);
        } else if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60003, null);
        }
    }

    public static String d(String str) {
        return MD5Utils.digest(str);
    }
}
