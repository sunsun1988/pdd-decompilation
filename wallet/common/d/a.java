package com.xunmeng.pinduoduo.wallet.common.d;

import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.j;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.l;
import com.xunmeng.pinduoduo.wallet.common.auth.status.b;
import com.xunmeng.pinduoduo.wallet.common.card.o;
import com.xunmeng.pinduoduo.wallet.common.card.q;
import com.xunmeng.pinduoduo.wallet.common.card.rec.c;
import com.xunmeng.pinduoduo.wallet.common.card.rec.widget.RecPopWindow;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static o.c a() {
        return new q();
    }

    public static j.b b(TagFactory tagFactory) {
        return new l(tagFactory);
    }

    public static RecPopWindow.a c() {
        return new c();
    }

    public static com.xunmeng.pinduoduo.wallet.common.auth.status.a d(TagFactory tagFactory) {
        return new b(tagFactory);
    }
}
