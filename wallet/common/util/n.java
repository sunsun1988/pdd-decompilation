package com.xunmeng.pinduoduo.wallet.common.util;

import android.arch.lifecycle.Lifecycle;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n {
    public static void d(Context context, int i, HttpError httpError) {
        c(context, i, httpError, null);
    }

    public static void b(Context context, String str) {
        if (str == null) {
            str = ImString.get(R.string.wallet_common_err_network);
        }
        com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.d(context, str);
    }

    public static void c(Context context, int i, HttpError httpError, View.OnClickListener onClickListener) {
        String str;
        if (httpError != null && (httpError.getError_code() == 40001 || httpError.getError_code() == 406001)) {
            Logger.logI("WalletUtilsNetWork", com.pushsdk.a.d + httpError.getError_code(), "0");
            return;
        }
        AlertDialogHelper.Builder onCloseBtnClickListener = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).confirm().onConfirm(onClickListener).setOnCloseBtnClickListener(onClickListener);
        if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
            str = httpError.getError_msg();
        } else {
            str = ImString.get(R.string.wallet_common_err_network);
        }
        onCloseBtnClickListener.content(str).create().show();
    }

    public static void f(Context context, int i) {
        ((IMetaInfoInterface) Router.build("IMetaInfoInterface").getModuleService(IMetaInfoInterface.class)).requestMetaInfo(context, false, i);
    }

    public static void h(Object obj, com.xunmeng.pinduoduo.wallet.common.network.g gVar, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.network.j.a(new com.xunmeng.pinduoduo.wallet.common.network.h().j(obj).g().k(c.b()).l(gVar).m(iVar));
    }

    public static String a() {
        String str = StringUtil.get32UUID();
        return str + "-" + System.currentTimeMillis();
    }

    public static boolean e(String str, String str2, Fragment fragment) {
        Lifecycle lifecycle = fragment.getLifecycle();
        FragmentActivity activity = fragment.getActivity();
        if (!lifecycle.c().isAtLeast(Lifecycle.State.STARTED)) {
            Logger.logE(str, "\u0005\u00075Iu\u0005\u0007%s", "0", str2);
            return false;
        } else if (activity != null && !activity.isFinishing()) {
            return true;
        } else {
            Logger.logE(str, "\u0005\u00075Iv\u0005\u0007%s", "0", str2);
            return false;
        }
    }

    public static JSONObject g(BaseFragment baseFragment) {
        String str;
        ForwardProps forwardProps = baseFragment.getForwardProps();
        if (forwardProps != null) {
            str = forwardProps.getProps();
        } else {
            str = null;
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            try {
                return com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            } catch (JSONException e) {
                Logger.e("DDPay.Utils", e);
                return null;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075IL", "0");
        return null;
    }

    public static void i(Context context, String str, boolean z, String str2, String str3) {
        int i;
        String string;
        String a2 = j.a(str);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            string = ImString.getString(R.string.wallet_common_sms_help_content_card, a2, str2, j.b(str3, 4));
        } else {
            if (z) {
                i = R.string.wallet_common_sms_help_content_dialog;
            } else {
                i = R.string.wallet_common_sms_help_content;
            }
            string = ImString.getString(i, a2);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        LinkedList linkedList = new LinkedList();
        int i2 = 0;
        while (true) {
            int indexOf = string.indexOf("\n", i2);
            if (indexOf == -1) {
                break;
            }
            int i3 = indexOf + 1;
            linkedList.add(Integer.valueOf(i3));
            i2 = i3 + 1;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(linkedList);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.1f), b, b + 1, 17);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).title(ImString.getString((int) R.string.wallet_common_sms_help_title)).content(spannableStringBuilder).confirm(ImString.getString((int) R.string.wallet_common_err_known)).create().show();
    }
}
