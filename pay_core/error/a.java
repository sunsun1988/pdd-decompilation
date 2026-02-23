package com.xunmeng.pinduoduo.pay_core.error;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final List<Integer> f18903a = Arrays.asList(0, 1, 2, 3, 4, 7, 8);
    public InterfaceC0769a b;
    private List<String> k = Arrays.asList(ErrorPayload.STYLE_NOTHING, ErrorPayload.STYLE_TOAST, ErrorPayload.STYLE_ALERT, ErrorPayload.STYLE_CONFIRM);
    private List<Integer> l = f18903a;
    private List<g> m = null;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pay_core.error.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0769a {
        void a(int i, ActionVO actionVO);
    }

    public boolean e(Context context, int i, ErrorPayload errorPayload) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hj\u0005\u0007%s", "0", errorPayload);
        if (errorPayload == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074hD", "0");
            return false;
        }
        List<g> list = this.m;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                g gVar = (g) V.next();
                if (gVar != null && gVar.b(context, i, errorPayload)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074hE", "0");
                    return true;
                }
            }
        }
        if (!TextUtils.isEmpty(errorPayload.getErrorToast())) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074hF", "0");
            q(context, errorPayload.getErrorToast());
            return true;
        } else if (!TextUtils.isEmpty(errorPayload.getStyle()) && this.k.contains(errorPayload.getStyle())) {
            if (l.R(ErrorPayload.STYLE_NOTHING, errorPayload.getStyle())) {
                return true;
            }
            ErrorPayload.ErrorView errorView = errorPayload.getErrorView();
            if (errorView == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074hI", "0");
                return false;
            }
            if (l.R(ErrorPayload.STYLE_ALERT, errorPayload.getStyle())) {
                n(context, i, errorView);
            } else if (l.R(ErrorPayload.STYLE_CONFIRM, errorPayload.getStyle())) {
                o(context, i, errorView);
            } else {
                r(context, i, errorView);
            }
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074hG", "0");
            if (TextUtils.isEmpty(errorPayload.getFallBackToast())) {
                return false;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074hH", "0");
            q(context, errorPayload.getFallBackToast());
            return true;
        }
    }

    private boolean p(ActionVO actionVO) {
        if (actionVO != null && !this.l.contains(Integer.valueOf(actionVO.getType()))) {
            return true;
        }
        return false;
    }

    private void s(int i, ActionVO actionVO) {
        InterfaceC0769a interfaceC0769a = this.b;
        if (interfaceC0769a != null && actionVO != null) {
            interfaceC0769a.a(i, actionVO);
        }
    }

    public void d(g gVar) {
        if (gVar == null) {
            return;
        }
        if (this.m == null) {
            this.m = new ArrayList();
        }
        this.m.add(gVar);
    }

    private void n(Context context, final int i, final ErrorPayload.ErrorView errorView) {
        String message;
        if (p(errorView.getOnConfirm())) {
            if (!TextUtils.isEmpty(errorView.getTitle())) {
                message = errorView.getTitle();
            } else {
                message = errorView.getMessage();
            }
            q(context, message);
            HashMap hashMap = new HashMap();
            l.K(hashMap, "error_view", errorView.toString());
            ITracker.error().e(30084).d(33).f("ErrorPayload Action不可用").g(hashMap).l();
            return;
        }
        String confirmMsg = errorView.getConfirmMsg();
        if (TextUtils.isEmpty(confirmMsg)) {
            confirmMsg = ImString.getString((int) R.string.pay_core_default_confirm);
        }
        AlertDialogHelper.Builder canceledOnTouchOutside = AlertDialogHelper.build(context).title(errorView.getTitle()).content(errorView.getMessage()).confirm(confirmMsg).onConfirm(new View.OnClickListener(this, i, errorView) { // from class: com.xunmeng.pinduoduo.pay_core.error.b

            /* renamed from: a  reason: collision with root package name */
            private final a f18904a;
            private final int b;
            private final ErrorPayload.ErrorView c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f18904a.j(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18904a = this;
                this.b = i;
                this.c = errorView;
            }
        }).cancelable(false).canceledOnTouchOutside(false);
        if (com.xunmeng.pinduoduo.pay_core.e.a()) {
            canceledOnTouchOutside.showCloseBtn(true);
            canceledOnTouchOutside.setOnCloseBtnClickListener(new View.OnClickListener(this, errorView, i) { // from class: com.xunmeng.pinduoduo.pay_core.error.c

                /* renamed from: a  reason: collision with root package name */
                private final a f18905a;
                private final ErrorPayload.ErrorView b;
                private final int c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18905a.i(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18905a = this;
                    this.b = errorView;
                    this.c = i;
                }
            });
        }
        canceledOnTouchOutside.show();
        s(i, errorView.getOnShow());
    }

    private void o(Context context, final int i, final ErrorPayload.ErrorView errorView) {
        String message;
        if (!p(errorView.getOnConfirm()) && !p(errorView.getOnCancel())) {
            String confirmMsg = errorView.getConfirmMsg();
            if (TextUtils.isEmpty(confirmMsg)) {
                confirmMsg = ImString.getString((int) R.string.pay_core_default_confirm);
            }
            String cancelMsg = errorView.getCancelMsg();
            if (TextUtils.isEmpty(cancelMsg)) {
                cancelMsg = ImString.getString((int) R.string.pay_core_default_cancel);
            }
            AlertDialogHelper.Builder canceledOnTouchOutside = AlertDialogHelper.build(context).title(errorView.getTitle()).content(errorView.getMessage()).confirm(confirmMsg).onConfirm(new View.OnClickListener(this, i, errorView) { // from class: com.xunmeng.pinduoduo.pay_core.error.d

                /* renamed from: a  reason: collision with root package name */
                private final a f18906a;
                private final int b;
                private final ErrorPayload.ErrorView c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18906a.h(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18906a = this;
                    this.b = i;
                    this.c = errorView;
                }
            }).cancel(cancelMsg).onCancel(new View.OnClickListener(this, i, errorView) { // from class: com.xunmeng.pinduoduo.pay_core.error.e

                /* renamed from: a  reason: collision with root package name */
                private final a f18907a;
                private final int b;
                private final ErrorPayload.ErrorView c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18907a.g(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18907a = this;
                    this.b = i;
                    this.c = errorView;
                }
            }).cancelable(false).canceledOnTouchOutside(false);
            if (com.xunmeng.pinduoduo.pay_core.e.a()) {
                canceledOnTouchOutside.showCloseBtn(true);
                canceledOnTouchOutside.setOnCloseBtnClickListener(new View.OnClickListener(this, errorView, i) { // from class: com.xunmeng.pinduoduo.pay_core.error.f

                    /* renamed from: a  reason: collision with root package name */
                    private final a f18908a;
                    private final ErrorPayload.ErrorView b;
                    private final int c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f18908a.f(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f18908a = this;
                        this.b = errorView;
                        this.c = i;
                    }
                });
            }
            canceledOnTouchOutside.show();
            s(i, errorView.getOnShow());
            return;
        }
        if (!TextUtils.isEmpty(errorView.getTitle())) {
            message = errorView.getTitle();
        } else {
            message = errorView.getMessage();
        }
        q(context, message);
        HashMap hashMap = new HashMap();
        l.K(hashMap, "error_view", errorView.toString());
        ITracker.error().e(30084).d(33).f("ErrorPayload Action不可用").g(hashMap).l();
    }

    private void q(Context context, String str) {
        if (com.xunmeng.pinduoduo.pay_core.e.b() && (context instanceof Activity)) {
            com.aimi.android.common.util.a.b((Activity) context, str);
        } else {
            ToastUtil.showCustomToast(str);
        }
    }

    private void r(Context context, int i, ErrorPayload.ErrorView errorView) {
        if (com.xunmeng.pinduoduo.pay_core.e.b() && (context instanceof Activity)) {
            com.aimi.android.common.util.a.b((Activity) context, errorView.getTitle());
            s(i, errorView.getOnShow());
            return;
        }
        ToastUtil.showCustomToast(errorView.getTitle());
        s(i, errorView.getOnShow());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(ErrorPayload.ErrorView errorView, int i, View view) {
        if (errorView.getOnClose() != null) {
            s(i, errorView.getOnClose());
        } else {
            s(i, errorView.getOnCancel());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(int i, ErrorPayload.ErrorView errorView, View view) {
        s(i, errorView.getOnCancel());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(int i, ErrorPayload.ErrorView errorView, View view) {
        s(i, errorView.getOnConfirm());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(ErrorPayload.ErrorView errorView, int i, View view) {
        if (errorView.getOnClose() != null) {
            s(i, errorView.getOnClose());
        } else {
            s(i, errorView.getOnConfirm());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(int i, ErrorPayload.ErrorView errorView, View view) {
        s(i, errorView.getOnConfirm());
    }

    public void c(List<String> list) {
        this.k = list;
    }
}
