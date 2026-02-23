package com.xunmeng.pinduoduo.popup.t;

import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static Set<a> f19464a = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements ICommonCallBack {

        /* renamed from: a  reason: collision with root package name */
        private PopupEntity f19465a;

        @Override // com.aimi.android.common.callback.ICommonCallBack
        public void invoke(int i, Object obj) {
            if (i == com.xunmeng.pinduoduo.meepo.core.g.a.b) {
                this.f19465a.markLandPagePv();
            }
            com.xunmeng.pinduoduo.popup.j.i().i(this.f19465a, i);
            g.f19464a.remove(this);
        }

        private a(PopupEntity popupEntity) {
            this.f19465a = popupEntity;
        }
    }

    public static a b(PopupEntity popupEntity) {
        a aVar = new a(popupEntity);
        f19464a.add(aVar);
        return aVar;
    }
}
