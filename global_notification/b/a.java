package com.xunmeng.pinduoduo.global_notification.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup f15588a;
    private View h;
    private TextView i;
    private TextView j;
    private TextView k;
    private ImageView l;
    private c m;

    private void n(ViewGroup viewGroup, View view, int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = i;
        layoutParams.leftMargin = ScreenUtil.dip2px(6.0f);
        layoutParams.rightMargin = ScreenUtil.dip2px(6.0f);
        viewGroup.addView(view, layoutParams);
    }

    private void p(long j) {
        if (j > 0) {
            String o = o(j, TimeStamp.getRealLocalTimeV2());
            TextView textView = this.k;
            if (textView != null) {
                l.O(textView, o);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.global_notification.b.c
    public void c(GlobalEntity globalEntity) {
        if (globalEntity != null) {
            p(globalEntity.getSendTime());
            q(globalEntity.getLogo());
            r(globalEntity);
            s(globalEntity.getMsg());
        }
    }

    @Override // com.xunmeng.pinduoduo.global_notification.b.c
    public void d() {
        c cVar = this.m;
        if (cVar != null) {
            cVar.d();
            PLog.logI("GlobalNotificationViewNew", "gray hide previousView -> currentView hashcode:" + l.q(this) + ", previousView hashcode:" + l.q(this.m), "0");
            this.m = null;
        }
        Animation animation = b().getAnimation();
        if (animation != null) {
            b().clearAnimation();
            animation.cancel();
        }
        b().setOnClickListener(null);
        l.T(b(), 8);
        final int q = l.q(this);
        this.f15588a.post(new Runnable() { // from class: com.xunmeng.pinduoduo.global_notification.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.f15588a.removeView(a.this.b());
                PLog.logI("GlobalNotificationViewNew", "Global Notification Disappear:" + q, "0");
            }
        });
    }

    public a(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        this.f15588a = viewGroup;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c010f, viewGroup, false);
        this.h = inflate;
        this.i = (TextView) this.h.findViewById(R.id.pdd_res_0x7f0910ec);
        this.j = (TextView) this.h.findViewById(R.id.pdd_res_0x7f0910e8);
        this.k = (TextView) this.h.findViewById(R.id.pdd_res_0x7f0910ed);
        this.l = (ImageView) this.h.findViewById(R.id.pdd_res_0x7f0910e9);
        l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f0910eb), ImString.getString((int) R.string.app_chat_global_notification_logo_name));
        n(viewGroup, this.h, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String g(String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_trim_msg_58700", true)) {
            return l.l(str);
        }
        return str;
    }

    private String o(long j, long j2) {
        long mills = (DateUtil.getMills(j2) - DateUtil.getMills(j)) / 1000;
        if (mills > 31536000) {
            return (mills / 31536000) + "年前";
        } else if (mills > 2592000) {
            return (mills / 2592000) + "个月前";
        } else if (mills > 86400) {
            return (mills / 86400) + "天前";
        } else if (mills > 3600) {
            return (mills / 3600) + "小时前";
        } else if (mills > 60) {
            return (mills / 60) + "分钟前";
        } else {
            return "现在";
        }
    }

    private void q(String str) {
        if (!TextUtils.isEmpty(str)) {
            l.U(this.l, 0);
            GlideUtils.with(this.h.getContext()).load(str).build().into(this.l);
            return;
        }
        l.U(this.l, 8);
    }

    private void r(GlobalEntity globalEntity) {
        String name = globalEntity.getName();
        if (TextUtils.isEmpty(name)) {
            if (globalEntity.getType() == 1) {
                name = ImString.get(R.string.app_chat_global_notification_im_title_default_mall_name);
            } else if (globalEntity.getType() == 6) {
                name = ImString.get(R.string.app_chat_global_notification_logistic_titles);
            } else {
                name = ImString.get(R.string.im_title_default_nickname);
            }
        }
        l.O(this.i, name);
    }

    private void s(String str) {
        l.O(this.j, (String) m.b.a(str).g(b.f15590a).c(com.pushsdk.a.d));
    }

    @Override // com.xunmeng.pinduoduo.global_notification.b.c
    public void e(c cVar) {
        this.m = cVar;
    }

    @Override // com.xunmeng.pinduoduo.global_notification.b.c
    public View b() {
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.global_notification.b.c
    public c f() {
        return this.m;
    }
}
