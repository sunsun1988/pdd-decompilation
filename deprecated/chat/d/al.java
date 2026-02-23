package com.xunmeng.pinduoduo.deprecated.chat.d;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class al {

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, Boolean> f13944a = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(com.xunmeng.pinduoduo.chat.api.entity.chat.RichText r7) {
        /*
            java.util.List r0 = r7.getContent()
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.u(r0)
            r2 = 0
            if (r1 <= 0) goto L81
            java.util.Iterator r0 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
            r1 = 0
        L10:
            java.lang.Object r3 = r0.next()
            com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem r3 = (com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem) r3
            r4 = 1
            if (r3 != 0) goto L1d
            r0.remove()
            goto L7a
        L1d:
            boolean r5 = r3.isHide()
            if (r5 != 0) goto L77
            boolean r5 = r3.isValid()
            if (r5 != 0) goto L2a
            goto L77
        L2a:
            java.lang.String r5 = r3.getType()
            boolean r5 = com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem.isSupportType(r5)
            if (r5 != 0) goto L7a
            com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem$a r5 = r3.getPlaceHolder()
            if (r5 == 0) goto L6f
            java.lang.String r6 = r5.f8956a
            boolean r6 = com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem.isSupportType(r6)
            if (r6 == 0) goto L53
            java.lang.String r6 = r5.b
            r3.setText(r6)
            java.lang.String r6 = r5.f8956a
            r3.setType(r6)
            com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction r5 = r5.c
            r3.setClick_action(r5)
        L51:
            r3 = 1
            goto L70
        L53:
            com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem$a r5 = r5.d
            if (r5 == 0) goto L6f
            java.lang.String r6 = r5.f8956a
            boolean r6 = com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem.isSupportType(r6)
            if (r6 == 0) goto L6f
            java.lang.String r6 = r5.b
            r3.setText(r6)
            java.lang.String r6 = r5.f8956a
            r3.setType(r6)
            com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction r5 = r5.c
            r3.setClick_action(r5)
            goto L51
        L6f:
            r3 = 0
        L70:
            if (r3 != 0) goto L7a
            r0.remove()
            r1 = 1
            goto L7a
        L77:
            r0.remove()
        L7a:
            boolean r3 = r0.hasNext()
            if (r3 != 0) goto L10
            r2 = r1
        L81:
            if (r2 == 0) goto La8
            java.util.List r0 = r7.getContent()
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r0)
            if (r0 != 0) goto La8
            com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem r0 = new com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem
            r0.<init>()
            java.lang.String r1 = "text"
            r0.setType(r1)
            r1 = 2131755466(0x7f1001ca, float:1.9141812E38)
            java.lang.String r1 = com.xunmeng.pinduoduo.util.ImString.get(r1)
            r0.setText(r1)
            java.util.List r7 = r7.getContent()
            r7.add(r0)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.deprecated.chat.d.al.b(com.xunmeng.pinduoduo.chat.api.entity.chat.RichText):void");
    }

    public static void c(View view) {
        view.startAnimation((ScaleAnimation) AnimationUtils.loadAnimation(view.getContext(), R.anim.pdd_res_0x7f010035));
    }
}
