package com.xunmeng.pinduoduo.review.a;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.photo_browser_effect_service.EffectView;
import com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService;
import com.xunmeng.pinduoduo.photo_browser_effect_service.a;
import com.xunmeng.pinduoduo.review.constants.ReviewPmmError;
import com.xunmeng.pinduoduo.review.entity.CommentPicture;
import com.xunmeng.pinduoduo.review.fragment.CommentBrowseFragment;
import com.xunmeng.pinduoduo.review.g.a;
import com.xunmeng.pinduoduo.review.video.widght.CommentBrowserVideoView;
import com.xunmeng.pinduoduo.review.video.widght.NormalSeekBar;
import com.xunmeng.pinduoduo.review.widget.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import uk.co.senab.photoview.PhotoView;
import uk.co.senab.photoview.d;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends PagerAdapter implements View.OnLongClickListener, com.xunmeng.pinduoduo.photo_browser_effect_service.c, a.InterfaceC0809a, d.InterfaceC0967d, d.f {
    private com.xunmeng.pinduoduo.review.video.a.a I;
    private IEffectViewService J;
    private Context L;
    private com.xunmeng.pinduoduo.av.b N;
    private Animation O;
    private NormalSeekBar P;
    private LoadingViewHolder Q;
    private com.xunmeng.pinduoduo.api_review.a.c R;
    private com.xunmeng.pinduoduo.review.widget.a S;
    private List<File> T;

    /* renamed from: a  reason: collision with root package name */
    public CommentBrowseFragment f19702a;
    public ViewPager b;
    public String c;
    public View f;
    public InterfaceC0803a g;
    public BaseLoadingListAdapter.OnLoadMoreListener h;
    public int i;
    public boolean j;
    private final LinkedList<FrameLayout> H = new LinkedList<>();
    private final int K = 5;
    private List<CommentPicture> M = new ArrayList();
    public boolean d = true;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.review.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0803a {
        void a();
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
        int U = U(i);
        if (U != 1) {
            if (U != 3) {
                if (U == 4 && (obj instanceof EffectView)) {
                    X().recycle((EffectView) obj);
                    return;
                }
                return;
            } else if (obj instanceof CommentBrowserVideoView) {
                ab().b((CommentBrowserVideoView) obj);
                return;
            } else {
                return;
            }
        }
        this.H.addLast((FrameLayout) obj);
    }

    private int U(int i) {
        CommentPicture commentPicture;
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.M);
        if (i < 0 || i >= u || (commentPicture = (CommentPicture) com.xunmeng.pinduoduo.aop_defensor.l.y(this.M, i)) == null) {
            return 1;
        }
        if (!TextUtils.isEmpty(q(i))) {
            return 4;
        }
        if (commentPicture.commentVideo != null) {
            if (!this.f19702a.h()) {
                return 3;
            }
            if (!com.xunmeng.pinduoduo.review.video.a.a() || !com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.api_review.review.a.a.a())) {
                return 1;
            }
            return 3;
        }
        return 1;
    }

    private Object V(ViewGroup viewGroup, final int i) {
        FrameLayout frameLayout;
        GlideUtils.Builder scale;
        int count;
        Logger.logD("Pdd.CommentBrowsePagerAdapter", "PagerAdapter : instantiateItemposition is " + String.valueOf(i) + "ChildCount is:" + viewGroup.getChildCount(), "0");
        if (com.xunmeng.pinduoduo.aop_defensor.l.w(this.H) > 0) {
            frameLayout = this.H.getFirst();
            this.H.removeFirst();
        } else {
            frameLayout = (FrameLayout) LayoutInflater.from(this.L).inflate(R.layout.pdd_res_0x7f0c043c, (ViewGroup) null);
        }
        final PhotoView photoView = (PhotoView) frameLayout.findViewById(R.id.pdd_res_0x7f090ae1);
        final ImageView imageView = (ImageView) frameLayout.findViewById(R.id.pdd_res_0x7f09094d);
        if (com.xunmeng.pinduoduo.review.c.a.v()) {
            viewGroup.addView(frameLayout);
        }
        if (i == this.i) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
        } else {
            if (this.O == null) {
                this.O = AnimationUtils.loadAnimation(this.L, R.anim.pdd_res_0x7f01002c);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            imageView.startAnimation(this.O);
        }
        com.xunmeng.pinduoduo.review.g.a aVar = new com.xunmeng.pinduoduo.review.g.a(photoView.getIPhotoViewImplementation());
        aVar.f19862a = new a.InterfaceC0807a() { // from class: com.xunmeng.pinduoduo.review.a.a.1
            @Override // com.xunmeng.pinduoduo.review.g.a.InterfaceC0807a
            public void a() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074CA", "0");
                a.this.f19702a.k();
            }
        };
        photoView.setOnViewTapListener(this);
        photoView.setOnPhotoTapListener(this);
        photoView.setOnLongClickListener(this);
        photoView.setOnDoubleTapListener(aVar);
        int i2 = 80;
        if (com.xunmeng.pinduoduo.review.c.a.g()) {
            scale = GlideUtils.with(this.L).load(ac(i)).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN);
        } else {
            scale = GlideUtils.with(this.L).load(ac(i)).isWebp(true).scale(80);
        }
        String q = com.xunmeng.pinduoduo.review.c.a.q();
        if (!TextUtils.isEmpty(q)) {
            try {
                i2 = Integer.parseInt(q);
            } catch (NumberFormatException unused) {
                Logger.logI("Pdd.CommentBrowsePagerAdapter", "NumberFormatException!! " + q, "0");
            }
        }
        scale.imageCDNParams(i2, GlideUtils.ImageCDNParams.FULL_SCREEN.getWidth()).transform(new com.xunmeng.android_ui.transforms.a(this.L, -1, false)).fade().listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.review.a.a.2
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                if (!a.this.j && a.this.b.getCurrentItem() == i && com.xunmeng.pinduoduo.util.x.c(a.this.f19702a)) {
                    a.this.j = true;
                    a.this.f19702a.l();
                }
                imageView.setTag(R.id.pdd_res_0x7f090280, true);
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
                Animation animation = imageView.getAnimation();
                if (animation != null) {
                    animation.cancel();
                    imageView.clearAnimation();
                }
                PhotoView photoView2 = photoView;
                photoView2.setTag(R.id.pdd_res_0x7f09161e, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(photoView2)));
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).build().into(photoView);
        if (!com.xunmeng.pinduoduo.review.c.a.v()) {
            viewGroup.addView(frameLayout);
        }
        if (this.d && this.h != null && ((count = getCount()) < 5 || (count - 1) - i < 5)) {
            Logger.logI("Pdd.CommentBrowsePagerAdapter", "load at " + i + " (picture " + count + ")", "0");
            this.h.onLoadMore();
        }
        return frameLayout;
    }

    private IEffectViewService X() {
        if (this.J == null) {
            this.J = com.xunmeng.pinduoduo.photo_browser_effect_service.b.a(EffectBiz.EVALUATION.BROWSE.VALUE);
        }
        return this.J;
    }

    private void Z(CommentBrowserVideoView commentBrowserVideoView) {
        NormalSeekBar normalSeekBar = this.P;
        if (normalSeekBar == null) {
            return;
        }
        normalSeekBar.setController(commentBrowserVideoView.getVideoController());
        normalSeekBar.c();
    }

    private CommentBrowserVideoView aa(Context context) {
        CommentBrowserVideoView commentBrowserVideoView = new CommentBrowserVideoView(context);
        commentBrowserVideoView.q(ab().a(context));
        commentBrowserVideoView.setMuteIconVisibility(8);
        return commentBrowserVideoView;
    }

    private com.xunmeng.pinduoduo.review.video.a.a ab() {
        if (this.I == null) {
            this.I = new com.xunmeng.pinduoduo.review.video.a.a();
        }
        return this.I;
    }

    private String ac(int i) {
        CommentPicture commentPicture;
        return (i < 0 || i >= getCount() || (commentPicture = (CommentPicture) com.xunmeng.pinduoduo.aop_defensor.l.y(this.M, i)) == null) ? com.pushsdk.a.d : commentPicture.picture;
    }

    private void ae() {
        InterfaceC0803a interfaceC0803a = this.g;
        if (interfaceC0803a != null) {
            interfaceC0803a.a();
        } else {
            this.f19702a.onBackPressed();
        }
    }

    private LoadingViewHolder af() {
        if (this.Q == null) {
            this.Q = new LoadingViewHolder();
        }
        return this.Q;
    }

    private List<File> ag() {
        if (this.T == null) {
            this.T = new LinkedList();
        }
        return this.T;
    }

    private com.xunmeng.pinduoduo.review.widget.a ah() {
        if (this.S == null) {
            this.S = com.xunmeng.pinduoduo.review.widget.a.b(this.L);
        }
        return this.S;
    }

    private void aj(String str) {
        Logger.logI("Pdd.CommentBrowsePagerAdapter", "saveImage: save image with url = " + str, "0");
        NewEventTrackerUtils.with(this.f19702a).pageElSn(343019).click().track();
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("http")) {
                as().a(new com.xunmeng.pinduoduo.common.d.a("IMAGE_TYPE", str), new Object[0]);
            } else {
                as().a(new com.xunmeng.pinduoduo.common.d.a("PHOTO_TYPE", str), new Object[0]);
            }
        }
    }

    private void an(String str, String str2) {
        Logger.logI("Pdd.CommentBrowsePagerAdapter", "saveEffect: save effect image with effect info = " + str + ", url = " + str2, "0");
        NewEventTrackerUtils.with(this.f19702a).pageElSn(343019).appendSafely("effect_info", str).click().track();
        t();
        X().saveEffect(ThreadBiz.Goods, str2, str, com.xunmeng.pinduoduo.review.utils.s.a("comment_list_browser_effect"), this);
    }

    private void ao() {
        int currentItem = this.b.getCurrentItem();
        if (!TextUtils.isEmpty(ac(currentItem))) {
            String ac = ac(currentItem);
            Logger.logI("Pdd.CommentBrowsePagerAdapter", "save effect failed, save imgUrl" + ac, "0");
            ap();
            aj(ac);
            return;
        }
        ar();
    }

    private void aq() {
        if (!com.xunmeng.pinduoduo.util.x.a(this.L)) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "CommentBrowsePagerAdapter#onSaveSucceed", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.h

            /* renamed from: a  reason: collision with root package name */
            private final a f19743a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19743a.B();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19743a = this;
            }
        });
    }

    private void ar() {
        if (!com.xunmeng.pinduoduo.util.x.a(this.L)) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "CommentBrowsePagerAdapter#onSaveFailed", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.i

            /* renamed from: a  reason: collision with root package name */
            private final a f19744a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19744a.A();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19744a = this;
            }
        });
    }

    private com.xunmeng.pinduoduo.av.b as() {
        if (this.N == null) {
            this.N = new com.xunmeng.pinduoduo.av.b(ThreadBiz.Goods);
        }
        return this.N;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(com.xunmeng.pinduoduo.review.widget.a aVar, boolean z) {
        if (com.xunmeng.pinduoduo.util.x.b(this.L)) {
            if (z) {
                EventTrackSafetyUtils.with(this.L).pageElSn(4020990).appendSafely("page_sn", "10014").impr().track();
                aVar.e(0);
                return;
            }
            aVar.e(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F() {
        com.xunmeng.pinduoduo.review.utils.s.e(this.T, a.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074D9", "0");
        this.f19702a.k();
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void al(String str) {
        com.xunmeng.pinduoduo.review.utils.e.a(ReviewPmmError.PMM_ERROR_COMMENT_SAVE_EFFECT_FAILED, str);
        if (com.xunmeng.pinduoduo.review.c.a.c()) {
            ao();
        } else {
            ar();
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.M);
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public void l(int i) {
        View findViewWithTag = this.b.findViewWithTag(Integer.valueOf(i));
        if (findViewWithTag instanceof EffectView) {
            String q = q(i);
            EffectView effectView = (EffectView) findViewWithTag;
            effectView.m();
            effectView.e(q);
            X().pauseExcept(effectView);
            EventTrackSafetyUtils.with(this.f19702a).pageElSn(6149572).appendSafely("effect_info", q).impr().track();
            return;
        }
        X().pauseAll();
    }

    public void m() {
        View view = this.f;
        if (view instanceof EffectView) {
            ((EffectView) view).j();
        }
    }

    public void n() {
        View view = this.f;
        if (view instanceof EffectView) {
            ((EffectView) view).f();
        }
    }

    public void o(boolean z) {
        View view = this.f;
        if (view instanceof CommentBrowserVideoView) {
            ((CommentBrowserVideoView) view).setMuteState(z);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (!com.xunmeng.pinduoduo.util.x.c(this.f19702a)) {
            return false;
        }
        ai();
        return false;
    }

    @Override // uk.co.senab.photoview.d.f
    public void onViewTap(View view, float f, float f2) {
        InterfaceC0803a interfaceC0803a = this.g;
        if (interfaceC0803a != null) {
            interfaceC0803a.a();
        } else {
            this.f19702a.g();
        }
    }

    public CommentPicture p(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.M)) {
            return (CommentPicture) com.xunmeng.pinduoduo.aop_defensor.l.y(this.M, i);
        }
        return null;
    }

    public void r() {
        com.xunmeng.pinduoduo.review.video.a.a aVar = this.I;
        if (aVar != null) {
            aVar.c();
        }
        IEffectViewService iEffectViewService = this.J;
        if (iEffectViewService != null) {
            iEffectViewService.release();
        }
        if (this.T != null) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CommentBrowsePagerAdapter#release", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.c

                /* renamed from: a  reason: collision with root package name */
                private final a f19739a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19739a.F();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19739a = this;
                }
            });
        }
    }

    public void s(List<CommentPicture> list, boolean z) {
        boolean z2;
        if (list == null) {
            return;
        }
        if (!z) {
            this.M.clear();
        }
        if (z && list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.d = z2;
        CollectionUtils.removeDuplicate(this.M, list);
        this.M.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        View view = (View) obj;
        View view2 = this.f;
        if (view != view2) {
            if (view2 instanceof CommentBrowserVideoView) {
                ((CommentBrowserVideoView) view2).x();
            }
            this.f = view;
        }
    }

    public void t() {
        Window window;
        Activity d = com.xunmeng.pinduoduo.util.x.d(this.L);
        if (d != null && (window = d.getWindow()) != null) {
            af().showLoading(window.getDecorView(), com.pushsdk.a.d, LoadingType.BLACK);
        }
    }

    com.xunmeng.pinduoduo.api_review.a.c v() {
        if (this.R == null) {
            this.R = new com.xunmeng.pinduoduo.api_review.a.c(false);
        }
        return this.R;
    }

    @Override // com.xunmeng.pinduoduo.review.widget.a.InterfaceC0809a
    public void w() {
        if (!com.xunmeng.pinduoduo.util.x.c(this.f19702a)) {
            return;
        }
        PermissionManager.CallBack callBack = new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.review.a.a.5
            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
            public void onSuccessCallBack() {
                a.this.w();
            }

            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
            public void onFailedCallBack() {
            }
        };
        com.xunmeng.pinduoduo.permission.scene_manager.c cVar = new com.xunmeng.pinduoduo.permission.scene_manager.c() { // from class: com.xunmeng.pinduoduo.review.a.a.6
            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                if (z) {
                    a.this.w();
                }
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        };
        if (com.xunmeng.pinduoduo.api_review.review.a.a.c()) {
            if (!com.xunmeng.pinduoduo.api_review.review.b.a.b("goods_review_save", cVar)) {
                return;
            }
        } else if (!PermissionManager.hasReadStoragePermission(this.L, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO") || !com.xunmeng.pinduoduo.api_review.review.b.a.a(this.L)) {
            PermissionManager.requestReadStoragePermission(callBack, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO");
            return;
        }
        int currentItem = this.b.getCurrentItem();
        String ac = ac(currentItem);
        String q = q(currentItem);
        if (!TextUtils.isEmpty(ac)) {
            if (!TextUtils.isEmpty(q)) {
                an(q, ac);
            } else {
                aj(ac);
            }
        }
        ah().dismiss();
    }

    @Override // com.xunmeng.pinduoduo.review.widget.a.InterfaceC0809a
    public void x() {
        int i;
        PhotoView photoView;
        if (!com.xunmeng.pinduoduo.util.x.c(this.f19702a)) {
            return;
        }
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.f19702a);
        if (this.f19702a.h()) {
            i = 4741668;
        } else {
            i = 4740391;
        }
        with.pageElSn(i).click().track();
        View view = this.f;
        if (view == null || (photoView = (PhotoView) view.findViewById(R.id.pdd_res_0x7f090ae1)) == null) {
            return;
        }
        Drawable drawable = photoView.getDrawable();
        if (drawable instanceof com.bumptech.glide.load.resource.bitmap.j) {
            com.xunmeng.pinduoduo.review.utils.r.d(this.f.getContext(), ((com.bumptech.glide.load.resource.bitmap.j) drawable).c(), this.c);
            ah().dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.review.widget.a.InterfaceC0809a
    public void y() {
        EventTrackSafetyUtils.with(this.L).pageElSn(4020990).appendSafely("page_sn", "10014").click().track();
        v().p();
    }

    public void z() {
        View findViewById;
        View view = this.f;
        if (view instanceof CommentBrowserVideoView) {
            return;
        }
        if (view instanceof EffectView) {
            ((EffectView) view).o();
        } else if (view == null || (findViewById = view.findViewById(R.id.pdd_res_0x7f09094d)) == null) {
        } else {
            if (findViewById.getTag(R.id.pdd_res_0x7f090280) instanceof Boolean) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
            if (this.O == null) {
                this.O = AnimationUtils.loadAnimation(this.f.getContext(), R.anim.pdd_res_0x7f01002c);
            }
            findViewById.startAnimation(this.O);
        }
    }

    public a(CommentBrowseFragment commentBrowseFragment, ViewPager viewPager, NormalSeekBar normalSeekBar) {
        this.f19702a = commentBrowseFragment;
        this.b = viewPager;
        this.L = commentBrowseFragment.getContext();
        this.P = normalSeekBar;
    }

    private Object W(ViewGroup viewGroup, final int i) {
        int count;
        String q = q(i);
        if (TextUtils.isEmpty(q)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Co", "0");
            return V(viewGroup, i);
        }
        EffectView acquire = X().acquire(this.L);
        if (acquire == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074CB", "0");
            return V(viewGroup, i);
        }
        final PhotoView backPhotoView = acquire.getBackPhotoView();
        if (backPhotoView == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074CC", "0");
            return V(viewGroup, i);
        }
        if (this.d && this.h != null && ((count = getCount()) < 5 || (count - 1) - i < 5)) {
            Logger.logI("Pdd.CommentBrowsePagerAdapter", "load at " + i + " (effect image " + count + ")", "0");
            this.h.onLoadMore();
        }
        viewGroup.addView(acquire);
        backPhotoView.setOnViewTapListener(this);
        backPhotoView.setOnPhotoTapListener(this);
        backPhotoView.setOnLongClickListener(this);
        com.xunmeng.pinduoduo.review.g.a aVar = new com.xunmeng.pinduoduo.review.g.a(backPhotoView.getIPhotoViewImplementation());
        aVar.f19862a = new a.InterfaceC0807a(this) { // from class: com.xunmeng.pinduoduo.review.a.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.review.g.a.InterfaceC0807a
            public void a() {
                this.b.G();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        backPhotoView.setOnDoubleTapListener(aVar);
        a.b bVar = new a.b() { // from class: com.xunmeng.pinduoduo.review.a.a.3
            @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.a.b, com.xunmeng.pinduoduo.photo_browser_effect_service.a.InterfaceC0779a
            public void d() {
                if (!a.this.j && a.this.b.getCurrentItem() == i) {
                    a.this.j = true;
                    a.this.f19702a.l();
                }
                PhotoView photoView = backPhotoView;
                photoView.setTag(R.id.pdd_res_0x7f09161e, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(photoView)));
            }
        };
        if (this.i == i) {
            this.i = -1;
            acquire.a(ac(i), false, bVar);
            acquire.e(q);
        } else {
            acquire.a(ac(i), true, bVar);
        }
        acquire.setTag(Integer.valueOf(i));
        return acquire;
    }

    private Object Y(ViewGroup viewGroup, int i) {
        int count;
        com.xunmeng.pinduoduo.api_review.entity.c ad = ad(i);
        if (ad == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074CV", "0");
            return V(viewGroup, i);
        }
        if (this.d && this.h != null && ((count = getCount()) < 5 || (count - 1) - i < 5)) {
            Logger.logI("Pdd.CommentBrowsePagerAdapter", "load at " + i + " (video " + count + ")", "0");
            this.h.onLoadMore();
        }
        final CommentBrowserVideoView aa = aa(this.L);
        viewGroup.addView(aa, -1, -1);
        aa.setVideoItem(aa.getVideoItem().h(ad));
        aa.setOnClickListener(new com.xunmeng.pinduoduo.review.g.c() { // from class: com.xunmeng.pinduoduo.review.a.a.4
            @Override // com.xunmeng.pinduoduo.review.g.c
            public void c(View view) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074CW", "0");
                aa.u();
            }

            @Override // com.xunmeng.pinduoduo.review.g.c
            public void d(View view) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074CX", "0");
                a.this.f19702a.k();
            }
        });
        aa.setTag(Integer.valueOf(i));
        aa.setMuteState(this.f19702a.j());
        if (this.i == i) {
            this.i = -1;
            Z(aa);
            aa.w(true);
        }
        if (!this.j && this.b.getCurrentItem() == i) {
            this.j = true;
            this.f19702a.l();
        }
        return aa;
    }

    private com.xunmeng.pinduoduo.api_review.entity.c ad(int i) {
        if (U(i) == 3) {
            return ((CommentPicture) com.xunmeng.pinduoduo.aop_defensor.l.y(this.M, i)).commentVideo;
        }
        return null;
    }

    private void ai() {
        com.xunmeng.pinduoduo.api_review.entity.d dVar;
        int i;
        Comment comment;
        final com.xunmeng.pinduoduo.review.widget.a ah = ah();
        com.xunmeng.pinduoduo.api_review.a.c v = v();
        CommentPicture p = p(this.b.getCurrentItem());
        if (p != null && (comment = p.comment) != null) {
            dVar = com.xunmeng.pinduoduo.api_review.entity.d.l(com.xunmeng.pinduoduo.review.utils.a.j(p), com.xunmeng.pinduoduo.review.utils.o.a(this.c, comment.review_id), 10058, true, comment.comment).m(comment.avatar, comment.name, comment.pddIndeedSpecA).o(this.c, comment.review_id);
        } else {
            dVar = null;
        }
        if (dVar == null) {
            ah.e(8);
        } else {
            v.o(this.L, new com.xunmeng.pinduoduo.api_review.a.b(this, ah) { // from class: com.xunmeng.pinduoduo.review.a.d
                private final a b;
                private final com.xunmeng.pinduoduo.review.widget.a c;

                @Override // com.xunmeng.pinduoduo.api_review.a.b
                public void a(boolean z) {
                    this.b.E(this.c, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = ah;
                }
            }, dVar);
        }
        ah.d(0);
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.f19702a);
        if (this.f19702a.h()) {
            i = 4741668;
        } else {
            i = 4740391;
        }
        with.pageElSn(i).click().track();
        ah.f19912a = this;
        ah.setOnDismissListener(new DialogInterface.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.review.a.e

            /* renamed from: a  reason: collision with root package name */
            private final a f19740a;

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                this.f19740a.D(dialogInterface);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19740a = this;
            }
        });
        ah.show();
    }

    private void ap() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "CommentBrowsePagerAdapter#postHideLoading", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.g

            /* renamed from: a  reason: collision with root package name */
            private final a f19742a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19742a.u();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19742a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A() {
        u();
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.x.d(this.L), (int) R.string.app_review_save_failed);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B() {
        u();
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.x.d(this.L), (int) R.string.app_review_save_succeed);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(File file) {
        if (com.xunmeng.pinduoduo.review.utils.s.d(file)) {
            aq();
            ag().add(file);
        } else if (com.xunmeng.pinduoduo.review.c.a.c()) {
            ao();
        } else {
            ar();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(DialogInterface dialogInterface) {
        v().u();
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void ak(final File file) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CommentBrowsePagerAdapter#onSaveEffectSucceed", new Runnable(this, file) { // from class: com.xunmeng.pinduoduo.review.a.f

            /* renamed from: a  reason: collision with root package name */
            private final a f19741a;
            private final File b;

            @Override // java.lang.Runnable
            public void run() {
                this.f19741a.C(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19741a = this;
                this.b = file;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.c
    public void am(String str, String str2) {
        ap();
        aj(str);
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        int U = U(i);
        if (U != 3) {
            if (U != 4) {
                return V(viewGroup, i);
            }
            return W(viewGroup, i);
        }
        return Y(viewGroup, i);
    }

    public boolean k(int i) {
        if (U(i) == 3) {
            return true;
        }
        return false;
    }

    public String q(int i) {
        Comment.PicturesEntity pictureEntity;
        CommentPicture p = p(i);
        if (p != null && (pictureEntity = p.getPictureEntity()) != null) {
            return pictureEntity.effectInfo;
        }
        return null;
    }

    public void u() {
        af().hideLoading();
    }

    @Override // uk.co.senab.photoview.d.InterfaceC0967d
    public void e(View view, float f, float f2) {
        ae();
    }
}
