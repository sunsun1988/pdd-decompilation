package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.aimi.android.common.util.ToastUtil;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.base.widget.a;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.Emoticon;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.utils.y;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v extends BaseShareViewHolder {
    private static int V = ScreenUtil.dip2px(140.0f);
    private static int W = ScreenUtil.dip2px(50.0f);
    private static int X = ScreenUtil.dip2px(5.0f);
    private static int Y = ScreenUtil.dip2px(100.0f);
    private static int Z = ScreenUtil.dip2px(36.0f);
    public LinearLayout.LayoutParams L;
    public LinearLayout.LayoutParams M;
    private Context R;
    private Emoticon S;
    private View T;
    private int U;

    /* renamed from: a  reason: collision with root package name */
    public FrameLayout f14306a;
    public FrameLayout b;
    public ImageView c;
    public LinearLayout d;
    public ImageView e;
    public IconSVGView f;
    public View.OnClickListener g;
    public View.OnLongClickListener h;
    public com.xunmeng.pinduoduo.chat.foundation.utils.y i;
    public float j;
    public LinearLayout.LayoutParams k;

    private void ac() {
        Emoticon emoticon = this.S;
        if (emoticon != null && emoticon.getImgInfo() != null) {
            ad(this.S.getImgInfo());
            if (!com.aimi.android.common.util.j.l(this.R)) {
                this.i.b(1);
            } else if (this.i.f11387a != 2) {
                this.i.b(3);
            }
            if (this.f14306a.getTag() == this.S.getImgInfo().getUrl()) {
                this.i.b(2);
                return;
            } else {
                GlideUtils.with(this.R).load(this.S.getImgInfo().getUrl()).override(this.k.width, this.k.height).transform(new RoundedCornersTransformation(this.R, ScreenUtil.dip2px(4.0f), 0)).priority(Priority.IMMEDIATE).placeholder(P()).cacheConfig(new com.xunmeng.pinduoduo.glide.diskcache.d("chat_gif_glide_cache_key")).diskCacheStrategy(DiskCacheStrategy.SOURCE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.v.1
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                        v.this.i.b(1);
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                        v.this.f14306a.setTag(obj2);
                        v.this.i.b(2);
                        v.this.O(obj);
                        return false;
                    }
                }).build().into(this.c);
                return;
            }
        }
        this.i.b(1);
    }

    private void ad(Emoticon.ImgInfo imgInfo) {
        int i = W;
        float f = i;
        float f2 = i;
        int height = imgInfo.getHeight();
        int width = imgInfo.getWidth();
        if (height > 0 && width > 0) {
            int i2 = V;
            if (height <= i2 || height < width) {
                if (width <= i2) {
                    i2 = W;
                    if (height >= i2 || height > width) {
                        if (width >= i2 || width >= height) {
                            f2 = width;
                            f = height;
                        }
                    }
                }
                f2 = i2;
                f = (height * f2) / width;
            }
            f = i2;
            f2 = (width * f) / height;
        }
        if (this.f14306a.getLayoutParams().height != f) {
            this.f14306a.getLayoutParams().height = (int) f;
        }
        int i3 = Z;
        this.j = Math.min(f - i3, i3);
        int i4 = (int) f;
        this.k = new LinearLayout.LayoutParams((int) f2, i4);
        this.L = new LinearLayout.LayoutParams((int) Math.max(f2, W), (int) Math.max(f, W));
        this.M = new LinearLayout.LayoutParams(Y, i4);
        if (this.U == 0) {
            this.k.leftMargin = X;
            this.L.leftMargin = X;
            this.M.leftMargin = X;
            return;
        }
        this.k.rightMargin = X;
        this.L.rightMargin = X;
        this.M.rightMargin = X;
    }

    private void ae() {
        if (this.i != null) {
            return;
        }
        this.i = new com.xunmeng.pinduoduo.chat.foundation.utils.y(new y.a() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.v.2
            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.y.a
            public void b(int i) {
                if (i == 2) {
                    v.this.i.b(2);
                    return;
                }
                v.this.f14306a.setLayoutParams(v.this.M);
                v.this.f.edit().f(v.this.j).g();
                com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.b(v.this.e);
                v.this.d.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.U(v.this.e, 8);
                v.this.b.setVisibility(0);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.y.a
            public void c(int i) {
                LinearLayout.LayoutParams layoutParams;
                if (i == 2) {
                    v.this.i.b(2);
                    return;
                }
                FrameLayout frameLayout = v.this.f14306a;
                if (i == 1) {
                    layoutParams = v.this.M;
                } else {
                    layoutParams = v.this.L;
                }
                frameLayout.setLayoutParams(layoutParams);
                v.this.f14306a.setBackgroundDrawable(v.this.P());
                v.this.d.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(v.this.e, 0);
                v.this.b.setVisibility(0);
                com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.a(v.this.e, R.anim.pdd_res_0x7f01002c);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.y.a
            public void a(int i) {
                v.this.f14306a.setLayoutParams(v.this.k);
                v.this.f14306a.setBackgroundDrawable(new a.b().i().f9055a);
                com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.b(v.this.e);
                v.this.b.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(v.this.c, 0);
            }
        });
    }

    private Drawable af() {
        return new a.b().f(-1).h(ScreenUtil.dip2px(4.0f)).i().f9055a;
    }

    public void O(Object obj) {
        if (obj instanceof Drawable) {
            Drawable drawable = (Drawable) obj;
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float f = (this.k.width * 1.01f) / this.k.height;
            float f2 = intrinsicWidth / intrinsicHeight;
            if (f2 < (this.k.width * 0.99f) / this.k.height || f2 > f) {
                this.f14306a.setBackgroundDrawable(af());
            }
        }
    }

    public Drawable P() {
        return new a.b().f(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#e0e0e0")).h(ScreenUtil.dip2px(4.0f)).i().f9055a;
    }

    public void N(Message message, int i) {
        this.S = (Emoticon) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getInfo(), Emoticon.class);
        View.OnClickListener onClickListener = this.g;
        if (onClickListener != null) {
            this.c.setOnClickListener(onClickListener);
        }
        ac();
        this.c.setOnLongClickListener(this.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(View view) {
        if (!com.aimi.android.common.util.j.l(NewBaseApplication.getContext())) {
            ToastUtil.showCustomToast(ImString.get(R.string.im_err_no_network));
        } else {
            ac();
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        this.R = view.getContext();
        this.f14306a = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906dd);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a9d);
        this.T = view.findViewById(R.id.pdd_res_0x7f090aa1);
        this.b = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906de);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa0);
        this.d = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e69);
        this.f = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09096c);
        this.d.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.w

            /* renamed from: a  reason: collision with root package name */
            private final v f14308a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f14308a.Q(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14308a = this;
            }
        });
        ae();
        this.U = i;
        if (i == 0) {
            aa(view);
        } else {
            ab(view);
        }
    }

    private void aa(View view) {
    }

    private void ab(View view) {
    }
}
