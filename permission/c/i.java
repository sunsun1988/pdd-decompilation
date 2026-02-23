package com.xunmeng.pinduoduo.permission.c;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends PopupWindow {
    private static final List<h> i = Arrays.asList(new b(), new a(), new d(), new f(), new g(), new l());
    private static final AtomicBoolean k = new AtomicBoolean(false);
    private final AtomicBoolean j;

    public void f() {
        try {
            try {
                this.j.getAndSet(true);
                dismiss();
            } catch (Exception e) {
                Logger.e("PermissionPopup", e);
            }
        } finally {
            k.getAndSet(false);
        }
    }

    public static h c(Activity activity, String str, String... strArr) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074kB", "0");
        if (Build.VERSION.SDK_INT < 23) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kC", "0");
            return null;
        } else if (strArr != null && strArr.length != 0) {
            h hVar = null;
            String str2 = null;
            for (String str3 : strArr) {
                if (!TextUtils.isEmpty(str3) && PermissionManager.needRequestPermission(activity, str3)) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i);
                    while (true) {
                        if (!V.hasNext()) {
                            break;
                        }
                        h hVar2 = (h) V.next();
                        if (hVar2.a().contains(str3)) {
                            str2 = str3;
                            hVar = hVar2;
                            break;
                        }
                    }
                    if (hVar != null) {
                        break;
                    }
                }
            }
            if (hVar == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074kP", "0");
                return null;
            }
            Logger.logI("PermissionPopup", "targetPermission is " + str2, "0");
            if (!TextUtils.isEmpty(str) && (hVar instanceof a)) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("camera", str)) {
                    return new c();
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("face_verify", str)) {
                    return new e();
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("scan", str)) {
                    return new m();
                }
                return hVar;
            }
            return hVar;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kD", "0");
            return null;
        }
    }

    static void e(Activity activity, View view, h hVar) {
        if (!(view instanceof LinearLayout)) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) view;
        BarUtils.m(activity.getWindow());
        View inflate = LayoutInflater.from(activity).inflate(R.layout.pdd_res_0x7f0c08da, (ViewGroup) linearLayout, false);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b9b);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a5d);
        TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a5c);
        if (imageView != null) {
            imageView.setImageResource(hVar.b());
        }
        if (textView != null) {
            textView.setText(hVar.c());
        }
        if (textView2 != null) {
            textView2.setText(hVar.d());
        }
        hVar.a();
        int statusBarHeight = ScreenUtil.getStatusBarHeight(activity);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = statusBarHeight;
        linearLayout.addView(inflate, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(i iVar, ViewGroup viewGroup) {
        try {
            if (!iVar.j.get()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074lm", "0");
                iVar.showAtLocation(viewGroup, 0, 0, 0);
            }
        } catch (Exception e) {
            Logger.e("PermissionPopup", e);
            iVar.f();
        }
    }

    public i(View view) {
        super(view);
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        this.j = new AtomicBoolean(false);
    }

    public static i a(Activity activity, String str, String... strArr) {
        h c = c(activity, str, strArr);
        if (c != null) {
            return d(activity, c);
        }
        return null;
    }

    public static void b(Activity activity, View view, String str, String... strArr) {
        h c = c(activity, str, strArr);
        if (c != null) {
            e(activity, view, c);
        }
    }

    static i d(Activity activity, h hVar) {
        final ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View inflate = LayoutInflater.from(activity).inflate(R.layout.pdd_res_0x7f0c08da, viewGroup, false);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b9b);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a5d);
        TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a5c);
        if (imageView != null) {
            imageView.setImageResource(hVar.b());
        }
        if (textView != null) {
            textView.setText(hVar.c());
        }
        if (textView2 != null) {
            textView2.setText(hVar.d());
        }
        hVar.a();
        if (!k.getAndSet(true)) {
            final i iVar = new i(inflate);
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.permission.popup.i_0");
            iVar.setWidth(-1);
            iVar.setHeight(-2);
            inflate.setOnClickListener(new View.OnClickListener(iVar) { // from class: com.xunmeng.pinduoduo.permission.c.j

                /* renamed from: a  reason: collision with root package name */
                private final i f19045a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19045a.f();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19045a = iVar;
                }
            });
            long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("permission_popup_delay_time_long_6400", "0"), -1L);
            if (f < 1) {
                f = 800;
            }
            HandlerBuilder.getMainHandler(ThreadBiz.SA).postDelayed("PermissionPopup#realShowPopup", new Runnable(iVar, viewGroup) { // from class: com.xunmeng.pinduoduo.permission.c.k

                /* renamed from: a  reason: collision with root package name */
                private final i f19046a;
                private final ViewGroup b;

                @Override // java.lang.Runnable
                public void run() {
                    i.g(this.f19046a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19046a = iVar;
                    this.b = viewGroup;
                }
            }, f);
            return iVar;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074l9", "0");
        return null;
    }
}
