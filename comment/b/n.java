package com.xunmeng.pinduoduo.comment.b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.a.a;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.b.n;
import com.xunmeng.pinduoduo.comment.entity.CommentBaseMessage;
import com.xunmeng.pinduoduo.comment.entity.CommentCacheData;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity;
import com.xunmeng.pinduoduo.upload_base.entity.Size;
import com.xunmeng.pinduoduo.upload_base.entity.UploadMessage;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n implements com.xunmeng.pinduoduo.comment.interfaces.e, com.xunmeng.pinduoduo.upload_base.interfaces.b {
    private android.support.v7.widget.a.a A;
    private final Context B;
    private com.xunmeng.pinduoduo.comment.c.d D;

    /* renamed from: a  reason: collision with root package name */
    public PDDRecyclerView f13441a;
    public com.xunmeng.pinduoduo.comment.a.f b;
    private final com.xunmeng.pinduoduo.comment.interfaces.a z;
    private int C = 4;
    private boolean E = true;
    private boolean F = true;
    private final a.AbstractC0051a G = new AnonymousClass1();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.b.n$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends a.AbstractC0051a {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void C() {
            if (n.this.b != null) {
                n.this.b.notifyDataSetChanged();
            }
        }

        @Override // android.support.v7.widget.a.a.AbstractC0051a
        public int d(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            int i;
            if (viewHolder instanceof j) {
                i = 15;
            } else {
                i = 0;
            }
            return b(i, 0);
        }

        @Override // android.support.v7.widget.a.a.AbstractC0051a
        public boolean i(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            if (n.this.b != null) {
                n.this.b.y(viewHolder, viewHolder2);
                return true;
            }
            return true;
        }

        @Override // android.support.v7.widget.a.a.AbstractC0051a
        public void r(RecyclerView.ViewHolder viewHolder, int i) {
            Logger.logI("CommentPhotoPickHolder", "onSwiped i:" + i, "0");
        }

        @Override // android.support.v7.widget.a.a.AbstractC0051a
        public void s(RecyclerView.ViewHolder viewHolder, int i) {
            Logger.logI("CommentPhotoPickHolder", "onSelectedChanged actionState:" + i, "0");
            if (i == 2 && (viewHolder instanceof j)) {
                viewHolder.itemView.setAlpha(0.9f);
                viewHolder.itemView.setScaleX(1.1f);
                viewHolder.itemView.setScaleY(1.1f);
                j jVar = (j) viewHolder;
                if (jVar.d != null) {
                    jVar.d.setVisibility(8);
                }
                if (n.this.b != null) {
                    n.this.b.j();
                }
            } else if (i == 0) {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Comment, "CommentPhotoPickHolder#onSelectedChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.b.r

                    /* renamed from: a  reason: collision with root package name */
                    private final n.AnonymousClass1 f13446a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f13446a.C();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13446a = this;
                    }
                }, 200L);
            }
            super.s(viewHolder, i);
        }

        @Override // android.support.v7.widget.a.a.AbstractC0051a
        public void w(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            super.w(recyclerView, viewHolder);
            if (Build.VERSION.SDK_INT >= 21) {
                recyclerView.setTranslationZ(0.0f);
            }
        }

        @Override // android.support.v7.widget.a.a.AbstractC0051a
        public boolean j() {
            return false;
        }
    }

    public void d(int i, boolean z, boolean z2, List<String> list, List<String> list2, SelectVideoEntity selectVideoEntity, CommentCacheData commentCacheData, Pair<Integer, Integer> pair, boolean z3, boolean z4, boolean z5) {
        List<String> list3;
        List<String> list4;
        List<CommentBaseMessage> list5;
        this.E = z;
        this.F = z2;
        this.b = new com.xunmeng.pinduoduo.comment.a.f(this.B, i, this.z, LayoutInflater.from(this.B), pair, z4, z5, this, this);
        this.C = i;
        PDDRecyclerView pDDRecyclerView = this.f13441a;
        if (pDDRecyclerView != null) {
            if (i == 4) {
                pDDRecyclerView.setVisibility(8);
            }
            this.f13441a.setAdapter(this.b);
        }
        android.support.v7.widget.a.a aVar = new android.support.v7.widget.a.a(this.G);
        this.A = aVar;
        aVar.q(this.f13441a);
        CommentBaseMessage commentBaseMessage = null;
        if (z3 && commentCacheData != null) {
            if (this.E) {
                list5 = commentCacheData.getImageInfo();
            } else {
                list5 = null;
            }
            if (this.F) {
                commentBaseMessage = commentCacheData.videoInfo;
            }
            i(list5, commentBaseMessage);
            return;
        }
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        boolean z6 = this.E;
        if (z6) {
            list3 = list;
        } else {
            list3 = null;
        }
        if (z6) {
            list4 = list2;
        } else {
            list4 = null;
        }
        fVar.u(list3, list4, this.F ? selectVideoEntity : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(int i, UploadMessage uploadMessage) {
        if (i != 2) {
            if (i != 4) {
                if (i == 5) {
                    this.b.w(uploadMessage);
                    ActivityToastUtil.showActivityToast((Activity) this.B, ImString.get(R.string.app_comment_upload_failed_network));
                }
            } else {
                this.b.w(uploadMessage);
                ActivityToastUtil.showActivityToast((Activity) this.B, ImString.get(R.string.app_comment_upload_failed_image_size_large));
            }
        } else {
            this.b.w(uploadMessage);
            ActivityToastUtil.showActivityToast((Activity) this.B, ImString.get(R.string.app_comment_upload_failed));
        }
        c();
    }

    private int H(int i) {
        if (i <= 1000) {
            i = 1000;
        }
        return i / 1000;
    }

    private static CommentBaseMessage I(UploadMessage uploadMessage) {
        CommentBaseMessage commentBaseMessage = new CommentBaseMessage();
        commentBaseMessage.setCoverImageHeight(uploadMessage.getCoverImageHeight());
        commentBaseMessage.setCoverImageWidth(uploadMessage.getCoverImageWidth());
        commentBaseMessage.setContent(uploadMessage.getContent());
        commentBaseMessage.setUrl(uploadMessage.getUrl());
        commentBaseMessage.setSize(uploadMessage.getSize());
        commentBaseMessage.setBucket(uploadMessage.getBucket());
        commentBaseMessage.setImageId(uploadMessage.getImageId());
        commentBaseMessage.setStatus(uploadMessage.getStatus());
        commentBaseMessage.setVideoTime(uploadMessage.getVideoTime());
        commentBaseMessage.setDuration(uploadMessage.getDuration());
        commentBaseMessage.setVideoSize(uploadMessage.getVideoSize());
        commentBaseMessage.setCoverUrl(uploadMessage.getCoverUrl());
        commentBaseMessage.setCoverLocalPath(uploadMessage.getCoverLocalPath());
        commentBaseMessage.setMusicId(uploadMessage.getMusicId());
        return commentBaseMessage;
    }

    @Override // com.xunmeng.pinduoduo.upload_base.interfaces.b
    public void an(com.xunmeng.pinduoduo.upload_base.entity.a aVar, final int i) {
        if (this.b != null && !com.xunmeng.pinduoduo.util.a.c(this.B) && (aVar instanceof UploadMessage)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737K\u0005\u0007%s\u0005\u0007%d", "0", aVar.getContent(), Integer.valueOf(i));
            final UploadMessage uploadMessage = (UploadMessage) aVar;
            ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "CommentPhotoPickHolder#onSendStatus#failed", new Runnable(this, i, uploadMessage) { // from class: com.xunmeng.pinduoduo.comment.b.p

                /* renamed from: a  reason: collision with root package name */
                private final n f13444a;
                private final int b;
                private final UploadMessage c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13444a.x(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13444a = this;
                    this.b = i;
                    this.c = uploadMessage;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.upload_base.interfaces.b
    public void ao(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        if (this.b != null && !com.xunmeng.pinduoduo.util.a.c(this.B) && (aVar instanceof UploadMessage)) {
            Logger.logI("CommentPhotoPickHolder", "onSendStatus.upload photo end:" + aVar.getContent(), "0");
            ((UploadMessage) aVar).setStatus(1);
            ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "CommentPhotoPickHolder#onSendStatus#success", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.b.q

                /* renamed from: a  reason: collision with root package name */
                private final n f13445a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13445a.w();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13445a = this;
                }
            });
        }
    }

    public void c() {
        if (this.b != null && this.C != 4) {
            int t = t();
            if (t == 0) {
                return;
            }
            PDDRecyclerView pDDRecyclerView = this.f13441a;
            if (pDDRecyclerView != null) {
                pDDRecyclerView.setVisibility(0);
            }
            Logger.logI("CommentPhotoPickHolder", "updatePioneerEntrance.media count:" + t, "0");
            return;
        }
        PDDRecyclerView pDDRecyclerView2 = this.f13441a;
        if (pDDRecyclerView2 != null) {
            pDDRecyclerView2.setVisibility(8);
        }
    }

    public void e(int i) {
        PDDRecyclerView pDDRecyclerView;
        if (i >= 0 && (pDDRecyclerView = this.f13441a) != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) pDDRecyclerView.getLayoutParams();
            layoutParams.topMargin = i;
            this.f13441a.setLayoutParams(layoutParams);
        }
    }

    public void f(List<String> list, List<String> list2, SelectVideoEntity selectVideoEntity) {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return;
        }
        fVar.u(list, list2, selectVideoEntity);
    }

    public void g(SelectVideoEntity selectVideoEntity) {
        if (this.b == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.comment.f.a.K()) {
            this.b.r(selectVideoEntity);
        } else {
            this.b.s(selectVideoEntity);
        }
    }

    public void h(List<String> list, List<String> list2) {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return;
        }
        fVar.p(list, list2);
    }

    public void i(List<CommentBaseMessage> list, CommentBaseMessage commentBaseMessage) {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return;
        }
        if (!this.E) {
            list = null;
        }
        if (!this.F) {
            commentBaseMessage = null;
        }
        fVar.v(list, commentBaseMessage);
        c();
    }

    public boolean j() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.n()) <= 0 && this.b.o() == null) {
            return false;
        }
        return true;
    }

    public List<CommentBaseMessage> k() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return new ArrayList();
        }
        List<UploadMessage> n = fVar.n();
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(n);
        while (V.hasNext()) {
            arrayList.add(I((UploadMessage) V.next()));
        }
        return arrayList;
    }

    public CommentBaseMessage l() {
        UploadMessage o;
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null || (o = fVar.o()) == null) {
            return null;
        }
        return I(o);
    }

    public boolean m() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return true;
        }
        return fVar.l();
    }

    public boolean n() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return true;
        }
        return fVar.m();
    }

    public boolean o() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return false;
        }
        return fVar.l();
    }

    public boolean p() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return false;
        }
        return fVar.m();
    }

    public int q() {
        PDDRecyclerView pDDRecyclerView = this.f13441a;
        if (pDDRecyclerView == null || pDDRecyclerView.getVisibility() == 8) {
            return 0;
        }
        return this.f13441a.getHeight();
    }

    public void r(com.xunmeng.pinduoduo.comment_base.extension.a aVar) {
        WorksTrackData worksTrackData;
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar == null) {
            return;
        }
        List<UploadMessage> n = fVar.n();
        UploadMessage o = this.b.o();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(n) <= 0 && o == null) {
            return;
        }
        com.xunmeng.pinduoduo.comment_base.a.a(com.xunmeng.pinduoduo.aop_defensor.l.u(n));
        if (aVar.n == null) {
            aVar.n = new ArrayList();
        } else {
            aVar.n.clear();
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(n); i++) {
            UploadMessage uploadMessage = (UploadMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(n, i);
            if (uploadMessage != null && !TextUtils.isEmpty(uploadMessage.getUrl())) {
                com.xunmeng.pinduoduo.comment_base.extension.b bVar = new com.xunmeng.pinduoduo.comment_base.extension.b();
                bVar.d = uploadMessage.getContent();
                bVar.f = uploadMessage.getUrl();
                Size size = uploadMessage.getSize();
                bVar.b = size.getWidth();
                bVar.c = size.getHeight();
                bVar.g = 1;
                WorksTrackData worksTrackData2 = (WorksTrackData) com.xunmeng.pinduoduo.aop_defensor.l.h(this.D.L(), bVar.d);
                if (worksTrackData2 != null) {
                    if (worksTrackData2.isEffectFilter()) {
                        bVar.l = worksTrackData2.getMotionId();
                        bVar.m = worksTrackData2.getMotionType();
                        bVar.n = worksTrackData2.getEffectInfo();
                    }
                    if (com.xunmeng.pinduoduo.comment.f.a.v()) {
                        bVar.q(worksTrackData2.getStickerInfoJsonArray());
                    }
                }
                aVar.n.add(bVar);
            }
        }
        if (o != null && !TextUtils.isEmpty(o.getUrl())) {
            com.xunmeng.pinduoduo.comment_base.extension.b bVar2 = new com.xunmeng.pinduoduo.comment_base.extension.b();
            bVar2.f13776a = true;
            bVar2.d = o.getContent();
            bVar2.f = o.getUrl();
            Size size2 = o.getSize();
            bVar2.b = size2.getWidth();
            bVar2.c = size2.getHeight();
            bVar2.h = H(o.getDuration());
            bVar2.e = o.getVideoSize();
            bVar2.i = o.getCoverUrl();
            bVar2.j = o.getCoverImageWidth();
            bVar2.k = o.getCoverImageHeight();
            bVar2.o = o.getMusicId();
            bVar2.p = aVar.t;
            bVar2.g = 1;
            if (com.xunmeng.pinduoduo.comment.f.a.v() && (worksTrackData = (WorksTrackData) com.xunmeng.pinduoduo.aop_defensor.l.h(this.D.L(), bVar2.d)) != null) {
                bVar2.q(worksTrackData.getStickerInfoJsonArray());
            }
            aVar.n.add(bVar2);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.e
    public void s(RecyclerView.ViewHolder viewHolder) {
        android.support.v7.widget.a.a aVar = this.A;
        if (aVar != null) {
            aVar.A(viewHolder);
        }
    }

    public int t() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        int i = 0;
        if (fVar == null) {
            return 0;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.n());
        if (this.b.o() != null) {
            i = 1;
        }
        return u + i;
    }

    public void u() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar != null) {
            fVar.t();
        }
    }

    public List<String> v() {
        com.xunmeng.pinduoduo.comment.a.f fVar = this.b;
        if (fVar != null) {
            return fVar.z();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w() {
        this.z.O();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean y(View view, MotionEvent motionEvent) {
        com.xunmeng.pinduoduo.comment.interfaces.a aVar = this.z;
        if (aVar != null) {
            aVar.E();
            return false;
        }
        return false;
    }

    public n(View view, com.xunmeng.pinduoduo.comment.interfaces.a aVar, com.xunmeng.pinduoduo.comment.c.d dVar) {
        this.z = aVar;
        this.B = view.getContext();
        this.D = dVar;
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f091457);
        this.f13441a = pDDRecyclerView;
        if (pDDRecyclerView != null) {
            pDDRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.comment.b.n.2
                @Override // android.support.v7.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView, RecyclerView.State state) {
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(view2);
                    int dip2px = ScreenUtil.dip2px(11.0f);
                    int dip2px2 = ScreenUtil.dip2px(10.0f);
                    int i = childAdapterPosition % 3;
                    if (i == 0) {
                        rect.set(ScreenUtil.dip2px(12.0f), dip2px, 0, 0);
                    } else if (i == 2) {
                        rect.set(dip2px2, dip2px, 0, 0);
                    } else {
                        rect.set(ScreenUtil.dip2px(11.0f), dip2px, 0, 0);
                    }
                }
            });
        }
        final Context context = view.getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 3, 1, false) { // from class: com.xunmeng.pinduoduo.comment.b.g_3$3
            @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        PDDRecyclerView pDDRecyclerView2 = this.f13441a;
        if (pDDRecyclerView2 != null) {
            pDDRecyclerView2.setLayoutManager(gridLayoutManager);
            if (this.D.j().c) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f13441a.getLayoutParams();
                layoutParams.topMargin = -10;
                this.f13441a.setLayoutParams(layoutParams);
            }
            this.f13441a.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.comment.b.o

                /* renamed from: a  reason: collision with root package name */
                private final n f13443a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f13443a.y(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13443a = this;
                }
            });
        }
    }
}
