package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ag {
    private final PopupWindow h;
    private final ImageView i;
    private final TextView j;
    private final boolean l;
    private final String g = "VoiceMsgTipsPopupWindow";
    private final Runnable k = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ah

        /* renamed from: a  reason: collision with root package name */
        private final ag f9813a;

        @Override // java.lang.Runnable
        public void run() {
            this.f9813a.a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f9813a = this;
        }
    };
    private final Runnable m = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ai

        /* renamed from: a  reason: collision with root package name */
        private final ag f9814a;

        @Override // java.lang.Runnable
        public void run() {
            this.f9814a.a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f9814a = this;
        }
    };

    private void n(View view) {
        if (!this.h.isShowing()) {
            this.h.showAtLocation(view, 17, 0, 0);
            if (this.l) {
                this.h.update(ScreenUtil.dip2px(150.0f), ScreenUtil.dip2px(150.0f));
            }
        }
    }

    public void a() {
        if (this.h.isShowing()) {
            this.h.dismiss();
        }
    }

    public void e() {
        if (this.h.isShowing()) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("VoiceMsgTipsPopupWindow delayDismiss", this.k, 3000L);
        }
    }

    public boolean f() {
        return this.h.isShowing();
    }

    public ag(Context context, boolean z) {
        View inflate;
        LayoutInflater from = LayoutInflater.from(context);
        this.l = z;
        if (z) {
            inflate = from.inflate(R.layout.pdd_res_0x7f0c0166, (ViewGroup) null, false);
            PopupWindow popupWindow = new PopupWindow(inflate, -2, -2, false);
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            this.h = popupWindow;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow.setOutsideTouchable(true);
        } else {
            inflate = from.inflate(R.layout.pdd_res_0x7f0c0167, (ViewGroup) null, false);
            PopupWindow popupWindow2 = new PopupWindow(inflate, -1, -1, false);
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            this.h = popupWindow2;
            popupWindow2.setFocusable(true);
            popupWindow2.setOutsideTouchable(false);
        }
        this.i = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090c51);
        this.j = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09176b);
    }

    public void b(VoiceMsgInputPanel voiceMsgInputPanel) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.m);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.k);
        if (!this.h.isShowing()) {
            n(voiceMsgInputPanel);
        }
        this.i.setImageResource(R.drawable.pdd_res_0x7f070182);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, "手指松开，取消发送");
    }

    public void c(VoiceMsgInputPanel voiceMsgInputPanel) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.m);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.k);
        if (!this.h.isShowing()) {
            n(voiceMsgInputPanel);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, "说话时间太短");
        this.i.setImageResource(R.drawable.pdd_res_0x7f070185);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("VoiceMsgTipsPopupWindow tooShort", this.m, 500L);
    }

    public void d(VoiceMsgInputPanel voiceMsgInputPanel) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.m);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.k);
        if (!this.h.isShowing()) {
            n(voiceMsgInputPanel);
        }
        this.i.setImageResource(R.drawable.pdd_res_0x7f070188);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, "请调大音量后播放");
    }
}
