package com.xunmeng.pinduoduo.express.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.express.entry.NewTrace;
import com.xunmeng.pinduoduo.express.entry.OrderButton;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14815a;

    public static void b(View view, boolean z) {
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, null, f14815a, true, 21828).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (z) {
            layoutParams.height = -2;
            layoutParams.width = -1;
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            layoutParams.height = 0;
            layoutParams.width = 0;
        }
        view.setLayoutParams(layoutParams);
    }

    public static List<NewTrace> c(List<NewTrace> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f14815a, true, 21839);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                NewTrace newTrace = (NewTrace) V.next();
                if (newTrace != null && !TextUtils.isEmpty(newTrace.info)) {
                    arrayList.add(newTrace);
                }
            }
        }
        return arrayList;
    }

    public static String d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14815a, true, 21840);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (a.s()) {
            return "(?<!\\d)\\d{3,4}(-)?( )?\\d{7,8}(?!\\d)";
        }
        return "((?<!\\d)(\\+\\d{2})?[1]\\d{10}(?!\\d))|((?<![\\d-])(0\\d{2,3}([- .])?)?\\d{7,8}(?!\\d))";
    }

    public static void e(Context context, String str) {
        if (!com.android.efix.d.c(new Object[]{context, str}, null, f14815a, true, 21841).f1422a && context != null && !TextUtils.isEmpty(str)) {
            try {
                com.xunmeng.pinduoduo.sa.aop.b.a(context, new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str)), "com.xunmeng.pinduoduo.express.util.ExpressUtils#phoneCall");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public static void f(final FragmentActivity fragmentActivity, String str) {
        if (!com.android.efix.d.c(new Object[]{fragmentActivity, str}, null, f14815a, true, 21850).f1422a && fragmentActivity != null) {
            DialogHelper.showContentWithBottomBtn(fragmentActivity, true, ImString.format(R.string.app_express_copy_shipping_code_suc_text, str), ImString.get(R.string.app_express_delay_tip_dialog_confirm), g.f14816a, new IDialog.OnCreateViewListener(fragmentActivity) { // from class: com.xunmeng.pinduoduo.express.util.h

                /* renamed from: a  reason: collision with root package name */
                private final FragmentActivity f14817a;

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                public void onCreateView(IDialog iDialog, View view) {
                    EventTrackSafetyUtils.with(this.f14817a).pageElSn(1590072).impr().track();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14817a = fragmentActivity;
                }

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                public void onCloseBtnClick(IDialog iDialog, View view) {
                    com.xunmeng.android_ui.dialog.f.a(this, iDialog, view);
                }
            }, null);
        }
    }

    public static void g(FragmentActivity fragmentActivity, String str) {
        if (!com.android.efix.d.c(new Object[]{fragmentActivity, str}, null, f14815a, true, 21851).f1422a && fragmentActivity != null) {
            DialogHelper.showContentWithBottomBtn(fragmentActivity, true, ImString.format(R.string.app_express_copy_order_sn_suc_text, str), ImString.get(R.string.app_express_delay_tip_dialog_confirm), i.f14818a, null, null);
        }
    }

    public static void h() {
        if (com.android.efix.d.c(new Object[0], null, f14815a, true, 21852).f1422a) {
            return;
        }
        com.aimi.android.common.e.d.a().M(System.currentTimeMillis());
    }

    public static void i(boolean z, List<OrderButton> list) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list}, null, f14815a, true, 21853).f1422a && !z && list != null && !a.x()) {
            OrderButton orderButton = new OrderButton();
            orderButton.setButtonText(ImString.get(R.string.app_express_find_express_service));
            orderButton.setType(10000);
            OrderButton.Style style = new OrderButton.Style();
            style.setColor(0);
            orderButton.setStyle(style);
            com.xunmeng.pinduoduo.aop_defensor.l.C(list, 0, orderButton);
        }
    }

    public static void j(EventTrackSafetyUtils.Builder builder, String str, boolean z) {
        JSONObject jSONObject;
        if (com.android.efix.d.c(new Object[]{builder, str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f14815a, true, 21854).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            } catch (JSONException e) {
                JSONObject jSONObject2 = new JSONObject();
                Logger.e("ExpressUtils", e);
                jSONObject = jSONObject2;
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                builder.append(next, jSONObject.optString(next));
            }
        }
        if (z) {
            builder.click().track();
        } else {
            builder.impr().track();
        }
    }
}
