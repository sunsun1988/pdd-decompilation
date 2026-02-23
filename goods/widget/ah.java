package com.xunmeng.pinduoduo.goods.widget;

import android.widget.PopupWindow;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class ah {
    public static void a(ag agVar, com.xunmeng.pinduoduo.goods.o.a aVar, PopupWindow popupWindow) {
        if (aVar == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073FD\u0005\u0007%d\u0005\u0007%b", "0", Integer.valueOf(aVar.f16111a), Boolean.valueOf(popupWindow.isShowing()));
        if (!popupWindow.isShowing()) {
            return;
        }
        if (3 == aVar.f16111a || 4 == aVar.f16111a || 11 == aVar.f16111a || 12 == aVar.f16111a || 1 == aVar.f16111a) {
            popupWindow.dismiss();
        }
    }

    public static void b(final ag agVar) {
        final PopupWindow e = agVar.e();
        if (e == null) {
            return;
        }
        if (e.getContentView() == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073G6", "0");
        } else {
            GoodsViewModel.fromContext(e.getContentView().getContext()).observeSceneEvent(new com.xunmeng.pinduoduo.goods.o.b(agVar, e) { // from class: com.xunmeng.pinduoduo.goods.widget.ai

                /* renamed from: a  reason: collision with root package name */
                private final ag f16258a;
                private final PopupWindow b;

                @Override // com.xunmeng.pinduoduo.goods.o.b
                public void update(Object obj) {
                    this.f16258a.g((com.xunmeng.pinduoduo.goods.o.a) obj, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16258a = agVar;
                    this.b = e;
                }
            });
        }
    }
}
