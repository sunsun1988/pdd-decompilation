package com.xunmeng.pinduoduo.rich;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.rich.emoji.EmojiTag;
import com.xunmeng.pinduoduo.rich.emoji.i;
import com.xunmeng.pinduoduo.rich.emoji.n;
import com.xunmeng.pinduoduo.rich.emoji.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, Drawable> f19940a = new HashMap();
    private static final boolean h = com.xunmeng.pinduoduo.rich.d.b.c();

    private static Paint.FontMetrics n(TextView textView) {
        if (textView == null || textView.getPaint() == null) {
            return null;
        }
        return textView.getPaint().getFontMetrics();
    }

    public static CharSequence b(TextView textView, Spannable spannable, List<d> list) {
        if (spannable != null && spannable.length() != 0 && list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            CharSequence charSequence = spannable;
            for (int u = l.u(list) - 1; u >= 0; u--) {
                d dVar = (d) l.y(list, u);
                List<EmojiTag> f = f(spannable, dVar);
                f.removeAll(arrayList);
                arrayList.addAll(f);
                charSequence = j(n(textView), arrayList, spannable, dVar);
            }
            return charSequence;
        }
        return spannable;
    }

    public static CharSequence c(TextView textView, Spannable spannable, d dVar) {
        if (spannable != null && spannable.length() != 0) {
            if (dVar == null) {
                dVar = d.e;
            }
            if (dVar.f == null) {
                dVar.f = com.xunmeng.pinduoduo.rich.emoji.a.c;
            }
            if (!i.h(dVar.f)) {
                return spannable;
            }
            return j(n(textView), e(spannable, dVar), spannable, dVar);
        }
        return spannable;
    }

    public static void d(TextView textView, CharSequence charSequence, int i, int i2, d dVar) {
        if (dVar == null) {
            dVar = d.e;
        }
        if (dVar.f == null) {
            dVar.f = com.xunmeng.pinduoduo.rich.emoji.a.c;
        }
        if (charSequence != null && l.t(charSequence) != 0 && i < i2 && i.h(dVar.f) && (charSequence instanceof Spannable)) {
            List<EmojiTag> e = e(com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2), dVar);
            if (e.isEmpty()) {
                return;
            }
            i(n(textView), e, i, (Spannable) charSequence, dVar);
        }
    }

    public static List<EmojiTag> e(CharSequence charSequence, d dVar) {
        int i;
        ArrayList arrayList = new ArrayList();
        com.xunmeng.pinduoduo.rich.emoji.d f = i.f(dVar.f);
        int t = l.t(charSequence);
        int i2 = -1;
        for (int i3 = 0; i3 < t; i3++) {
            char charAt = charSequence.charAt(i3);
            if (charAt == '[') {
                i2 = i3;
            } else if (charAt == ']' && i2 > -1 && i3 > (i = i2 + 1)) {
                String valueOf = String.valueOf(com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i3));
                arrayList.add(new EmojiTag(valueOf, f.b(valueOf), i2, i3, dVar.k));
                if (l.u(arrayList) >= dVar.j) {
                    break;
                }
                i2 = -1;
            }
        }
        return arrayList;
    }

    public static List<EmojiTag> f(CharSequence charSequence, d dVar) {
        int i;
        ArrayList arrayList = new ArrayList();
        com.xunmeng.pinduoduo.rich.emoji.d f = i.f(dVar.f);
        int t = l.t(charSequence);
        int i2 = -1;
        for (int i3 = 0; i3 < t; i3++) {
            char charAt = charSequence.charAt(i3);
            if (charAt == '[') {
                i2 = i3;
            } else if (charAt == ']' && i2 > -1 && i3 > (i = i2 + 1)) {
                String valueOf = String.valueOf(com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i3));
                String b = f.b(valueOf);
                if (!TextUtils.isEmpty(b)) {
                    arrayList.add(new EmojiTag(valueOf, b, i2, i3, dVar.k));
                }
                if (l.u(arrayList) >= dVar.j) {
                    break;
                }
                i2 = -1;
            }
        }
        return arrayList;
    }

    public static void g() {
        f19940a.clear();
    }

    private static CharSequence i(Paint.FontMetrics fontMetrics, List<EmojiTag> list, int i, Spannable spannable, d dVar) {
        return k(fontMetrics, list, i, spannable, dVar.i, dVar.h, dVar.g);
    }

    private static CharSequence j(Paint.FontMetrics fontMetrics, List<EmojiTag> list, Spannable spannable, d dVar) {
        return k(fontMetrics, list, 0, spannable, dVar.i, dVar.h, dVar.g);
    }

    private static CharSequence k(Paint.FontMetrics fontMetrics, List<EmojiTag> list, int i, Spannable spannable, int i2, int i3, int i4) {
        ImageSpan l;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                EmojiTag emojiTag = (EmojiTag) V.next();
                if (emojiTag != null && !TextUtils.isEmpty(emojiTag.getPath())) {
                    int start = emojiTag.getStart() + i;
                    int end = emojiTag.getEnd() + i + 1;
                    if (h) {
                        l = m(fontMetrics, emojiTag.getTag(), emojiTag.getPath(), emojiTag.adjustSize(), i2, i3, i4);
                    } else {
                        l = l(fontMetrics, emojiTag.getTag(), emojiTag.getPath(), emojiTag.adjustSize(), i2, i3, i4);
                    }
                    spannable.setSpan(l, start, end, 33);
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074FM", "0");
                }
            }
        }
        return spannable;
    }

    private static ImageSpan l(Paint.FontMetrics fontMetrics, String str, String str2, boolean z, int i, int i2, int i3) {
        n nVar;
        String str3 = str + str2 + i;
        Drawable drawable = (Drawable) l.h(f19940a, str3);
        if (drawable == null) {
            drawable = Drawable.createFromPath(str2);
            if (drawable == null || drawable.getIntrinsicHeight() <= 0 || drawable.getIntrinsicWidth() <= 0) {
                return null;
            }
            drawable.setBounds(0, 0, (drawable.getIntrinsicWidth() * i) / drawable.getIntrinsicHeight(), i);
            l.I(f19940a, str3, drawable);
        }
        if (z) {
            nVar = new q(drawable, fontMetrics);
        } else {
            nVar = new n(drawable, fontMetrics);
        }
        nVar.d(i2, i3);
        return nVar;
    }

    private static ImageSpan m(Paint.FontMetrics fontMetrics, String str, String str2, boolean z, int i, int i2, int i3) {
        n nVar;
        Drawable d = com.xunmeng.pinduoduo.rich.d.a.d(str, str2, i);
        if (d == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gk", "0");
            return null;
        }
        if (z) {
            nVar = new q(d, fontMetrics);
        } else {
            nVar = new n(d, fontMetrics);
        }
        nVar.d(i2, i3);
        return nVar;
    }
}
