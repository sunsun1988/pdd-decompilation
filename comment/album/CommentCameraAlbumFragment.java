package com.xunmeng.pinduoduo.comment.album;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.album.c;
import com.xunmeng.pinduoduo.comment.album.d;
import com.xunmeng.pinduoduo.comment.camera_video.t;
import com.xunmeng.pinduoduo.comment.j.l;
import com.xunmeng.pinduoduo.comment.model.CommentCameraPageParams;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.comment.model.c;
import com.xunmeng.pinduoduo.comment.model.f;
import com.xunmeng.pinduoduo.comment.ui.continuous.g;
import com.xunmeng.pinduoduo.comment.ui.widget.CommentIconSVGView;
import com.xunmeng.pinduoduo.comment.utils.f;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ad;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentCameraAlbumFragment extends PDDFragment implements View.OnClickListener, AlbumMediaLoadService.a, g.a {
    private View A;
    private FlexibleTextView B;
    private FlexibleTextView C;
    private PDDRecyclerView D;
    private PDDRecyclerView E;
    private boolean F;
    private com.xunmeng.pinduoduo.app_album_resource.entity.b G;
    private boolean H;
    private c J;
    private d K;
    private com.xunmeng.pinduoduo.comment.h.a L;
    private ObjectAnimator M;
    private ObjectAnimator N;
    private com.xunmeng.pinduoduo.comment.j.g O;
    private boolean S;
    private CommentAlbumParams T;
    private g V;
    private CommentCameraViewModel W;
    private l Y;
    private View t;
    private ViewGroup u;
    private CommentIconSVGView v;
    private TextView w;
    private TextView x;
    private TextView y;
    private View z;
    private final String r = "status";
    private final String s = "COMMENT_ALBUM_FIRST_CREATE";
    private int P = 0;
    private final LoadingViewHolder Q = new LoadingViewHolder();
    private List<BaseMedia> R = new CopyOnWriteArrayList();
    private boolean U = false;
    private boolean X = com.xunmeng.pinduoduo.comment.utils.a.l();
    private boolean Z = true;
    private final AlbumMediaLoadService I = (AlbumMediaLoadService) Router.build("album_media_load").getModuleService(AlbumMediaLoadService.class);

    @Override // com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService.a
    public void i(List<BaseMedia> list, List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list2, boolean z) {
        c cVar;
        this.H = true;
        this.Q.hideLoading();
        if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0) {
            this.x.setVisibility(8);
            this.v.setVisibility(0);
            this.K.d(list2, list);
            if (this.G == null) {
                this.G = this.K.e();
            }
            com.xunmeng.pinduoduo.app_album_resource.entity.b bVar = this.G;
            if (bVar != null && (cVar = this.J) != null) {
                cVar.j(bVar.d);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.w, this.G.f6926a);
                return;
            }
            return;
        }
        this.x.setVisibility(0);
        this.v.setVisibility(4);
    }

    private void ac() {
        this.K = new d(getContext(), new d.b() { // from class: com.xunmeng.pinduoduo.comment.album.CommentCameraAlbumFragment.3
            @Override // com.xunmeng.pinduoduo.comment.album.d.b
            public void b(com.xunmeng.pinduoduo.app_album_resource.entity.b bVar) {
                String str;
                StringBuilder sb = new StringBuilder();
                sb.append("onItemClick folder name:");
                if (bVar != null) {
                    str = bVar.f6926a;
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                Logger.logI("Comment.CommentCameraAlbumFragment", sb.toString(), "0");
                if (bVar != null && CommentCameraAlbumFragment.this.J != null) {
                    CommentCameraAlbumFragment.this.G = bVar;
                    CommentCameraAlbumFragment.this.J.i(bVar.d);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(CommentCameraAlbumFragment.this.w, bVar.f6926a);
                }
                CommentCameraAlbumFragment.this.b();
            }

            @Override // com.xunmeng.pinduoduo.comment.album.d.b
            public void c() {
                CommentCameraAlbumFragment.this.b();
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.E.setLayoutManager(linearLayoutManager);
        this.E.setAdapter(this.K);
        this.E.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.comment.album.CommentCameraAlbumFragment.4
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                super.getItemOffsets(rect, view, recyclerView, state);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                int dip2px = ScreenUtil.dip2px(0.5f);
                if (childAdapterPosition == 0) {
                    dip2px = 0;
                }
                rect.top = dip2px;
            }

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
                super.onDraw(canvas, recyclerView, state);
                int childCount = recyclerView.getChildCount();
                int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                int dip2px = ScreenUtil.dip2px(0.5f);
                Paint paint = new Paint();
                paint.setColor(452984831);
                for (int i = 0; i < childCount - 1; i++) {
                    View childAt = recyclerView.getChildAt(i);
                    canvas.drawRect(childAt.getPaddingLeft(), childAt.getBottom(), width, childAt.getBottom() + dip2px, paint);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ad */
    public void q(boolean z) {
        Logger.logI("Comment.CommentCameraAlbumFragment", "onPermissionResult permissionResult:" + z, "0");
        if (z) {
            aj();
            if (!this.H) {
                this.Q.showLoading(this.rootView);
            }
            l lVar = this.Y;
            if (lVar != null) {
                lVar.a(false);
                this.v.setVisibility(0);
                this.A.setClickable(true);
                return;
            }
            TextView textView = this.y;
            if (textView != null) {
                textView.setVisibility(8);
            }
            this.B.setVisibility(8);
            return;
        }
        l lVar2 = this.Y;
        if (lVar2 != null) {
            lVar2.a(true);
            this.v.setVisibility(8);
            this.A.setClickable(false);
        } else {
            TextView textView2 = this.y;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            this.B.setVisibility(0);
        }
        this.x.setVisibility(8);
        this.Q.hideLoading();
    }

    private void ae() {
        this.Q.showLoading(this.rootView);
        this.I.addListener(this);
        ab();
        ac();
    }

    private void ag(List<String> list) {
        c cVar = this.J;
        if (cVar != null) {
            cVar.l(list);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
            if (aVar != null) {
                aVar.d(true);
            }
            g gVar = this.V;
            if (gVar != null) {
                gVar.w();
            }
        } else {
            g gVar2 = this.V;
            if (gVar2 != null && gVar2.v() == 0) {
                this.V.i(true);
                com.xunmeng.pinduoduo.comment.h.a aVar2 = this.L;
                if (aVar2 != null) {
                    aVar2.d(false);
                }
                this.V.t();
                t.r(getContext());
            }
        }
        if (this.V != null) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                BaseMedia baseMedia = new BaseMedia();
                baseMedia.path((String) V.next());
                arrayList.add(baseMedia);
            }
            this.V.q(arrayList, list);
        }
    }

    private void ah() {
        if (this.M == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.u, "translationY", ScreenUtil.getDisplayHeight(getContext()) * (-1.0f), 0.0f);
            this.M = ofFloat;
            ofFloat.setDuration(300L);
            this.M.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.comment.album.CommentCameraAlbumFragment.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    CommentCameraAlbumFragment.this.u.setVisibility(0);
                    if (CommentCameraAlbumFragment.this.t != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(CommentCameraAlbumFragment.this.t, 0);
                    }
                    if (CommentCameraAlbumFragment.this.L != null) {
                        CommentCameraAlbumFragment.this.L.g(0);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }
            });
        }
        if (this.N == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.u, "translationY", 0.0f, ScreenUtil.getDisplayHeight(getContext()) * (-1.0f));
            this.N = ofFloat2;
            ofFloat2.setDuration(300L);
            this.N.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.comment.album.CommentCameraAlbumFragment.6
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    CommentCameraAlbumFragment.this.u.setVisibility(8);
                    if (CommentCameraAlbumFragment.this.t != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(CommentCameraAlbumFragment.this.t, 8);
                    }
                    if (CommentCameraAlbumFragment.this.L != null) {
                        CommentCameraAlbumFragment.this.L.g(8);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
    }

    private void ai(Intent intent) {
        String f = j.f(intent, "path");
        long c = j.c(intent, Consts.DURATION, 0L);
        Logger.logI("Comment.CommentCameraAlbumFragment", "onClipResult.from clip activity:" + f, "0");
        com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
        if (aVar != null) {
            aVar.c(f, GalerieService.APPID_C, String.valueOf(c));
        }
    }

    private void aj() {
        if (this.S) {
            return;
        }
        int k = this.W.b().k();
        this.P = k;
        if (k != 1) {
            if (k != 2) {
                this.I.load(3);
            } else {
                this.I.load(2);
            }
        } else {
            this.I.load(0);
        }
        this.S = true;
    }

    private void ak() {
        c cVar;
        if (this.V != null) {
            this.R.clear();
            this.R.addAll(this.V.z());
        }
        if (this.V != null && !this.R.isEmpty() && (cVar = this.J) != null) {
            Iterator<c.a> it = cVar.g().iterator();
            while (it.hasNext()) {
                c.a next = it.next();
                this.J.k(0);
                if (next != null && next.f13408a != null) {
                    this.V.u(next.f13408a.path);
                }
            }
            if (this.V.v() == 0) {
                com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
                if (aVar != null) {
                    aVar.d(true);
                }
                this.V.w();
            }
        }
    }

    public void a(boolean z) {
        if (this.O == null) {
            this.O = new com.xunmeng.pinduoduo.comment.j.g();
        }
        if (this.O.d) {
            return;
        }
        if (z) {
            CommentCameraPageParams e = this.W.b().e();
            if (!TextUtils.isEmpty(e.albumTipsText) && !TextUtils.isEmpty(e.albumTipsIconUrl)) {
                this.O.f(this.rootView, e.albumTipsText, e.albumTipsIconUrl, null);
                return;
            }
            return;
        }
        c.d c = this.W.b().f().c();
        if (c != null) {
            this.O.g(this.rootView, c);
        } else {
            c.a a2 = this.W.b().f().a();
            if (!TextUtils.isEmpty(a2.f13660a) && !TextUtils.isEmpty(a2.b)) {
                this.O.f(this.rootView, a2.f13660a, a2.b, a2.c);
            }
        }
        t.A(getContext(), 7841668, this.W.b().f().b());
    }

    public void b() {
        if (this.v.getVisibility() != 0) {
            return;
        }
        this.F = !this.F;
        ah();
        if (this.F) {
            ObjectAnimator objectAnimator = this.M;
            if (objectAnimator != null) {
                objectAnimator.start();
            } else {
                this.u.setVisibility(0);
            }
            this.v.edit().b("E68C").g();
            return;
        }
        ObjectAnimator objectAnimator2 = this.N;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        } else {
            this.u.setVisibility(8);
        }
        this.v.edit().b("E68B").g();
    }

    public ArrayList<String> d() {
        List<BaseMedia> z;
        g gVar = this.V;
        if (gVar == null) {
            z = new ArrayList<>();
        } else {
            z = gVar.z();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(z);
        while (V.hasNext()) {
            BaseMedia baseMedia = (BaseMedia) V.next();
            if (baseMedia != null && !baseMedia.isVideo) {
                if (baseMedia instanceof f) {
                    arrayList.add(((f) baseMedia).b());
                } else {
                    arrayList.add(baseMedia.path);
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.comment.ui.continuous.g.a
    public void e(int i, List<BaseMedia> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738a", "0");
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738b", "0");
        t.g(this);
        Uri build = new Uri.Builder().path("pdd_comment_camera_album_browser.html").build();
        PhotoBrowserConfig photoBrowserConfig = new PhotoBrowserConfig();
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            BaseMedia baseMedia = (BaseMedia) V.next();
            if (baseMedia != null && !TextUtils.isEmpty(baseMedia.path)) {
                PhotoBrowserItemConfig photoBrowserItemConfig = new PhotoBrowserItemConfig();
                photoBrowserItemConfig.setImgUrl(baseMedia.path);
                arrayList.add(photoBrowserItemConfig);
            }
        }
        photoBrowserConfig.setDataList(arrayList);
        photoBrowserConfig.setEnablePagerLoop(false);
        photoBrowserConfig.setDefaultDataIndex(i);
        bundle.putParcelable("photo_browser_config", photoBrowserConfig);
        bundle.putBoolean("only_read", true);
        RouterService.getInstance().builder(getContext(), build.toString()).x(101, this).A(bundle).r();
    }

    @Override // com.xunmeng.pinduoduo.comment.ui.continuous.g.a
    public void f(int i, List<BaseMedia> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738C", "0");
        BaseMedia baseMedia = (BaseMedia) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
        if (baseMedia == null) {
            return;
        }
        c cVar = this.J;
        if (cVar != null) {
            cVar.k(i);
        }
        t.q(this);
        g gVar = this.V;
        if (gVar == null) {
            return;
        }
        gVar.u(baseMedia.path);
        if (this.V.v() == 0) {
            com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
            if (aVar != null) {
                aVar.d(true);
            }
            this.V.w();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.ui.continuous.g.a
    public void g() {
        ArrayList<String> A;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738D", "0");
        ITracker.event().with(getActivity()).pageElSn(3766273).click().track();
        com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
        if (aVar != null) {
            g gVar = this.V;
            if (gVar == null) {
                A = new ArrayList<>();
            } else {
                A = gVar.A();
            }
            aVar.b(A);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (intent == null) {
            return;
        }
        if (i == 101 && i2 == -1) {
            List<String> fromJson2List = JSONFormatUtils.fromJson2List(j.f(intent, "select_result"), String.class);
            Logger.logI("Comment.CommentCameraAlbumFragment", "onActivityResult.REQUEST_CODE_COMMENT_CAMERA_ALBUM:" + fromJson2List.toString(), "0");
            ag(fromJson2List);
            if (this.L != null && com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) > 0) {
                this.L.b(fromJson2List);
            }
        } else if (i == 18) {
            ai(intent);
        } else if (i == 19) {
            String f = j.f(intent, "video_edit_path");
            boolean a2 = j.a(intent, "has_edit", false);
            String f2 = j.f(intent, "video_edit_original_path");
            Logger.logI("Comment.CommentCameraAlbumFragment", "onActivityResult.from preview edit video fragment:" + f, "0");
            long b = (long) j.b(intent, "video_edit_duration", 0);
            String f3 = j.f(intent, "video_edit_music_id");
            WorksTrackData worksTrackData = (WorksTrackData) JSONFormatUtils.fromJson(j.f(intent, "video_edit_track_data"), WorksTrackData.class);
            if (!TextUtils.isEmpty(f2) && !TextUtils.isEmpty(f) && worksTrackData != null) {
                com.xunmeng.pinduoduo.comment.ui.a.b bVar = new com.xunmeng.pinduoduo.comment.ui.a.b();
                bVar.path(f).isVideo(true).isChecked(true).isSelectable(true).isSnapshot(a2);
                bVar.f(b);
                bVar.d(f3);
                bVar.b(worksTrackData);
                c cVar = this.J;
                if (cVar != null) {
                    cVar.h(bVar, f2);
                }
                g gVar = this.V;
                if (gVar == null) {
                    return;
                }
                gVar.p(bVar, f2);
                if (this.V.v() <= 0) {
                    com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
                    if (aVar != null) {
                        aVar.d(true);
                    }
                    this.V.w();
                    return;
                }
                this.V.i(true);
                com.xunmeng.pinduoduo.comment.h.a aVar2 = this.L;
                if (aVar2 != null) {
                    aVar2.d(false);
                }
                this.V.t();
                t.r(getContext());
            }
        } else if (i == 20) {
            String f4 = j.f(intent, "image_edit_list");
            String f5 = j.f(intent, "origin_path_list");
            Logger.logI("Comment.CommentCameraAlbumFragment", "onActivityResult.from preview edit image activity:" + f4, "0");
            String f6 = j.f(intent, "image_beautify_ability");
            String f7 = j.f(intent, "works_track_list");
            List fromJson2List2 = JSONFormatUtils.fromJson2List(f4, String.class);
            List<String> fromJson2List3 = JSONFormatUtils.fromJson2List(f5, String.class);
            List fromJson2List4 = JSONFormatUtils.fromJson2List(f6, Boolean.class);
            List fromJson2List5 = JSONFormatUtils.fromJson2List(f7, WorksTrackData.class);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List2) == com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List3) && com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List2) == com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List4) && com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List2) == com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List5)) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List3); i3++) {
                    f fVar = new f();
                    fVar.isChecked(true);
                    fVar.isVideo(false);
                    fVar.isSnapshot(!p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List4, i3)));
                    fVar.c((String) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List3, i3));
                    fVar.path((String) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List2, i3));
                    fVar.a(p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List4, i3)));
                    fVar.d((WorksTrackData) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List5, i3));
                    arrayList.add(fVar);
                }
                c cVar2 = this.J;
                if (cVar2 != null) {
                    cVar2.f(arrayList, fromJson2List3);
                }
                g gVar2 = this.V;
                if (gVar2 == null) {
                    return;
                }
                gVar2.q(arrayList, fromJson2List3);
                if (this.V.v() <= 0) {
                    com.xunmeng.pinduoduo.comment.h.a aVar3 = this.L;
                    if (aVar3 != null) {
                        aVar3.d(true);
                    }
                    this.V.w();
                    return;
                }
                this.V.i(true);
                com.xunmeng.pinduoduo.comment.h.a aVar4 = this.L;
                if (aVar4 != null) {
                    aVar4.d(false);
                }
                this.V.t();
                t.r(getContext());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        this.I.removeListener(this);
        super.onDestroyView();
    }

    private void aa(View view) {
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f090153);
        this.D = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f090168);
        this.E = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f090154);
        this.u = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090151);
        this.x = (TextView) view.findViewById(R.id.pdd_res_0x7f0910d9);
        this.t = view.findViewById(R.id.pdd_res_0x7f090152);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f0910d6);
        this.B = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f090812);
        this.z = view.findViewById(R.id.pdd_res_0x7f0913f6);
        this.C = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f090399);
        this.A = view.findViewById(R.id.pdd_res_0x7f09014f);
        TextView textView = this.y;
        if (textView != null) {
            textView.setVisibility(8);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.z, 8);
        this.B.setVisibility(8);
        this.x.setVisibility(8);
        this.u.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.t, 8);
        view.findViewById(R.id.pdd_res_0x7f090158).setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.C.setOnClickListener(this);
        if (this.X) {
            this.Y = new l(view);
            view.setBackgroundColor(-16777216);
            view.findViewById(R.id.pdd_res_0x7f090164).setBackgroundColor(-16777216);
        }
        g l = g.b.i().k(this.W.b().e().selectCount).j(true).h(this).l((ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090477));
        this.V = l;
        l.n(-16777216);
        CommentIconSVGView commentIconSVGView = (CommentIconSVGView) view.findViewById(R.id.pdd_res_0x7f090150);
        this.v = commentIconSVGView;
        commentIconSVGView.setVisibility(0);
        this.v.edit().b("E68B").g();
    }

    private void ab() {
        int displayWidth = ScreenUtil.getDisplayWidth(getActivity());
        this.D.setItemViewCacheSize(20);
        CommentAlbumParams commentAlbumParams = this.T;
        if (commentAlbumParams == null) {
            return;
        }
        this.J = new c(this, displayWidth, commentAlbumParams.maxSelectCount, new c.InterfaceC0577c() { // from class: com.xunmeng.pinduoduo.comment.album.CommentCameraAlbumFragment.1
            @Override // com.xunmeng.pinduoduo.comment.album.c.InterfaceC0577c
            public void b(BaseMedia baseMedia) {
                Logger.logI("Comment.CommentCameraAlbumFragment", "initMediaRv.onMediaItemAdd:" + baseMedia.path, "0");
                if (CommentCameraAlbumFragment.this.V != null && CommentCameraAlbumFragment.this.V.v() == 0) {
                    CommentCameraAlbumFragment.this.V.i(true);
                    if (CommentCameraAlbumFragment.this.L != null) {
                        CommentCameraAlbumFragment.this.L.d(false);
                    }
                    CommentCameraAlbumFragment.this.V.t();
                    t.r(CommentCameraAlbumFragment.this.getContext());
                }
                if (CommentCameraAlbumFragment.this.V != null) {
                    CommentCameraAlbumFragment.this.V.j(baseMedia);
                }
            }

            @Override // com.xunmeng.pinduoduo.comment.album.c.InterfaceC0577c
            public void c(BaseMedia baseMedia) {
                Logger.logI("Comment.CommentCameraAlbumFragment", "initMediaRv.onMediaItemRemove:" + baseMedia.path, "0");
                if (CommentCameraAlbumFragment.this.V == null) {
                    return;
                }
                CommentCameraAlbumFragment.this.V.u(baseMedia.path);
                if (CommentCameraAlbumFragment.this.V.v() == 0) {
                    CommentCameraAlbumFragment.this.V.w();
                    if (CommentCameraAlbumFragment.this.L != null) {
                        CommentCameraAlbumFragment.this.L.d(true);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.comment.album.c.InterfaceC0577c
            public void d(BaseMedia baseMedia) {
                Logger.logI("Comment.CommentCameraAlbumFragment", "initMediaRv.onPicPreview:" + baseMedia.path, "0");
                if (CommentCameraAlbumFragment.this.L != null) {
                    CommentCameraAlbumFragment.this.L.f(8);
                }
                if (CommentCameraAlbumFragment.this.J != null) {
                    CommentCameraAlbumFragment.this.J.n(baseMedia.path, true);
                }
            }

            @Override // com.xunmeng.pinduoduo.comment.album.c.InterfaceC0577c
            public void e(String str, long j, boolean z, boolean z2) {
                if (CommentCameraAlbumFragment.this.L != null) {
                    CommentCameraAlbumFragment.this.L.f(8);
                }
                CommentCameraAlbumFragment.this.af(str, j, z, z2);
            }
        });
        this.D.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.D.setAdapter(this.J);
        this.D.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.comment.album.CommentCameraAlbumFragment.2
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i;
                super.getItemOffsets(rect, view, recyclerView, state);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                int dip2px = ScreenUtil.dip2px(1.0f);
                rect.bottom = dip2px;
                int i2 = childAdapterPosition % 3;
                if (i2 == 2) {
                    i = 0;
                } else {
                    i = dip2px;
                }
                rect.right = i;
                if (i2 == 0) {
                    dip2px = 0;
                }
                rect.left = dip2px;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void af(String str, long j, boolean z, boolean z2) {
        FragmentActivity activity = getActivity();
        if (!com.xunmeng.pinduoduo.util.a.d(activity) && this.T != null) {
            if (TextUtils.isEmpty(str)) {
                ActivityToastUtil.showActivityToast(activity, ImString.getString((int) R.string.app_comment_camera_album_video_enable));
                return;
            }
            if (this.T.videoSelectMaxSeconds <= 0) {
                this.T.videoSelectMaxSeconds = 180;
            }
            if (this.T.videoMinSeconds <= 0) {
                this.T.videoMinSeconds = 1;
            }
            long j2 = this.T.videoSelectMaxSeconds * 1000;
            if (j > this.T.videoMinSeconds * 1000 && !ad.b(j2, j)) {
                long j3 = this.T.videoMaxSeconds * 1000;
                if (j3 > 0 && ad.b(j3, j)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("video_path", str);
                    bundle.putString("video_edit_data", this.T.videoEditData);
                    bundle.putString("track_biz_map", this.T.trackBizMap);
                    bundle.putBoolean("finish_set_result", true);
                    Router.build("VideoClipActivity").with(bundle).requestCode(18).go(this);
                    return;
                }
                com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
                if (aVar != null) {
                    aVar.c(str, GalerieService.APPID_C, String.valueOf(j));
                    return;
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737m\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(this.T.videoSelectMaxSeconds));
            if (this.T.videoSelectMaxSeconds % 60 == 0) {
                ActivityToastUtil.showActivityToast(activity, ImString.getString(R.string.app_comment_camera_album_video_timeout, Integer.valueOf(this.T.videoMinSeconds), Integer.valueOf(this.T.videoSelectMaxSeconds / 60)));
            } else {
                ActivityToastUtil.showActivityToast(activity, ImString.getString(R.string.app_comment_camera_album_video_timeout_less_than_a_minute, Integer.valueOf(this.T.videoSelectMaxSeconds)));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c018e, viewGroup, false);
        aa(this.rootView);
        ae();
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.W = CommentCameraViewModel.a(getActivity());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        ArrayList<String> A;
        SelectVideoEntity B;
        super.onBackPressed();
        Logger.logI("Comment.CommentCameraAlbumFragment", "onBackPressed.inBeautyProcess = " + this.U, "0");
        if (this.U) {
            this.Q.hideLoading();
            this.U = false;
            return false;
        }
        com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
        if (aVar != null) {
            ArrayList<String> d = d();
            g gVar = this.V;
            if (gVar == null) {
                A = new ArrayList<>();
            } else {
                A = gVar.A();
            }
            g gVar2 = this.V;
            if (gVar2 == null) {
                B = null;
            } else {
                B = gVar2.B();
            }
            aVar.e(3, d, A, B);
            ak();
            return false;
        }
        ak();
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        super.onBecomeVisible(z, visibleType);
        FragmentActivity activity = getActivity();
        Logger.logI("Comment.CommentCameraAlbumFragment", "onBecomeVisible visibleType:" + visibleType + ", mFirstCreate:" + this.Z + ", activity:" + activity, "0");
        if (z) {
            if ((this.Y != null && visibleType == VisibleType.onHiddenChange) || ((this.Y != null && visibleType == VisibleType.onResumeChange && this.Z) || (visibleType == VisibleType.onResumeChange && this.Z))) {
                com.xunmeng.pinduoduo.comment.utils.f.e(activity, new f.a(this) { // from class: com.xunmeng.pinduoduo.comment.album.a
                    private final CommentCameraAlbumFragment b;

                    @Override // com.xunmeng.pinduoduo.comment.utils.f.a
                    public void a(boolean z2) {
                        this.b.q(z2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            } else if (this.Y != null && visibleType == VisibleType.onResumeChange && !this.Z) {
                boolean z2 = true;
                q((x.a(activity) && com.xunmeng.pinduoduo.comment_base.c.b.c(activity, 1)) ? false : false);
            }
        }
        this.Z = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        ArrayList<String> A;
        SelectVideoEntity B;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090158) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737y", "0");
            if (this.U) {
                this.Q.hideLoading();
                this.U = false;
            }
            ak();
            this.W.g().b(ITracker.event().with(this).pageElSn(3766957).click(), 2);
            com.xunmeng.pinduoduo.comment.h.a aVar = this.L;
            if (aVar != null) {
                ArrayList<String> d = d();
                g gVar = this.V;
                if (gVar == null) {
                    A = new ArrayList<>();
                } else {
                    A = gVar.A();
                }
                g gVar2 = this.V;
                if (gVar2 == null) {
                    B = null;
                } else {
                    B = gVar2.B();
                }
                aVar.e(1, d, A, B);
            }
        } else if (id != R.id.pdd_res_0x7f09014f && id != R.id.pdd_res_0x7f090152) {
            if (id == R.id.pdd_res_0x7f090812) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007381", "0");
                com.xunmeng.pinduoduo.comment.utils.f.e(getActivity(), new f.a(this) { // from class: com.xunmeng.pinduoduo.comment.album.b
                    private final CommentCameraAlbumFragment b;

                    @Override // com.xunmeng.pinduoduo.comment.utils.f.a
                    public void a(boolean z) {
                        this.b.q(z);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            } else if (id == R.id.pdd_res_0x7f090399) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007382", "0");
                PermissionManager.goPermissionSettings(getContext());
                t.x(getContext(), 2);
            }
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("onClick.comment ");
            if (id == R.id.pdd_res_0x7f09014f) {
                str = "album catagory";
            } else {
                str = "album category mask";
            }
            sb.append(str);
            Logger.logI("Comment.CommentCameraAlbumFragment", sb.toString(), "0");
            b();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.T = (CommentAlbumParams) arguments.getSerializable("album_params");
        }
        if (this.T == null) {
            this.T = new CommentAlbumParams();
        }
        if (bundle != null) {
            boolean z = bundle.getBoolean("status");
            this.Z = bundle.getBoolean("COMMENT_ALBUM_FIRST_CREATE");
            if (z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000736Z", "0");
                com.xunmeng.pinduoduo.comment_base.a.k();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (this.Y == null) {
            boolean z = true;
            q((x.a(activity) && com.xunmeng.pinduoduo.comment_base.c.b.c(activity, 1)) ? false : false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("status", true);
        bundle.putBoolean("COMMENT_ALBUM_FIRST_CREATE", this.Z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a(!TextUtils.isEmpty(this.W.b().e().scene));
    }

    public void c(com.xunmeng.pinduoduo.comment.h.a aVar) {
        this.L = aVar;
    }
}
