package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;
import com.xunmeng.pinduoduo.chat.foundation.widget.UploadProgressHolder;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j;
import com.xunmeng.pinduoduo.deprecated.chat.entity.LogisticsMessage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bo extends BaseShareViewHolder {
    private TextView L;
    private Message M;
    private View.OnClickListener N = null;
    private j.a O;

    /* renamed from: a  reason: collision with root package name */
    public UploadProgressHolder f14109a;
    private Context i;
    private View j;
    private RoundedImageView k;

    private void T(int i, long j) {
        int max = Math.max(i, 0);
        this.f14109a.setProgress(max);
        if (max == 100) {
            S(j);
        }
    }

    public void b(Message message, int i, View view, String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("data_sdk_ui", str)) {
            com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.au.j(this.i, message, this.k, (Size) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getInfo(), Size.class), true);
        } else {
            com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.au.k(this.i, message, this.k);
        }
        if (i == 0) {
            c(message);
        } else {
            this.M = message;
            d(message, view);
        }
        y(this.k, message, i);
        this.k.setContentDescription("图片");
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bq

            /* renamed from: a  reason: collision with root package name */
            private final bo f14111a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f14111a.g(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14111a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(long j, int i) {
        Message message = this.M;
        if (message == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073hs", "0");
        } else if (j == com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()) && this.M.getStatus() == 0) {
            T(i, com.xunmeng.pinduoduo.aop_defensor.p.c(this.M.getId()));
        }
    }

    private void P(View view) {
        this.L = (TextView) view.findViewById(R.id.pdd_res_0x7f091734);
    }

    private void Q(View view) {
        this.f14109a = (UploadProgressHolder) view.findViewById(R.id.pdd_res_0x7f09113e);
        this.O = new j.a(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bp
            private final bo b;

            @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a
            public void a(long j, int i) {
                this.b.h(j, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().e(this.O);
    }

    private void R(Message message, View view) {
        if (message.getLstMessage() instanceof LogisticsMessage) {
            return;
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j a2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a();
        if (!a2.g()) {
            return;
        }
        int c = a2.c(com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()));
        if (message.getStatus() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            T(c, com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()));
        } else if (c >= 0 && c < 100 && message.getStatus() != 2) {
            T(100, com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()));
        } else {
            this.f14109a.b();
            a2.d(com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()));
        }
        if (Build.VERSION.SDK_INT > 15 && this.f14109a != null) {
            if (this.r) {
                this.f14109a.setBackground(null);
                return;
            }
            UploadProgressHolder uploadProgressHolder = this.f14109a;
            uploadProgressHolder.setBackground(uploadProgressHolder.getResources().getDrawable(R.drawable.pdd_res_0x7f070120));
        }
    }

    private void S(final long j) {
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "ImageShareViewHolder#hideProgress", new Runnable() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bo.1
            @Override // java.lang.Runnable
            public void run() {
                bo.this.f14109a.b();
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().d(j);
            }
        }, 200L);
    }

    public void c(Message message) {
        LstMessage lstMessage = message.getLstMessage();
        if (lstMessage.isShowAuto()) {
            String showAutoHint = lstMessage.getShowAutoHint();
            if (TextUtils.isEmpty(showAutoHint)) {
                showAutoHint = ImString.getString((int) R.string.app_chat_robot_reply);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.L, showAutoHint);
            this.L.setVisibility(0);
            return;
        }
        this.L.setVisibility(8);
    }

    public void e() {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().f(this.O);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        View.OnClickListener onClickListener;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (onClickListener = this.N) != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        super.u(view, i);
        this.j = view;
        this.i = view.getContext();
        if (i == 0) {
            P(view);
        } else {
            Q(view);
        }
        this.k = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b2b);
    }

    public bo f(View.OnClickListener onClickListener) {
        this.N = onClickListener;
        return this;
    }

    public void d(Message message, View view) {
        R(message, view);
    }
}
