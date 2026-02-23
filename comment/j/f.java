package com.xunmeng.pinduoduo.comment.j;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.album.CommentAlbumParams;
import com.xunmeng.pinduoduo.comment.album.CommentCameraAlbumFragment;
import com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment;
import com.xunmeng.pinduoduo.comment.camera_video.t;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final BaseCommentCameraFragment f13594a;
    public final ViewGroup b;
    private FrameLayout k;
    private CommentCameraAlbumFragment l;
    private View m;
    private boolean n;
    private final Context o;
    private ObjectAnimator p;
    private ObjectAnimator q;
    private ObjectAnimator r;
    private ObjectAnimator s;
    private int t = 0;
    private CommentCameraViewModel u;

    public void g() {
        this.n = false;
        x();
        ObjectAnimator objectAnimator = this.p;
        if (objectAnimator != null && this.q != null && this.r != null) {
            if (objectAnimator.isRunning()) {
                this.p.cancel();
            }
            this.q.start();
            this.r.start();
        }
        this.b.setVisibility(0);
    }

    private void w() {
        CommentAlbumParams commentAlbumParams = new CommentAlbumParams();
        commentAlbumParams.orderSn = this.u.b().e().orderSn;
        commentAlbumParams.goodsId = this.u.b().e().goodsId;
        commentAlbumParams.maxSelectCount = this.u.b().e().selectCount;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("order_sn", commentAlbumParams.orderSn);
            jSONObject2.put("goods_id", commentAlbumParams.goodsId);
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.comment.utils.a.b());
            commentAlbumParams.videoMinSeconds = a2.optInt("video_min_seconds");
            commentAlbumParams.videoMaxSeconds = a2.optInt("video_max_seconds");
        } catch (JSONException e) {
            Logger.e("Pdd.CameraAlbumHolder", e);
        }
        commentAlbumParams.videoEditData = jSONObject2.toString();
        commentAlbumParams.trackBizMap = jSONObject.toString();
        Bundle bundle = new Bundle();
        bundle.putSerializable("album_params", commentAlbumParams);
        CommentCameraAlbumFragment commentCameraAlbumFragment = this.l;
        if (commentCameraAlbumFragment != null) {
            commentCameraAlbumFragment.setArguments(bundle);
        }
        if (this.u.b().e().mFromComment || !TextUtils.isEmpty(this.u.b().e().scene)) {
            if (this.u.b().e().takePicture && this.u.b().e().takeVideo) {
                this.t = 0;
            } else if (this.u.b().e().takePicture) {
                this.t = 1;
            } else {
                this.t = 2;
            }
        }
        this.u.b().l(this.t);
    }

    private void x() {
        if (this.p == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.k, "translationX", ScreenUtil.getDisplayWidthV2(this.o) * (-1.0f), 0.0f);
            this.p = ofFloat;
            ofFloat.setDuration(300L);
            this.p.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.comment.j.f.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    f.this.e();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    f.this.c();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }
            });
        }
        if (this.q == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.k, "translationX", 0.0f, ScreenUtil.getDisplayWidth(this.o) * (-1.0f));
            this.q = ofFloat2;
            ofFloat2.setDuration(300L);
            this.q.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.comment.j.f.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    f.this.f();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    f.this.b.setVisibility(0);
                    f.this.f13594a.as();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }
            });
        }
        if (this.r == null) {
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.b, "translationX", ScreenUtil.getDisplayWidth(this.o), 0.0f);
            this.r = ofFloat3;
            ofFloat3.setDuration(300L);
        }
        if (this.s == null) {
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.b, "translationX", 0.0f, ScreenUtil.getDisplayWidth(this.o));
            this.s = ofFloat4;
            ofFloat4.setDuration(300L);
        }
    }

    public void c() {
        if (this.f13594a.isAdded() && this.l != null) {
            this.u.b().c = true;
            FragmentTransaction beginTransaction = this.f13594a.getChildFragmentManager().beginTransaction();
            if (!this.l.isAdded()) {
                beginTransaction.add(R.id.pdd_res_0x7f0906a8, this.l, CommentCameraAlbumFragment.class.getName());
            } else {
                beginTransaction.show(this.l);
            }
            beginTransaction.commitNowAllowingStateLoss();
        }
    }

    public void d(boolean z) {
        t.l(this.o);
        this.n = true;
        if (z && this.q != null && this.p != null && this.s != null) {
            x();
            if (this.q.isRunning()) {
                this.q.cancel();
            }
            this.p.start();
            this.s.start();
            return;
        }
        c();
        e();
    }

    public void e() {
        this.b.setVisibility(8);
        this.f13594a.ar();
    }

    public void f() {
        if (this.f13594a.isAdded() && this.l != null) {
            FragmentTransaction beginTransaction = this.f13594a.getChildFragmentManager().beginTransaction();
            if (this.l.isAdded()) {
                beginTransaction.hide(this.l);
                beginTransaction.commitNowAllowingStateLoss();
            }
        }
    }

    public void i(com.xunmeng.pinduoduo.comment.h.a aVar) {
        CommentCameraAlbumFragment commentCameraAlbumFragment = this.l;
        if (commentCameraAlbumFragment != null) {
            commentCameraAlbumFragment.c(aVar);
        }
    }

    public boolean j() {
        CommentCameraAlbumFragment commentCameraAlbumFragment = this.l;
        if (commentCameraAlbumFragment != null) {
            return commentCameraAlbumFragment.onBackPressed();
        }
        return true;
    }

    public f(View view, BaseCommentCameraFragment baseCommentCameraFragment, ViewGroup viewGroup) {
        CommentCameraViewModel commentCameraViewModel;
        Context context = view.getContext();
        this.o = context;
        this.f13594a = baseCommentCameraFragment;
        if (context instanceof FragmentActivity) {
            commentCameraViewModel = CommentCameraViewModel.a((FragmentActivity) context);
        } else {
            commentCameraViewModel = new CommentCameraViewModel();
        }
        this.u = commentCameraViewModel;
        this.b = viewGroup;
        FragmentManager childFragmentManager = baseCommentCameraFragment.isAdded() ? baseCommentCameraFragment.getChildFragmentManager() : null;
        if (childFragmentManager != null) {
            CommentCameraAlbumFragment commentCameraAlbumFragment = (CommentCameraAlbumFragment) childFragmentManager.findFragmentByTag(CommentCameraAlbumFragment.class.getName());
            this.l = commentCameraAlbumFragment;
            if (commentCameraAlbumFragment != null) {
                childFragmentManager.beginTransaction().hide(this.l).commit();
            }
        }
        if (this.l == null) {
            this.l = new CommentCameraAlbumFragment();
        }
        w();
        v(view);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
        marginLayoutParams.topMargin = ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin;
        this.k.setLayoutParams(marginLayoutParams);
    }

    private void v(View view) {
        this.k = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906a8);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09015c);
        this.m = findViewById;
        findViewById.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f09015c) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000739M", "0");
            CommentCameraAlbumFragment commentCameraAlbumFragment = this.l;
            if (commentCameraAlbumFragment != null) {
                commentCameraAlbumFragment.b();
            }
        }
    }

    public boolean h() {
        return this.n;
    }
}
