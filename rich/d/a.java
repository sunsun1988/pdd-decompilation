package com.xunmeng.pinduoduo.rich.d;

import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.rich.emoji.EmojiEntity;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, SoftReference<Drawable>> f19934a = new HashMap(100);
    public static LruCache<String, SoftReference<Drawable>> b = new LruCache<>(50);

    public static void c(Map<String, EmojiEntity.Emoji> map) {
        EmojiEntity.Emoji value;
        Drawable createFromPath;
        if (map != null && !map.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Go", "0");
            for (Map.Entry<String, EmojiEntity.Emoji> entry : map.entrySet()) {
                if (entry != null && (value = entry.getValue()) != null) {
                    int i = com.xunmeng.pinduoduo.rich.d.c;
                    String e = e(value.desc, value.path, i);
                    if (e == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gx", "0");
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.h(f19934a, e) == null && (createFromPath = Drawable.createFromPath(value.path)) != null) {
                        createFromPath.setBounds(0, 0, (createFromPath.getIntrinsicWidth() * i) / createFromPath.getIntrinsicHeight(), i);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(f19934a, e, new SoftReference(createFromPath));
                    }
                }
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gn", "0");
    }

    public static String e(String str, String str2, int i) {
        return str + str2 + i;
    }

    public static Drawable d(String str, String str2, int i) {
        String e = e(str, str2, i);
        SoftReference<Drawable> softReference = b.get(e);
        if (softReference != null && softReference.get() != null) {
            PLog.logD("EmojiDrawableCache", "getCacheDrawable hit cache " + e, "0");
            return softReference.get();
        }
        if (softReference == null) {
            SoftReference softReference2 = (SoftReference) com.xunmeng.pinduoduo.aop_defensor.l.h(f19934a, e);
            if (softReference2 != null && softReference2.get() != null) {
                PLog.logD("EmojiDrawableCache", "getCacheDrawable hit origin cache " + e, "0");
                return (Drawable) softReference2.get();
            } else if (softReference2 == null) {
                SoftReference softReference3 = (SoftReference) com.xunmeng.pinduoduo.aop_defensor.l.h(f19934a, e(str, str2, com.xunmeng.pinduoduo.rich.d.c));
                if (softReference3 != null && softReference3.get() != null) {
                    Drawable newDrawable = ((Drawable) softReference3.get()).getConstantState().newDrawable();
                    newDrawable.setBounds(0, 0, (newDrawable.getIntrinsicWidth() * i) / newDrawable.getIntrinsicHeight(), i);
                    b.put(e, new SoftReference<>(newDrawable));
                    PLog.logD("EmojiDrawableCache", "getCacheDrawable hit default origin cache " + e, "0");
                    return newDrawable;
                }
            }
        }
        Drawable createFromPath = Drawable.createFromPath(str2);
        if (createFromPath != null && createFromPath.getIntrinsicHeight() > 0 && createFromPath.getIntrinsicWidth() > 0) {
            createFromPath.setBounds(0, 0, (createFromPath.getIntrinsicWidth() * i) / createFromPath.getIntrinsicHeight(), i);
            PLog.logI("EmojiDrawableCache", "getCacheDrawable hit fallback strategy " + e, "0");
            return createFromPath;
        }
        return null;
    }
}
