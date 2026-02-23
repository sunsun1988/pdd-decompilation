package com.xunmeng.pinduoduo.chat.camera.a;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.chat.api.d.c;
import com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.camera.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0521a extends c<String, String> {
        @Override // com.xunmeng.pinduoduo.chat.api.d.c
        /* renamed from: c */
        public Bundle a(String str) {
            AbsChatCameraFragment.l = -1;
            Bundle bundle = new Bundle();
            bundle.putString("path", "ChatCameraActivity");
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("imageSavePath", str);
                bundle.putBundle("bundle", bundle2);
            }
            return bundle;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.d.c
        /* renamed from: d */
        public String b(int i, Intent intent) {
            if (i == -1 && intent != null) {
                return j.f(intent, "save_path");
            }
            return com.pushsdk.a.d;
        }
    }
}
