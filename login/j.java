package com.xunmeng.pinduoduo.login;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.login.entity.LoginChannel;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends o implements View.OnClickListener, MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    public View f17121a;
    public View b;
    public boolean c;
    private Context e;
    private boolean f;
    private boolean g;
    private a h;
    private View i;
    private View j;
    private View k;
    private View l;
    @EventTrackInfo(key = "page_name", value = "login")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10169")
    private String pageSn;
    @EventTrackInfo(key = "pdd_id", value = com.pushsdk.a.d)
    private String pddId;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void c(LoginChannel loginChannel);
    }

    private void m(Context context) {
        final View inflate;
        if (this.c) {
            inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02d5, (ViewGroup) null);
        } else {
            inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02d4, (ViewGroup) null);
        }
        this.l = inflate;
        setContentView(inflate);
        getWindow().setLayout(-1, -1);
        getWindow().setSoftInputMode(16);
        getWindow().setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.pdd_res_0x7f060089)));
        getWindow().setGravity(80);
        inflate.findViewById(R.id.pdd_res_0x7f0900b5).setOnClickListener(this);
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f090f10);
        this.f17121a = findViewById;
        findViewById.setOnClickListener(this);
        this.i = inflate.findViewById(R.id.pdd_res_0x7f090f28);
        View findViewById2 = inflate.findViewById(R.id.pdd_res_0x7f090f68);
        this.k = findViewById2;
        findViewById2.setOnClickListener(this);
        View findViewById3 = inflate.findViewById(R.id.pdd_res_0x7f090fbe);
        this.b = findViewById3;
        findViewById3.setOnClickListener(this);
        this.j = inflate.findViewById(R.id.pdd_res_0x7f091e09);
        if (this.f) {
            l.T(this.i, 8);
            l.T(this.j, 8);
        } else {
            this.i.setOnClickListener(this);
        }
        if (this.g) {
            l.T(this.f17121a, 8);
            l.T(this.b, 0);
            this.b.setOnClickListener(this);
        } else {
            l.T(this.f17121a, 0);
            this.f17121a.setOnClickListener(this);
            l.T(this.b, 8);
        }
        if (com.xunmeng.pinduoduo.login.a.a.Q() && com.xunmeng.pinduoduo.login.a.a.R()) {
            l.T(this.k, 0);
            l.T(this.j, 0);
            NewEventTrackerUtils.with(context).append("page_el_sn", 1455243).impr().track();
        } else {
            l.T(this.k, 8);
            l.T(this.j, 8);
        }
        inflate.findViewById(R.id.pdd_res_0x7f091783).setOnClickListener(this);
        if (!this.g) {
            inflate.findViewById(R.id.pdd_res_0x7f091a45).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.login.j.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (Build.VERSION.SDK_INT >= 16) {
                        j.this.f17121a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                    inflate.findViewById(R.id.pdd_res_0x7f091aa1).setX(inflate.findViewById(R.id.pdd_res_0x7f091a45).getX());
                    inflate.findViewById(R.id.pdd_res_0x7f091b6f).setX(inflate.findViewById(R.id.pdd_res_0x7f091a45).getX());
                }
            });
            if (this.c) {
                l.T(this.b, 0);
                inflate.findViewById(R.id.pdd_res_0x7f091c7a).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.login.j.2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        if (Build.VERSION.SDK_INT >= 16) {
                            j.this.b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        }
                        inflate.findViewById(R.id.pdd_res_0x7f091c7a).setX(inflate.findViewById(R.id.pdd_res_0x7f091a45).getX());
                    }
                });
                return;
            }
            return;
        }
        inflate.findViewById(R.id.pdd_res_0x7f091c7a).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.login.j.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT >= 16) {
                    j.this.f17121a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                inflate.findViewById(R.id.pdd_res_0x7f091aa1).setX(inflate.findViewById(R.id.pdd_res_0x7f091c7a).getX());
                inflate.findViewById(R.id.pdd_res_0x7f091b6f).setX(inflate.findViewById(R.id.pdd_res_0x7f091c7a).getX());
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (l.R("msg_weibo_plugin_loaded", message0.name)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073PT", "0");
            l.T(this.k, 0);
            l.T(this.j, 0);
        }
    }

    public j(Context context, boolean z, boolean z2) {
        super(context, R.style.pdd_res_0x7f110204);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.h = null;
        this.e = context;
        this.f = z;
        this.g = z2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if (aa.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Pw", "0");
            return;
        }
        LoginChannel loginChannel = null;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090f10) {
            loginChannel = LoginChannel.PHONE;
        } else if (id == R.id.pdd_res_0x7f090f28) {
            loginChannel = LoginChannel.QQ;
        } else if (id == R.id.pdd_res_0x7f090f68) {
            loginChannel = LoginChannel.WEIBO;
        } else if (id == R.id.pdd_res_0x7f091783) {
            if (this.g) {
                NewEventTrackerUtils.with(this.e).append("page_name", this.pageName).append("page_sn", this.pageSn).append("page_el_sn", 505681).click().track();
            }
            if (isShowing()) {
                dismiss();
            }
        } else if (id == R.id.pdd_res_0x7f0900b5) {
            if (isShowing()) {
                dismiss();
            }
        } else if (id == R.id.pdd_res_0x7f090fbe) {
            loginChannel = LoginChannel.WX;
        }
        if (loginChannel != null && (aVar = this.h) != null) {
            aVar.c(loginChannel);
            if (isShowing()) {
                dismiss();
            }
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m(this.e);
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        MessageCenter.getInstance().register(this, "msg_weibo_plugin_loaded");
    }

    public void d(a aVar) {
        this.h = aVar;
    }
}
