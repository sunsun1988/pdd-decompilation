package com.xunmeng.pinduoduo.rich.emoji;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    private final int f19948a;
    private a b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void c();
    }

    private int c(int i, int i2, int i3, List<EmojiTag> list) {
        int i4 = 0;
        for (int i5 = i; i5 < i3; i5++) {
            i4 += d(i5, list);
            if (i4 >= i2) {
                return (i5 - i) + 1;
            }
        }
        return i3 - i;
    }

    private int d(int i, List<EmojiTag> list) {
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i2++) {
            EmojiTag emojiTag = (EmojiTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
            int end = emojiTag.getEnd();
            if (i >= emojiTag.getStart() && i <= end) {
                return i == end ? 1 : 0;
            }
        }
        return 1;
    }

    public h(int i, a aVar) {
        this.f19948a = i;
        this.b = aVar;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        List<EmojiTag> list;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(com.xunmeng.pinduoduo.rich.e.e(spanned, com.xunmeng.pinduoduo.rich.d.l()));
        int i5 = 0;
        int i6 = 0;
        while (V.hasNext()) {
            EmojiTag emojiTag = (EmojiTag) V.next();
            if (emojiTag.getEnd() < i3 || emojiTag.getStart() >= i4) {
                i6 += emojiTag.getEnd() - emojiTag.getStart();
            }
        }
        if (i2 > i && i2 <= com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence)) {
            list = com.xunmeng.pinduoduo.rich.e.e(com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2), com.xunmeng.pinduoduo.rich.d.l());
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                EmojiTag emojiTag2 = (EmojiTag) V2.next();
                i5 += emojiTag2.getEnd() - emojiTag2.getStart();
            }
        } else {
            list = null;
        }
        int length = (this.f19948a - (spanned.length() - (i4 - i3))) + i6;
        if (length <= 0) {
            a aVar = this.b;
            if (aVar != null) {
                aVar.c();
            }
            return com.pushsdk.a.d;
        } else if (length >= (i2 - i) - i5) {
            return null;
        } else {
            int i7 = length + i;
            if (Character.isHighSurrogate(charSequence.charAt(i7 - 1)) && i7 - 1 == i) {
                return com.pushsdk.a.d;
            }
            int c = c(i, i7, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence), list);
            a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.c();
            }
            return com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, c);
        }
    }
}
