package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aimi.android.common.util.ToastUtil;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.utils.y;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.submsg.GifMessage;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z extends BaseShareViewHolder {
    private Context L;
    private View M;
    private GifMessage N;

    /* renamed from: a  reason: collision with root package name */
    public ImageView f14311a;
    public FrameLayout b;
    ImageView c;
    public FrameLayout d;
    public FrameLayout e;
    public View.OnClickListener f;
    public com.xunmeng.pinduoduo.chat.foundation.utils.y g;

    private void Q(GifMessage gifMessage, final int i) {
        if (this.g.f11387a != 2) {
            this.g.b(3);
        }
        GlideUtils.with(this.L).load(gifMessage.getGifUrl()).priority(Priority.IMMEDIATE).cacheConfig(new com.xunmeng.pinduoduo.glide.diskcache.d("chat_gif_glide_cache_key")).diskCacheStrategy(DiskCacheStrategy.SOURCE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.z.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                if (i == 0) {
                    com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 46, 1);
                } else {
                    com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 47, 1);
                }
                z.this.g.b(1);
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                z.this.g.b(2);
                return false;
            }
        }).build().into(this.f14311a);
    }

    private void R() {
        if (this.g != null) {
            return;
        }
        this.g = new com.xunmeng.pinduoduo.chat.foundation.utils.y(new y.a() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.z.2
            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.y.a
            public void a(int i) {
                com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.b(z.this.c);
                z.this.e.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(z.this.f14311a, 0);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.y.a
            public void b(int i) {
                com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.b(z.this.c);
                z.this.d.setVisibility(0);
                z.this.b.setVisibility(8);
                z.this.e.setVisibility(0);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.y.a
            public void c(int i) {
                z.this.d.setVisibility(8);
                z.this.b.setVisibility(0);
                z.this.e.setVisibility(0);
                com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.a(z.this.c, R.anim.pdd_res_0x7f01002c);
            }
        });
    }

    public void h(Message message, int i) {
        if (i == 0) {
            i(message);
        } else {
            j(message);
        }
        GifMessage gifMessage = (GifMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getInfo(), GifMessage.class);
        this.N = gifMessage;
        Q(gifMessage, i);
        View.OnClickListener onClickListener = this.f;
        if (onClickListener != null) {
            this.f14311a.setOnClickListener(onClickListener);
        }
        y(this.f14311a, message, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(int i, View view) {
        if (!com.aimi.android.common.util.j.l(NewBaseApplication.getContext())) {
            ToastUtil.showCustomToast(ImString.get(R.string.im_err_no_network));
        } else {
            Q(this.N, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, final int i) {
        super.u(view, i);
        this.L = view.getContext();
        if (i == 0) {
            O(view);
        } else {
            P(view);
        }
        this.f14311a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a9d);
        this.M = view.findViewById(R.id.pdd_res_0x7f090aa1);
        this.b = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090802);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bab);
        this.d = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090800);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09150f);
        this.e = frameLayout;
        frameLayout.setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.d.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.aa

            /* renamed from: a  reason: collision with root package name */
            private final z f14044a;
            private final int b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f14044a.k(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14044a = this;
                this.b = i;
            }
        });
        R();
    }

    private void O(View view) {
    }

    private void P(View view) {
    }

    public void i(Message message) {
    }

    public void j(Message message) {
    }
}
