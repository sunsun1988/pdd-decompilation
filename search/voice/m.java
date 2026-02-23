package com.xunmeng.pinduoduo.search.voice;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    public static File a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = System.currentTimeMillis() + ".amr";
        }
        return b(str);
    }

    public static File b(String str) {
        if (TextUtils.isEmpty(str)) {
            str = System.currentTimeMillis() + ".amr";
        }
        return new File(StorageApi.p(SceneType.VOICE_SEARCH), str);
    }
}
