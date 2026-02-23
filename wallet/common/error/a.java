package com.xunmeng.pinduoduo.wallet.common.error;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.wallet.common.network.Action;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements f {
    private final Action b;

    private int c(Action action) {
        if (!TextUtils.isEmpty(action.confirm) && !TextUtils.isEmpty(action.cancel)) {
            return 3;
        }
        if (TextUtils.isEmpty(action.confirm) && TextUtils.isEmpty(action.cancel)) {
            return 1;
        }
        return 2;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.error.f
    public e a(int i, String str) {
        Action action = this.b;
        if (action != null) {
            e eVar = new e(c(action));
            eVar.c = str;
            if (!TextUtils.isEmpty(this.b.confirm)) {
                eVar.d = this.b.confirm;
                eVar.f = this.b.confirmAction;
            }
            if (!TextUtils.isEmpty(this.b.cancel)) {
                eVar.e = this.b.cancel;
                eVar.g = this.b.cancelAction;
            }
            if (this.b.closeType != 0) {
                eVar.b = this.b.closeType;
            }
            return eVar;
        }
        return null;
    }

    public a(Action action) {
        this.b = action;
    }
}
