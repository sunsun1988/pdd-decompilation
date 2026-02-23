package com.xunmeng.pinduoduo.effect_plgx;

import android.content.Context;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EGlideUtils {
    public File load(Context context, String str) {
        return GlideUtils.with(context).load(str).downloadOnly();
    }
}
