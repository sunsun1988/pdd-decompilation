package com.xunmeng.pinduoduo.review.a;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.review.video.widght.BaseVideoView;
import com.xunmeng.pinduoduo.review.video.widght.PgcListVideoView;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class av extends PagerAdapter implements BaseVideoView.a {
    public View.OnClickListener b;
    private LayoutInflater r;
    private com.xunmeng.pinduoduo.review.h.c s;
    private String t;
    private int u;
    private int v;
    private PgcListVideoView w;
    private List<a> q = new LinkedList();

    /* renamed from: a  reason: collision with root package name */
    public int f19734a = 0;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Comment.PicturesEntity f19738a;
        public Comment.VideoEntity b;
        public boolean c;

        public a(Comment.PicturesEntity picturesEntity, Comment.VideoEntity videoEntity, boolean z) {
            this.f19738a = picturesEntity;
            this.b = videoEntity;
            this.c = z;
        }
    }

    private Object x(ViewGroup viewGroup, int i) {
        if (this.s == null) {
            return y(viewGroup, i);
        }
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
            a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i);
            if (aVar != null && aVar.b != null) {
                Context context = viewGroup.getContext();
                PgcListVideoView pgcListVideoView = new PgcListVideoView(context);
                viewGroup.addView(pgcListVideoView, -1, -1);
                com.xunmeng.pinduoduo.review.video.a.c O = this.s.O();
                pgcListVideoView.q(O.b(context));
                pgcListVideoView.setVideoItem(pgcListVideoView.getVideoItem().f(aVar.b));
                pgcListVideoView.setCallback(this);
                pgcListVideoView.setMuteState(O.f19899a);
                this.w = pgcListVideoView;
                return pgcListVideoView;
            }
            return y(viewGroup, i);
        }
        return y(viewGroup, i);
    }

    private Object y(ViewGroup viewGroup, int i) {
        float f;
        float f2;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        View inflate = this.r.inflate(R.layout.pdd_res_0x7f0c043b, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b8c);
        final ImageView imageView2 = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b8d);
        final View findViewById = inflate.findViewById(R.id.pdd_res_0x7f091dc4);
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, 8);
        viewGroup.addView(inflate, layoutParams);
        if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
            imageView.setBackgroundColor(-1);
            return inflate;
        }
        a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i);
        if (aVar == null) {
            imageView.setBackgroundColor(-1);
            return inflate;
        }
        Comment.PicturesEntity picturesEntity = aVar.f19738a;
        if (viewGroup.getContext() != null && picturesEntity != null) {
            GlideUtils.Builder diskCacheStrategy = GlideUtils.with(viewGroup.getContext()).load(picturesEntity.url).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).diskCacheStrategy(DiskCacheStrategy.SOURCE);
            int i2 = this.u;
            if (i2 != 0) {
                f = this.v / i2;
            } else {
                f = 0.0f;
            }
            if (picturesEntity.width != 0) {
                f2 = picturesEntity.height / picturesEntity.width;
            } else {
                f2 = 0.0f;
            }
            if (e()) {
                if (i != 1 && i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) - 1) {
                    if (f2 > f && f > 0.0f) {
                        diskCacheStrategy.centerCrop();
                    } else {
                        findViewById.getLayoutParams().height = (int) (f2 * this.u);
                        diskCacheStrategy.fitCenter();
                    }
                } else {
                    diskCacheStrategy.centerCrop();
                    if (!TextUtils.isEmpty(this.t)) {
                        GlideUtils.with(viewGroup.getContext()).load(this.t).nonUsePdic().centerCrop().diskCacheStrategy(DiskCacheStrategy.ALL).decodeDesiredSize(this.u, this.v).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.review.a.av.1
                            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                                if (findViewById.getVisibility() == 0) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                                    return false;
                                }
                                return false;
                            }

                            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                                return false;
                            }
                        }).into(imageView2);
                        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, 0);
                    }
                }
            } else if (i == 0) {
                diskCacheStrategy.centerCrop();
                if (!TextUtils.isEmpty(this.t)) {
                    GlideUtils.with(viewGroup.getContext()).load(this.t).centerCrop().diskCacheStrategy(DiskCacheStrategy.ALL).decodeDesiredSize(this.u, this.v).nonUsePdic().listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.review.a.av.2
                        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                        public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                            if (findViewById.getVisibility() == 0) {
                                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                                return false;
                            }
                            return false;
                        }

                        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                        public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                            return false;
                        }
                    }).into(imageView2);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, 0);
                }
            } else if (f2 > f && f > 0.0f) {
                diskCacheStrategy.centerCrop();
            } else {
                findViewById.getLayoutParams().height = (int) (f2 * this.u);
                diskCacheStrategy.fitCenter();
            }
            diskCacheStrategy.listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.review.a.av.3
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    if (imageView2.getVisibility() == 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, 8);
                    }
                    if (findViewById.getVisibility() == 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                        return false;
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    return false;
                }
            });
            diskCacheStrategy.into(imageView);
            inflate.setOnClickListener(this.b);
            return inflate;
        }
        imageView.setBackgroundColor(-1);
        return inflate;
    }

    public void c(List<Comment.PicturesEntity> list, List<Comment.VideoEntity> list2, com.xunmeng.pinduoduo.review.h.c cVar, String str, int i, int i2) {
        Comment.VideoEntity videoEntity;
        this.t = str;
        this.s = cVar;
        this.u = i;
        this.v = i2;
        this.q.clear();
        if (list2 != null && !list2.isEmpty()) {
            videoEntity = (Comment.VideoEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 0);
            videoEntity.setCurrentDuration(0);
            videoEntity.setCurMuteState(false);
        } else {
            videoEntity = null;
        }
        if (videoEntity != null) {
            Comment.PicturesEntity picturesEntity = new Comment.PicturesEntity();
            picturesEntity.url = videoEntity.getCoverImageUrl();
            picturesEntity.height = videoEntity.getCoverImageHeight();
            picturesEntity.width = videoEntity.getCoverImageWidth();
            this.q.add(new a(picturesEntity, videoEntity, true));
        }
        if (list != null && !list.isEmpty()) {
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i3++) {
                Comment.PicturesEntity picturesEntity2 = (Comment.PicturesEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3);
                if (picturesEntity2 != null) {
                    this.q.add(new a(picturesEntity2, null, false));
                }
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) > 1) {
            List<a> list3 = this.q;
            com.xunmeng.pinduoduo.aop_defensor.l.C(this.q, 0, new a(((a) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, com.xunmeng.pinduoduo.aop_defensor.l.u(list3) - 1)).f19738a, null, false));
            this.q.add(new a(((a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, 0)).f19738a, null, false));
            this.f19734a = 1;
        } else {
            this.f19734a = 0;
        }
        notifyDataSetChanged();
    }

    public int d() {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.q);
        if (u <= 1) {
            return u;
        }
        return u - 2;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj instanceof View) {
            com.xunmeng.pinduoduo.review.h.c cVar = this.s;
            if (cVar != null && (obj instanceof PgcListVideoView)) {
                cVar.O().e((PgcListVideoView) obj);
            }
            viewGroup.removeView((View) obj);
        }
    }

    public boolean e() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) > 1) {
            return true;
        }
        return false;
    }

    public void f(int i) {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.q);
        if (u <= 1) {
            this.f19734a = i;
        } else if (i == 0) {
            this.f19734a = u - 2;
        } else if (i == u - 1) {
            this.f19734a = 1;
        } else {
            this.f19734a = i;
        }
    }

    public void g() {
        com.xunmeng.pinduoduo.review.h.c cVar = this.s;
        if (cVar != null) {
            cVar.O().e(this.w);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.q);
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public void l(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Di", "0");
        com.xunmeng.pinduoduo.review.h.c cVar = this.s;
        if (cVar != null && z(i) == 3) {
            cVar.O().f(this.w);
        }
    }

    public void m(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dm", "0");
        com.xunmeng.pinduoduo.review.h.c cVar = this.s;
        if (cVar != null && z(i) == 3 && this.w != null) {
            com.xunmeng.pinduoduo.review.video.a.c O = cVar.O();
            com.xunmeng.pinduoduo.review.video.b.c g = O.g();
            if (g == null) {
                PgcListVideoView pgcListVideoView = this.w;
                pgcListVideoView.q(O.b(pgcListVideoView.getContext()));
            } else {
                this.w.q(g);
            }
            this.w.setMuteState(O.f19899a);
            this.w.w(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView.a
    public void n(boolean z, View view) {
        com.xunmeng.pinduoduo.review.h.c cVar = this.s;
        if (cVar != null && this.w != null) {
            cVar.o = !z;
            if (!z) {
                com.xunmeng.pinduoduo.review.video.a.c O = this.s.O();
                O.j(this.w.getVideoController());
                this.w.setMuteState(O.f19899a);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView.a
    public void o(boolean z, View view) {
        com.xunmeng.pinduoduo.review.h.c cVar = this.s;
        if (cVar == null) {
            return;
        }
        cVar.O().f19899a = !z;
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView.a
    public void p(boolean z, View view) {
        com.xunmeng.pinduoduo.review.h.c cVar = this.s;
        if (cVar != null && this.w != null) {
            cVar.o = true;
            if (!z) {
                com.xunmeng.pinduoduo.review.video.a.c O = this.s.O();
                O.j(this.w.getVideoController());
                this.w.setMuteState(O.f19899a);
                this.w.w(true);
                return;
            }
            View.OnClickListener onClickListener = this.b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        PgcListVideoView pgcListVideoView = this.w;
        if (pgcListVideoView != null && pgcListVideoView != obj) {
            pgcListVideoView.x();
        }
    }

    public av(Context context) {
        this.r = LayoutInflater.from(context);
    }

    private int z(int i) {
        a aVar;
        if (!com.xunmeng.pinduoduo.review.video.a.b() || i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) || (aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i)) == null || !aVar.c) {
            return 1;
        }
        return 3;
    }

    public boolean h(int i) {
        if (z(i) != 3) {
            return false;
        }
        com.xunmeng.pinduoduo.review.h.c cVar = this.s;
        if (cVar != null && this.w != null) {
            com.xunmeng.pinduoduo.review.video.a.c O = cVar.O();
            O.j(this.w.getVideoController());
            this.w.setMuteState(O.f19899a);
            this.w.w(false);
            return true;
        }
        return true;
    }

    public void i(int i) {
        PgcListVideoView pgcListVideoView;
        if (z(i) == 3 && (pgcListVideoView = this.w) != null) {
            pgcListVideoView.x();
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (z(i) != 3) {
            return y(viewGroup, i);
        }
        return x(viewGroup, i);
    }

    public void j(int i, PDDFragment pDDFragment, String str, String str2, String str3) {
        String str4;
        if (z(i) == 3 && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
            a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i);
            EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(pDDFragment).pageElSn(4149349).appendSafely("pgc_id", str).appendSafely("goods_id", str2).appendSafely("review_id", str3);
            if (aVar != null && aVar.b != null) {
                str4 = aVar.b.getUrl();
            } else {
                str4 = com.pushsdk.a.d;
            }
            appendSafely.appendSafely("review_video_url", str4).impr().track();
        }
    }

    public void k(int i, PDDFragment pDDFragment, String str, String str2, String str3) {
        if (z(i) == 3 && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
            a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i);
            EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(pDDFragment).pageElSn(4149349).appendSafely("pgc_id", str).appendSafely("goods_id", str2).appendSafely("review_id", str3);
            String str4 = com.pushsdk.a.d;
            if (aVar != null && aVar.b != null) {
                str4 = aVar.b.getUrl();
            }
            appendSafely.appendSafely("review_video_url", str4).click().track();
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }
}
