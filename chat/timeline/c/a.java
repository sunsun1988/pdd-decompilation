package com.xunmeng.pinduoduo.chat.timeline.c;

import android.text.InputFilter;
import android.text.Spanned;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.rich.d;
import com.xunmeng.pinduoduo.rich.e;
import com.xunmeng.pinduoduo.rich.emoji.EmojiTag;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    private int f12934a;

    public a(int i) {
        this.f12934a = i;
    }

    private int b(int i, int i2, List<EmojiTag> list) {
        int i3 = 0;
        for (int u = l.u(list) - 1; u >= 0; u--) {
            EmojiTag emojiTag = (EmojiTag) l.y(list, u);
            int end = emojiTag.getEnd() + 1 + i;
            int start = emojiTag.getStart() + i;
            if (end <= i2) {
                break;
            }
            if (start < i2) {
                i3 = i2 - start;
            }
        }
        return i3;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        List<EmojiTag> list;
        Iterator V = l.V(e.e(spanned, d.l()));
        int i5 = 0;
        while (V.hasNext()) {
            EmojiTag emojiTag = (EmojiTag) V.next();
            i5 += emojiTag.getEnd() - emojiTag.getStart();
        }
        if (i2 > i && i2 <= l.t(charSequence)) {
            list = e.e(i.c(charSequence, i, i2), d.l());
            Iterator V2 = l.V(list);
            while (V2.hasNext()) {
                EmojiTag emojiTag2 = (EmojiTag) V2.next();
                i5 += emojiTag2.getEnd() - emojiTag2.getStart();
            }
        } else {
            list = null;
        }
        int length = (this.f12934a - (spanned.length() - (i4 - i3))) + i5;
        if (length <= 0) {
            return com.pushsdk.a.d;
        }
        if (length >= i2 - i) {
            return null;
        }
        int i6 = length + i;
        if (Character.isHighSurrogate(charSequence.charAt(i6 - 1)) && i6 - 1 == i) {
            return com.pushsdk.a.d;
        }
        if (list != null) {
            i6 -= b(i, i6, list);
        }
        return i.c(charSequence, i, i6);
    }
}
