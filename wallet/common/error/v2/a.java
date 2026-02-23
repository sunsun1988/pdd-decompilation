package com.xunmeng.pinduoduo.wallet.common.error.v2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.wallet.common.error.v2.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected com.xunmeng.pinduoduo.wallet.common.error.f f25528a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.error.v2.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0934a {
        void a(boolean z, int i, int i2, JsonElement jsonElement);
    }

    public abstract com.xunmeng.pinduoduo.wallet.common.error.e b(int i, String str);

    public void c(Context context, int i, String str, InterfaceC0934a interfaceC0934a) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075F6\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
        e(context, i, b(i, str), interfaceC0934a);
    }

    private View.OnClickListener f(final InterfaceC0934a interfaceC0934a, final boolean z, final int i, final int i2, final JsonElement jsonElement) {
        return new View.OnClickListener(interfaceC0934a, z, i, i2, jsonElement) { // from class: com.xunmeng.pinduoduo.wallet.common.error.v2.b

            /* renamed from: a  reason: collision with root package name */
            private final a.InterfaceC0934a f25529a;
            private final boolean b;
            private final int c;
            private final int d;
            private final JsonElement e;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25529a.a(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25529a = interfaceC0934a;
                this.b = z;
                this.c = i;
                this.d = i2;
                this.e = jsonElement;
            }
        };
    }

    public a(com.xunmeng.pinduoduo.wallet.common.error.f fVar) {
        this.f25528a = fVar;
    }

    private void e(Context context, int i, com.xunmeng.pinduoduo.wallet.common.error.e eVar, InterfaceC0934a interfaceC0934a) {
        boolean z;
        JsonElement jsonElement;
        AlertDialogHelper.Builder content = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(eVar.c);
        if (eVar.f25527a == 3) {
            View.OnClickListener f = f(interfaceC0934a, true, 2, i, eVar.f);
            View.OnClickListener f2 = f(interfaceC0934a, false, 1, i, eVar.g);
            if (eVar.b == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jsonElement = eVar.f;
            } else {
                jsonElement = eVar.g;
            }
            content.confirm(eVar.d).onConfirm(f).cancel(eVar.e).onCancel(f2).showCloseBtn(true).setOnCloseBtnClickListener(f(interfaceC0934a, z, 3, i, jsonElement));
            content.create().show();
        } else if (eVar.f25527a == 2) {
            String str = eVar.d;
            JsonElement jsonElement2 = eVar.f;
            if (TextUtils.isEmpty(str)) {
                str = eVar.e;
                jsonElement2 = eVar.g;
            }
            JsonElement jsonElement3 = jsonElement2;
            content.confirm(str).setOnCloseBtnClickListener(f(interfaceC0934a, true, 3, i, jsonElement3)).onConfirm(f(interfaceC0934a, true, 2, i, jsonElement3));
            content.create().show();
        } else {
            ToastUtil.showCustomToast(eVar.c);
        }
    }
}
