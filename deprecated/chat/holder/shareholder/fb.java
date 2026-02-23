package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.bean.LongClickItem;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.widget.UploadProgressHolder;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoInfoEntity;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.SoftReference;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class fb extends BaseShareViewHolder {
    private Context M;
    private View N;
    private RoundedImageView O;
    private TextView P;
    private View Q;
    private View R;
    private View S;
    private SoftReference<Bitmap> T = null;
    private j.a U;

    /* renamed from: a  reason: collision with root package name */
    public IconView f14200a;
    public VideoInfoEntity b;
    public UploadProgressHolder c;
    public View.OnClickListener d;
    public Message e;

    private void ab(int i) {
        int max = Math.max(i, 0);
        this.f14200a.setVisibility(4);
        this.c.setProgress(max);
        if (max == 100) {
            aa();
        }
    }

    private void W(View view) {
        this.c = (UploadProgressHolder) this.S.findViewById(R.id.pdd_res_0x7f09113e);
        this.U = new j.a(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.fc
            private final fb b;

            @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a
            public void a(long j, int i) {
                this.b.L(j, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().e(this.U);
    }

    private String Y(int i) {
        String str;
        String str2;
        int i2 = i / BotDateUtil.HOUR;
        int i3 = (i - (i2 * BotDateUtil.HOUR)) / 60;
        int i4 = i % 60;
        if (i3 >= 10) {
            str = String.valueOf(i3);
        } else {
            str = "0" + String.valueOf(i3);
        }
        if (i4 >= 10) {
            str2 = String.valueOf(i4);
        } else {
            str2 = "0" + String.valueOf(i4);
        }
        if (i2 == 0) {
            return str + ":" + str2;
        }
        return i2 + ":" + str + ":" + str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(long j, int i) {
        Message message = this.e;
        if (message != null && j == com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()) && this.e.getStatus() == 0) {
            ab(i);
        }
    }

    public void f(Message message, int i, View view) {
        this.e = message;
        if (i == 0) {
            g(message);
        } else {
            h(message, view);
        }
        VideoInfoEntity videoInfoEntity = (VideoInfoEntity) message.getInfo(VideoInfoEntity.class);
        if (videoInfoEntity == null) {
            return;
        }
        this.b = videoInfoEntity;
        if (videoInfoEntity.getStatus() == 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.R, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.Q, 8);
            this.f14200a.setVisibility(8);
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.c(this.R, -16777216, 0, ScreenUtil.dip2px(4.0f));
            this.O.setImageDrawable(null);
            ViewGroup.LayoutParams layoutParams = this.O.getLayoutParams();
            layoutParams.width = ScreenUtil.dip2px(100.0f);
            layoutParams.height = ScreenUtil.dip2px(150.0f);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.R, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.Q, 0);
        this.f14200a.setVisibility(0);
        if (videoInfoEntity.getDuration() == 0) {
            this.P.setVisibility(4);
        } else {
            this.P.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.P, Y(videoInfoEntity.getDuration()));
        }
        X(this.M, message, this.O, videoInfoEntity);
        if (i == 1) {
            Z(view);
        }
        final List<LongClickItem> w = w(message, i);
        this.O.setOnLongClickListener(new View.OnLongClickListener(this, w) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.fd

            /* renamed from: a  reason: collision with root package name */
            private final fb f14203a;
            private final List b;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                return this.f14203a.k(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14203a = this;
                this.b = w;
            }
        });
    }

    public void j(Message message) {
        RoundedImageView roundedImageView = this.O;
        if (roundedImageView != null) {
            roundedImageView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.fb.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (fb.this.b != null && fb.this.b.getStatus() == 1) {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_chat_video_restricted));
                    } else if (fb.this.d != null) {
                        fb.this.d.onClick(view);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean k(List list, View view) {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.c(view, list, this.q, this.s);
        return true;
    }

    private void X(Context context, Message message, ImageView imageView, VideoInfoEntity videoInfoEntity) {
        com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.au.j(context, message, imageView, videoInfoEntity.getPreview().getSize(), true);
    }

    private void Z(View view) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j a2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a();
        if (!a2.g()) {
            return;
        }
        int c = a2.c(com.xunmeng.pinduoduo.aop_defensor.p.c(this.e.getId()));
        if (this.e.getStatus() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            ab(c);
        } else if (c >= 0 && c < 100 && this.e.getStatus() != 2) {
            ab(100);
        } else {
            this.c.b();
            a2.d(com.xunmeng.pinduoduo.aop_defensor.p.c(this.e.getId()));
        }
        if (Build.VERSION.SDK_INT > 15 && this.c != null) {
            if (this.r) {
                this.c.setBackground(null);
                return;
            }
            UploadProgressHolder uploadProgressHolder = this.c;
            uploadProgressHolder.setBackground(uploadProgressHolder.getResources().getDrawable(R.drawable.pdd_res_0x7f070120));
        }
    }

    private void aa() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("VideoShareViewHolder#hideProgress", new Runnable() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.fb.1
            @Override // java.lang.Runnable
            public void run() {
                fb.this.c.b();
                fb.this.f14200a.setVisibility(0);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().d(com.xunmeng.pinduoduo.aop_defensor.p.c(fb.this.e.getId()));
            }
        }, 200L);
    }

    public void i() {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().f(this.U);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        super.u(view, i);
        this.N = view;
        this.M = view.getContext();
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091428);
        this.S = findViewById;
        this.O = (RoundedImageView) findViewById.findViewById(R.id.pdd_res_0x7f090c78);
        this.P = (TextView) this.S.findViewById(R.id.pdd_res_0x7f091c52);
        this.f14200a = (IconView) this.S.findViewById(R.id.pdd_res_0x7f090ae3);
        this.Q = this.S.findViewById(R.id.pdd_res_0x7f09045c);
        this.R = this.S.findViewById(R.id.pdd_res_0x7f09048c);
        if (i == 0) {
            V(view);
        } else {
            W(view);
        }
    }

    private void V(View view) {
    }

    public void g(Message message) {
    }

    public void h(Message message, View view) {
    }
}
