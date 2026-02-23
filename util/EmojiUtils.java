package com.xunmeng.pinduoduo.util;

import android.text.TextUtils;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class EmojiUtils {
    private static String[] b;
    private static String c;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class EmojiConfig implements Serializable {
        private static final long serialVersionUID = -6246385466891203240L;
        public String[] nonsupport;
        public String pattern;
    }

    public static void a(EmojiConfig emojiConfig) {
        if (emojiConfig != null) {
            if (emojiConfig.nonsupport != null) {
                b = emojiConfig.nonsupport;
            }
            if (!TextUtils.isEmpty(emojiConfig.pattern)) {
                c = emojiConfig.pattern;
            }
        }
    }
}
