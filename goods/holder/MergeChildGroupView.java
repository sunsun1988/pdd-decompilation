package com.xunmeng.pinduoduo.goods.holder;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.ui.widget.TagSpan;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class MergeChildGroupView implements android.arch.lifecycle.f, MessageReceiver {
    public static boolean canLoopIconAnimation;
    public static com.android.efix.a efixTag;
    public static boolean pxqNotShowIconAnimation;
    protected final int DP30;
    protected final int DP60;
    protected NearbyViewWithText avatarContainer;
    protected int avatarSize;
    protected m callback;
    protected View countDownContainer;
    protected boolean enableGroupButtonAnimation;
    protected CombineGroup group;
    protected int groupHeight;
    protected LayoutInflater inflater;
    protected View itemView;
    protected ImageView ivButtonIcon;
    private long lastAnimationTime;
    protected LinearLayout llLocalGroup;
    protected int moveUpStyle;
    protected View nickContainer;
    protected FrameLayout parentContainer;
    protected boolean playingButtonIconAnimation;
    protected TextView tvCombineTip;
    protected TextView tvJoinGroup;
    protected View tvJoinGroupNew;
    protected TextView tvNicknames;
    protected int tvTextColor;
    private ViewStub viewStub;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startButtonIconAnimation */
    public void bridge$lambda$0$MergeChildGroupView() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 7599).f1422a && this.enableGroupButtonAnimation && !this.playingButtonIconAnimation && !pxqNotShowIconAnimation) {
            if (isFastAnimation(500L)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073BK", "0");
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(520);
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15888a;

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (com.android.efix.d.c(new Object[]{animator}, this, f15888a, false, 7579).f1422a) {
                        return;
                    }
                    if (MergeChildGroupView.this.ivButtonIcon != null) {
                        MergeChildGroupView.this.ivButtonIcon.setPivotX(0.0f);
                        MergeChildGroupView.this.ivButtonIcon.setPivotY(MergeChildGroupView.this.ivButtonIcon.getHeight());
                    }
                    MergeChildGroupView.this.playingButtonIconAnimation = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    MergeChildGroupView.this.playingButtonIconAnimation = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }
            });
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.goods.holder.p

                /* renamed from: a  reason: collision with root package name */
                private final MergeChildGroupView f15958a;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f15958a.lambda$startButtonIconAnimation$0$MergeChildGroupView(valueAnimator);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15958a = this;
                }
            });
            PddHandler mainHandler = HandlerBuilder.getMainHandler(ThreadBiz.Goods);
            ofFloat.getClass();
            mainHandler.postDelayed("MergeChildGroupView#startButtonIconAnimation", q.a(ofFloat), 550L);
            if (canLoopIconAnimation) {
                HandlerBuilder.getMainHandler(ThreadBiz.Goods).postDelayed("MergeChildGroupView#startButtonIconAnimation", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.holder.r

                    /* renamed from: a  reason: collision with root package name */
                    private final MergeChildGroupView f15959a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15959a.bridge$lambda$0$MergeChildGroupView();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15959a = this;
                    }
                }, 1980L);
            }
        }
    }

    public void adaptUiForUpStyle(int i) {
        View view;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 7600).f1422a && (view = this.itemView) != null && view.getContext() != null) {
            this.moveUpStyle = i;
            Context context = this.itemView.getContext();
            this.avatarSize = 32;
            this.tvNicknames.setTextSize(1, 14.0f);
            NearbyViewWithText nearbyViewWithText = this.avatarContainer;
            if (nearbyViewWithText != null) {
                nearbyViewWithText.p(context.getResources().getColor(R.color.pdd_res_0x7f0602f7), com.xunmeng.pinduoduo.goods.utils.a.c, context.getResources().getColor(R.color.pdd_res_0x7f0602f7), com.xunmeng.pinduoduo.goods.utils.a.c);
            }
            this.tvNicknames.setTextColor(this.tvTextColor);
        }
    }

    public abstract void bindData(CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.model.ad adVar, boolean z, boolean z2);

    public void bindGroupBtn(String str, String str2) {
        View view;
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 7601).f1422a && this.tvJoinGroup != null && this.tvJoinGroupNew != null && (view = this.itemView) != null) {
            Context context = view.getContext();
            if (!com.xunmeng.pinduoduo.goods.util.n.a(context)) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                this.tvJoinGroup.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.tvJoinGroupNew, 0);
                ImageView imageView = (ImageView) this.tvJoinGroupNew.findViewById(R.id.pdd_res_0x7f090af9);
                if (imageView != null) {
                    GlideUtils.with(context).load(str).into(imageView);
                }
                TextView textView = (TextView) this.tvJoinGroupNew.findViewById(R.id.pdd_res_0x7f091926);
                if (textView != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str2);
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.tvJoinGroupNew, 8);
            this.tvJoinGroup.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvJoinGroup, str2);
        }
    }

    public TagSpan getGroupTagSpan() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7603);
        if (c.f1422a) {
            return (TagSpan) c.b;
        }
        return new TagSpan(new TagSpan.Builder().setTextSize(ScreenUtil.dip2px(13.0f)).setPaddingHorizontal(ScreenUtil.dip2px(2.0f)).setTextWithTopAndBottom(false).setHeight(ScreenUtil.dip2px(17.0f)).setTranslationY(ScreenUtil.dip2px(2.0f)).setTranslationX(ScreenUtil.dip2px(-2.3f)).setTagStyle(Paint.Style.STROKE).setStrokeWidth(ScreenUtil.dip2px(0.5f)));
    }

    public String getShortName(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, efixTag, false, 7604);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.goods.util.q.q(str, i);
    }

    public abstract void hideView();

    public abstract void inflateStub(ViewStub viewStub);

    public void initIvButtonIcon(ImageView imageView, com.xunmeng.pinduoduo.goods.entity.l lVar) {
        if (com.android.efix.d.c(new Object[]{imageView, lVar}, this, efixTag, false, 7597).f1422a) {
            return;
        }
        ay.m(imageView, ScreenUtil.dip2px(lVar.j));
        ay.l(imageView, ScreenUtil.dip2px(lVar.i));
        GlideUtils.with(imageView.getContext()).load(lVar.n).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).memoryCache(true).into(imageView);
    }

    public boolean isFastAnimation(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, efixTag, false, 7606);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.lastAnimationTime;
        if (0 >= j2 || j2 >= j) {
            this.lastAnimationTime = currentTimeMillis;
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (!com.android.efix.d.c(new Object[]{message0}, this, efixTag, false, 7608).f1422a && this.enableGroupButtonAnimation && TextUtils.equals(message0.name, "goods_detail_button_icon_animation")) {
            HandlerBuilder.getMainHandler(ThreadBiz.Goods).postDelayed("MergeChildGroupView#onReceive", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.holder.s

                /* renamed from: a  reason: collision with root package name */
                private final MergeChildGroupView f15960a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15960a.bridge$lambda$0$MergeChildGroupView();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15960a = this;
                }
            }, 1980L);
        }
    }

    public MergeChildGroupView showView(CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.model.ad adVar, m mVar2, boolean z, boolean z2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{combineGroup, mVar, adVar, mVar2, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, efixTag, false, 7595);
        if (c.f1422a) {
            return (MergeChildGroupView) c.b;
        }
        this.callback = mVar2;
        inflateStub(this.viewStub);
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.height = this.groupHeight;
        this.itemView.setLayoutParams(layoutParams);
        if (adVar.m()) {
            adaptUiForUpStyle(adVar.l());
        }
        bindData(combineGroup, mVar, adVar, z, z2);
        if (this.enableGroupButtonAnimation) {
            MessageCenter.getInstance().register(this, "goods_detail_button_icon_animation");
            bridge$lambda$0$MergeChildGroupView();
        }
        return this;
    }

    public abstract void stopView();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$startButtonIconAnimation$0$MergeChildGroupView(ValueAnimator valueAnimator) {
        if (this.ivButtonIcon == null) {
            return;
        }
        float d = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
        if (d < 0.15f) {
            float f = 1.0f - d;
            this.ivButtonIcon.setScaleX(f);
            this.ivButtonIcon.setScaleY(f);
            this.ivButtonIcon.setRotation((d * (-4.0f)) / 0.15f);
        } else if (d >= 0.15f && d < 0.7f) {
            float f2 = (d - 0.15f) / 0.55f;
            float f3 = (0.15f * f2) + 0.85f;
            this.ivButtonIcon.setScaleX(f3);
            this.ivButtonIcon.setScaleY(f3);
            this.ivButtonIcon.setRotation((f2 * 8.0f) - 4.0f);
        } else if (d >= 0.7f && d <= 1.0f) {
            this.ivButtonIcon.setRotation(4.0f - (((d - 0.7f) / 0.3f) * 4.0f));
        }
    }

    public MergeChildGroupView() {
        int i = com.xunmeng.android_ui.a.a.n + com.xunmeng.android_ui.a.a.n;
        this.DP30 = i;
        this.DP60 = i + i;
        this.avatarSize = 36;
        this.tvTextColor = -15395562;
        this.moveUpStyle = 0;
        this.groupHeight = com.xunmeng.pinduoduo.goods.utils.a.ak;
        this.enableGroupButtonAnimation = com.xunmeng.pinduoduo.goods.util.j.cs();
        this.playingButtonIconAnimation = false;
    }

    public MergeChildGroupView(ViewStub viewStub) {
        int i = com.xunmeng.android_ui.a.a.n + com.xunmeng.android_ui.a.a.n;
        this.DP30 = i;
        this.DP60 = i + i;
        this.avatarSize = 36;
        this.tvTextColor = -15395562;
        this.moveUpStyle = 0;
        this.groupHeight = com.xunmeng.pinduoduo.goods.utils.a.ak;
        this.enableGroupButtonAnimation = com.xunmeng.pinduoduo.goods.util.j.cs();
        this.playingButtonIconAnimation = false;
        this.viewStub = viewStub;
    }

    public void setGroupHeight(int i) {
        this.groupHeight = i;
    }

    public void setOnclickListener(m mVar) {
        this.callback = mVar;
    }

    public void setParentContainer(FrameLayout frameLayout) {
        this.parentContainer = frameLayout;
    }
}
