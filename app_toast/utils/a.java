package com.xunmeng.pinduoduo.app_toast.utils;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.xunmeng.pinduoduo.app_toast.utils.i;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static void showActivityToastWithCustomMarginsWithWindow(Context context, Window window, String str, int i, int i2, e eVar) {
        ToastView.u(context, window, str, i2, i, eVar);
    }

    public static void showActivityToastWithWindow(Context context, Window window, String str, int i, int i2, e eVar, com.xunmeng.pinduoduo.app_toast.a aVar) {
        ToastView.y(context, window, str, i2, aVar, i, eVar);
    }

    public static void showToastWithWindow(Context context, Window window, CharSequence charSequence, int i, int i2, e eVar, com.xunmeng.pinduoduo.app_toast.a aVar) {
        ToastView.y(context, window, charSequence, i2, aVar, i, eVar);
    }

    public static void showToastWithWindowAndLayout(Context context, Window window, CharSequence charSequence, int i, int i2, e eVar, com.xunmeng.pinduoduo.app_toast.a aVar) {
        ToastView.z(context, window, charSequence, i2, aVar, i, eVar, true);
    }

    public static void showBottomActivityToast(Activity activity, String str) {
        ToastView.m(activity, str, 81);
    }

    public static void showBottomActivityToastWithWindow(Context context, Window window, String str) {
        ToastView.t(context, window, str, 81);
    }

    public static void showBottomToastWithContext(Context context, String str) {
        ToastView.m(context, str, 81);
    }

    public static void showLongBottomActivityToast(Activity activity, String str) {
        ToastView.p(activity, str, 81);
    }

    public static void showLongBottomActivityToastWithWindow(Context context, Window window, String str) {
        ToastView.w(context, window, str, 81);
    }

    public static void showLongBottomToastWithContext(Context context, String str) {
        ToastView.p(context, str, 81);
    }

    public static void showActivityToast(Activity activity, int i) {
        showActivityToast(activity, NewBaseApplication.getContext().getResources().getText(i).toString());
    }

    public static void showActivityToastWithWindow(Context context, Window window, int i) {
        showActivityToastWithWindow(context, window, NewBaseApplication.getContext().getResources().getText(i).toString());
    }

    public static void showBottomActivityToast(Activity activity, int i) {
        showBottomActivityToast(activity, NewBaseApplication.getContext().getResources().getText(i).toString());
    }

    public static void showBottomActivityToastWithWindow(Context context, Window window, int i) {
        showBottomActivityToastWithWindow(context, window, NewBaseApplication.getContext().getResources().getText(i).toString());
    }

    public static void showLongActivityToast(Activity activity, int i) {
        showLongActivityToast(activity, NewBaseApplication.getContext().getResources().getText(i).toString());
    }

    public static void showLongActivityToastWithWindow(Context context, Window window, int i) {
        showLongActivityToastWithWindow(context, window, NewBaseApplication.getContext().getResources().getText(i).toString());
    }

    public static void showLongBottomActivityToast(Activity activity, int i) {
        showLongBottomActivityToast(activity, NewBaseApplication.getContext().getResources().getText(i).toString());
    }

    public static void showLongBottomActivityToastWithWindow(Context context, Window window, int i) {
        showLongBottomActivityToastWithWindow(context, window, NewBaseApplication.getContext().getResources().getText(i).toString());
    }

    public static void showActivityToast(Activity activity, String str, int i) {
        ToastView.m(activity, str, i);
    }

    public static void showActivityToastWithWindow(Context context, Window window, String str) {
        ToastView.s(context, window, str);
    }

    public static void showCustomActivityToast(Activity activity, String str, int i) {
        ToastView.j(activity, str, i);
    }

    public static void showLongActivityToast(Activity activity, String str, int i) {
        ToastView.p(activity, str, i);
    }

    public static void showLongActivityToastWithWindow(Context context, Window window, String str) {
        ToastView.v(context, window, str);
    }

    public static void showActivityToastWithWindow(Context context, Window window, String str, int i) {
        ToastView.t(context, window, str, i);
    }

    public static void showCustomActivityToast(Activity activity, String str, int i, int i2) {
        ToastView.k(activity, str, i, i2);
    }

    public static void showCustomActivityToastWithWindow(Context context, Window window, String str, int i) {
        ToastView.q(context, window, str, i);
    }

    public static void showLongActivityToastWithWindow(Context context, Window window, String str, int i) {
        ToastView.w(context, window, str, i);
    }

    public static void cancelActivityToastWithWindow(Context context, Window window) {
        ToastView.i(context, window);
    }

    public static void showActivityToast(Activity activity, String str) {
        ToastView.l(activity, str);
    }

    public static void showLongActivityToast(Activity activity, String str) {
        ToastView.o(activity, str);
    }

    public static void showLongToastWithContext(Context context, String str) {
        ToastView.o(context, str);
    }

    public static void showToastWithContext(Context context, String str) {
        ToastView.l(context, str);
    }

    static {
        i iVar = i.a.f7990a;
    }

    public static void showActivityToastWithCustomMargins(Activity activity, String str, int i, int i2, e eVar) {
        ToastView.n(activity, str, i2, i, eVar);
    }

    public static void showCustomActivityToastWithWindow(Context context, Window window, String str, int i, int i2) {
        ToastView.r(context, window, str, i, i2);
    }

    public static void cancelActivityToast(Context context) {
        ToastView.h(context);
    }
}
