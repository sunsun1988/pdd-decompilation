package com.xunmeng.pinduoduo.social.common.view.switchpanel.listener;

import com.xunmeng.pinduoduo.social.common.view.switchpanel.e;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.g;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.i;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.k;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.r;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.s;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.c$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f22205a;

        static {
            int[] iArr = new int[PanelStrategy.values().length];
            f22205a = iArr;
            try {
                iArr[PanelStrategy.MODE_NO_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22205a[PanelStrategy.EMOTION_HOLD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22205a[PanelStrategy.MODE_DIALOG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22205a[PanelStrategy.EMOTION_HIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static k a(r.a aVar, PanelStrategy panelStrategy) {
        int i = AnonymousClass1.f22205a[panelStrategy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new g(aVar);
                }
                return new e(aVar);
            }
            return new i(aVar);
        }
        return new s(aVar);
    }
}
