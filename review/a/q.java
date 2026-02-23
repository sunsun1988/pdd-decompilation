package com.xunmeng.pinduoduo.review.a;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.dialog.BottomDialog;
import com.xunmeng.pinduoduo.goods.entity.comment.ReviewSummary;
import com.xunmeng.pinduoduo.review.entity.CommentEntity;
import com.xunmeng.pinduoduo.review.entity.a;
import com.xunmeng.pinduoduo.review.f.av;
import com.xunmeng.pinduoduo.review.f.s;
import com.xunmeng.pinduoduo.review.fragment.CommentListFragment;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends BaseLoadingListAdapter implements View.OnTouchListener, av.a, s.a, ITrack {
    private boolean X;
    private com.xunmeng.pinduoduo.review.entity.d Y;

    /* renamed from: a  reason: collision with root package name */
    public boolean f19751a;
    private String aa;
    private final ItemFlex ac;
    private LayoutInflater ad;
    private int ae;
    private List<CommentEntity.LabelsEntity> af;
    private List<Comment> ag;
    private ReviewSummary ah;
    private String ai;
    private boolean aj;
    private int ak;
    private ICommentTrack al;
    private boolean am;
    private String an;
    private com.xunmeng.pinduoduo.review.f.av ao;
    private int ap;
    private String aq;
    private String ar;
    private com.xunmeng.pinduoduo.review.i.a as;
    private com.xunmeng.pinduoduo.review.d.a at;
    public final int b;
    public int c;
    public String d;
    public com.xunmeng.pinduoduo.review.g.e e;
    public CommentListFragment f;
    public long g;
    public a h;
    public int i;
    public boolean j;
    private final int N = 0;
    private final int O = 1;
    private final int P = 2;
    private final int Q = 3;
    private final int R = 4;
    private final int S = 5;
    private final int T = 8;
    private final int U = 12;
    private final int V = 13;
    private final int W = 14;
    private List<Comment> Z = new ArrayList();
    private List<com.xunmeng.pinduoduo.goods.entity.l> ab = null;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void b(String str, String str2, boolean z, String str3);
    }

    private int au(ItemFlex itemFlex, int i) {
        if (i != 2 || itemFlex == null) {
            return i;
        }
        return 2;
    }

    public void o(List<Comment> list) {
        boolean z = true;
        if (list != null && !list.isEmpty()) {
            setHasMorePage(true);
        } else {
            setHasMorePage(false);
        }
        if (list != null) {
            CollectionUtils.removeDuplicate(this.ag, list);
            this.ag.addAll(list);
        }
        this.ae = com.xunmeng.pinduoduo.aop_defensor.l.u(this.ag);
        this.aj = (list == null || list.isEmpty()) ? false : false;
        q();
    }

    public void p(List<Comment> list, boolean z, String str) {
        boolean z2 = true;
        if (list != null && !list.isEmpty()) {
            setHasMorePage(true);
        } else {
            setHasMorePage(false);
        }
        if (list != null) {
            if (z) {
                this.ag.clear();
            }
            this.ag.addAll(list);
        }
        if (str != null) {
            this.an = str;
        }
        this.ae = com.xunmeng.pinduoduo.aop_defensor.l.u(this.ag);
        this.aj = (list == null || list.isEmpty()) ? false : false;
        q();
    }

    public void w() {
        this.am = true;
    }

    @Override // com.xunmeng.pinduoduo.review.f.av.a
    public void y() {
        this.am = false;
        a aVar = this.h;
        if (aVar != null) {
            aVar.b(null, null, false, this.an);
        }
        this.am = !this.am;
    }

    public void z(com.xunmeng.pinduoduo.review.entity.d dVar, String str, boolean z) {
        String str2;
        this.X = false;
        this.Y = dVar;
        this.Z.clear();
        if (z && dVar != null) {
            List<CommentEntity.LabelsEntity> e = dVar.e();
            this.af = e;
            if (e != null && com.xunmeng.pinduoduo.aop_defensor.l.u(e) > 0) {
                CommentEntity.LabelsEntity labelsEntity = new CommentEntity.LabelsEntity();
                labelsEntity.setName(ImString.getString((int) R.string.app_review_outer_comment_content_all_label));
                labelsEntity.setPositive(1);
                labelsEntity.setNum((int) dVar.f19776a);
                labelsEntity.setId("0");
                com.xunmeng.pinduoduo.aop_defensor.l.C(this.af, 0, labelsEntity);
            }
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            m(str);
        }
        if (dVar != null) {
            List<Comment> f = dVar.f();
            CollectionUtils.removeNull(f);
            if (f != null && !f.isEmpty()) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.d)) {
                    str2 = dVar.b;
                } else {
                    str2 = dVar.d;
                }
                this.aa = str2;
                this.Z.addAll(f);
            } else {
                this.aa = com.pushsdk.a.d;
            }
        } else {
            this.aa = com.pushsdk.a.d;
        }
        q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int K() {
        return !com.xunmeng.pinduoduo.goods.service.a.a.f16158a ? 1 : 0;
    }

    private long av() {
        if (this.Y == null) {
            return 0L;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.d)) {
            return this.Y.f19776a;
        }
        return this.Y.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(String str, String str2, View view) {
        a aVar = this.h;
        if (aVar != null) {
            aVar.b(str, com.aimi.android.common.auth.b.g(), this.am, str2);
        }
        this.am = !this.am;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(View view) {
        com.xunmeng.pinduoduo.review.utils.k.a(this.at.b);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074CT", "0");
        com.xunmeng.pinduoduo.review.k.e.k(this.f, this.al);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D() {
        if (this.onLoadMoreListener != null) {
            this.onLoadMoreListener.onLoadMore();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int E() {
        if (this.ag.isEmpty() && this.Z.isEmpty()) {
            return 0;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int F() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.Z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int G() {
        return !TextUtils.isEmpty(this.aa) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int H() {
        if (this.g > 0 && ((com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.d) || TextUtils.isEmpty(this.d)) && !getHasMorePage())) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int I() {
        List<com.xunmeng.pinduoduo.goods.entity.l> list = this.ab;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int L() {
        List<CommentEntity.LabelsEntity> list = this.af;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            return 1;
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int r;
        Comment comment;
        if (list != null && !this.ag.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (getItemViewType(b) == 2 && (r = r(b)) < com.xunmeng.pinduoduo.aop_defensor.l.u(this.ag) && r >= 0 && (comment = (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ag, r)) != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.review.k.d(comment, comment.review_id, r));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.ac.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int itemViewType = this.ac.getItemViewType(i);
        if (itemViewType == 2) {
            return au(this.ac, itemViewType);
        }
        return itemViewType;
    }

    public void k(List<CommentEntity.LabelsEntity> list) {
        if (this.af == null) {
            this.af = new ArrayList();
        }
        this.af.clear();
        this.af.addAll(list);
    }

    public void m(String str) {
        List<CommentEntity.LabelsEntity> list = this.af;
        if (list != null && str != null) {
            this.d = str;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                CommentEntity.LabelsEntity labelsEntity = (CommentEntity.LabelsEntity) V.next();
                if (TextUtils.equals(labelsEntity.getId(), str)) {
                    String tips = labelsEntity.getTips();
                    this.ai = tips;
                    this.f.m(tips);
                    return;
                }
            }
            return;
        }
        this.ai = null;
        this.f.m(null);
    }

    public void n(List<Comment> list) {
        int u;
        this.ag.clear();
        if (list != null) {
            this.ag.addAll(list);
        }
        if (list == null) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        }
        this.ae = u;
        q();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int r;
        com.xunmeng.pinduoduo.review.entity.g gVar;
        int i2;
        int i3;
        boolean z = true;
        if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.av) {
            ((com.xunmeng.pinduoduo.review.f.av) viewHolder).b(this.an);
            x(!this.am, viewHolder);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.af) {
            if (com.xunmeng.pinduoduo.goods.a.b.k()) {
                com.xunmeng.pinduoduo.review.f.af afVar = (com.xunmeng.pinduoduo.review.f.af) viewHolder;
                ReviewSummary reviewSummary = this.ah;
                afVar.i = (reviewSummary == null || reviewSummary.d) ? false : false;
            }
            ((com.xunmeng.pinduoduo.review.f.af) viewHolder).l(this.e).j(this.af, this.d, this.f19751a);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.s) {
            int r2 = r(i);
            if (r2 >= 0 && r2 < this.ae) {
                com.xunmeng.pinduoduo.review.f.s sVar = (com.xunmeng.pinduoduo.review.f.s) viewHolder;
                sVar.d((Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ag, r2), this.am, r2, this.at.b);
                sVar.b = this;
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.i) {
            ((com.xunmeng.pinduoduo.review.f.i) viewHolder).a(this.g);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.ah) {
            ((com.xunmeng.pinduoduo.review.f.ah) viewHolder).a(this.aa);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.ag) {
            int positionStart = i - this.ac.getPositionStart(8);
            Comment comment = null;
            if (positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.Z)) {
                comment = (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Z, positionStart);
            }
            ((com.xunmeng.pinduoduo.review.f.ag) viewHolder).a(comment);
            if (!this.X) {
                EventTrackSafetyUtils.with(this.f).pageElSn(590890).impr().track();
                this.X = true;
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.ae) {
            if (!TextUtils.isEmpty(this.ai)) {
                EventTrackSafetyUtils.with(this.f).pageElSn(5874263).impr().track();
            }
            ((com.xunmeng.pinduoduo.review.f.ae) viewHolder).b(this.ai);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.au) {
            ((com.xunmeng.pinduoduo.review.f.au) viewHolder).b(this.ab);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.a) {
            ((com.xunmeng.pinduoduo.review.f.a) viewHolder).b(this.ah);
        } else if ((viewHolder instanceof com.xunmeng.pinduoduo.ac.a.a) && (r = r(i)) >= 0 && r < this.ae) {
            Comment comment2 = (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ag, r);
            if ((comment2 instanceof com.xunmeng.pinduoduo.review.entity.b) && (gVar = ((com.xunmeng.pinduoduo.review.entity.b) comment2).f19774a) != null) {
                ((com.xunmeng.pinduoduo.ac.a.a) viewHolder).p(gVar.f19779a, i, this.f.getListId(), gVar.e);
            }
        }
        if (this.aj && (i2 = this.ae) > (i3 = this.ak) && i2 - i < i3) {
            this.aj = false;
            this.f.q(new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.ad

                /* renamed from: a  reason: collision with root package name */
                private final q f19707a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19707a.D();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19707a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 8) {
                                    if (i != 13) {
                                        if (i != 14) {
                                            return null;
                                        }
                                        return com.xunmeng.pinduoduo.review.f.a.a(viewGroup, this.ad);
                                    }
                                    return com.xunmeng.pinduoduo.review.f.au.a(viewGroup, this.ad);
                                }
                                return com.xunmeng.pinduoduo.review.f.ag.b(viewGroup, this.ad);
                            }
                            return com.xunmeng.pinduoduo.review.f.ah.b(viewGroup, this.ad);
                        }
                        return com.xunmeng.pinduoduo.review.f.ae.a(viewGroup, this.ad);
                    }
                    return com.xunmeng.pinduoduo.review.f.i.b(viewGroup, this.ad);
                }
                return com.xunmeng.pinduoduo.review.f.s.f(this.f, this, viewGroup, this.at.f19758a, this.al);
            }
            return com.xunmeng.pinduoduo.review.f.af.m(viewGroup, this.c, this.al, this.f);
        }
        com.xunmeng.pinduoduo.review.f.av c = com.xunmeng.pinduoduo.review.f.av.c(viewGroup);
        this.ao = c;
        c.f19802a = this;
        return this.ao;
    }

    public void q() {
        this.as.s();
        notifyDataSetChanged();
    }

    public int r(int i) {
        return i - this.ac.getPositionStart(2);
    }

    public String t() {
        String str = "0";
        if (!TextUtils.isEmpty(this.d) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.d)) {
            List<CommentEntity.LabelsEntity> list = this.af;
            str = null;
            if (list != null && !list.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.af);
                while (V.hasNext()) {
                    CommentEntity.LabelsEntity labelsEntity = (CommentEntity.LabelsEntity) V.next();
                    if (TextUtils.equals(this.d, labelsEntity.getId())) {
                        return labelsEntity.getPositiveId();
                    }
                }
            }
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            String extraParams = this.al.getExtraParams();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.review.k.d) {
                    if (!com.xunmeng.pinduoduo.review.c.a.l()) {
                        ((com.xunmeng.pinduoduo.review.k.d) trackable).a(this.f, extraParams);
                    }
                } else if (trackable instanceof com.xunmeng.pinduoduo.mall.s.a) {
                    ((com.xunmeng.pinduoduo.mall.s.a) trackable).b(this.f);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            String extraParams = this.al.getExtraParams();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if ((trackable instanceof com.xunmeng.pinduoduo.review.k.d) && com.xunmeng.pinduoduo.review.c.a.l()) {
                    ((com.xunmeng.pinduoduo.review.k.d) trackable).a(this.f, extraParams);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.review.f.s.a
    public void v(final Comment comment, final String str, final String str2, String str3, final String str4, boolean z) {
        boolean z2;
        int i;
        int i2;
        com.xunmeng.pinduoduo.review.k.e.e(this.f, this.al);
        if (comment == null) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        boolean z3 = false;
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type_data", ImString.getString(R.string.app_review_time_holder, str3));
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.d) && !TextUtils.isEmpty(str4) && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (this.am) {
                i2 = R.string.app_review_current_spec;
            } else {
                i2 = R.string.app_review_all_spec;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type_sku_filter", ImString.get(i2));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type_report", ImString.get(R.string.app_review_item_more_report));
        if (comment.getEnableAnonymousOperate() == 1) {
            z3 = true;
        }
        if (z3) {
            if (comment.getAnonymous() == 0) {
                i = R.string.app_review_item_anonymous_set;
            } else {
                i = R.string.app_review_item_anonymous_cancel;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type_anonymous", ImString.get(i));
        }
        l lVar = new l(hashMap, this.al);
        lVar.j = this.f;
        lVar.g = str;
        if (z2) {
            lVar.h = new View.OnClickListener(this, str2, str4) { // from class: com.xunmeng.pinduoduo.review.a.u

                /* renamed from: a  reason: collision with root package name */
                private final q f19755a;
                private final String b;
                private final String c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19755a.B(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19755a = this;
                    this.b = str2;
                    this.c = str4;
                }
            };
        }
        if (z3) {
            lVar.i = new View.OnClickListener(this, str, comment) { // from class: com.xunmeng.pinduoduo.review.a.v

                /* renamed from: a  reason: collision with root package name */
                private final q f19756a;
                private final String b;
                private final Comment c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19756a.A(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19756a = this;
                    this.b = str;
                    this.c = comment;
                }
            };
        }
        BottomDialog.i(this.f.getFragmentManager()).m(true).n(0.8f).o(R.style.pdd_res_0x7f110214).l(R.layout.pdd_res_0x7f0c0434).k(lVar).p();
    }

    public void x(boolean z, RecyclerView.ViewHolder viewHolder) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewHolder.itemView.getLayoutParams();
        if (z) {
            layoutParams.height = -2;
            layoutParams.width = -1;
            com.xunmeng.pinduoduo.aop_defensor.l.T(viewHolder.itemView, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(viewHolder.itemView, 4);
            layoutParams.width = 0;
            layoutParams.height = 0;
        }
        viewHolder.itemView.setLayoutParams(layoutParams);
    }

    public q(CommentListFragment commentListFragment) {
        ItemFlex itemFlex = new ItemFlex();
        this.ac = itemFlex;
        this.b = ScreenUtil.dip2px(8.0f);
        this.ae = 0;
        this.af = new ArrayList();
        this.ag = new ArrayList();
        this.g = 0L;
        this.aj = true;
        this.ak = 10;
        this.am = true;
        this.aq = ImString.get(R.string.app_review_customer_tip_color);
        this.i = -1;
        this.f = commentListFragment;
        this.at = commentListFragment.A();
        this.al = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        this.ad = LayoutInflater.from(commentListFragment.getContext());
        itemFlex.add(9999).add(0).add(14, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.review.a.r
            private final q b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.M();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(1, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.review.a.s
            private final q b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.L();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(4, w.b).add(14, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.review.a.x
            private final q b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.J();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(13, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.review.a.y
            private final q b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.I();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(2, this.ag).add(3, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.review.a.z
            private final q b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.H();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(5, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.review.a.aa
            private final q b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.G();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(8, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.review.a.ab
            private final q b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.F();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(9998, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.review.a.ac
            private final q b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.E();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).build();
        this.ap = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("comment.max_outer_positive_count", "100"));
        this.ar = com.xunmeng.pinduoduo.review.c.c.a();
        this.as = commentListFragment.B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(String str, final Comment comment, View view) {
        com.xunmeng.pinduoduo.review.h.e.x().D(com.xunmeng.pinduoduo.review.utils.r.e(this.f), str, comment.getAnonymous() ^ 1, new CMTCallback<com.xunmeng.pinduoduo.review.entity.a>() { // from class: com.xunmeng.pinduoduo.review.a.q.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public com.xunmeng.pinduoduo.review.entity.a parseResponseString(String str2) throws Throwable {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074CR\u0005\u0007%s", "0", str2);
                return (com.xunmeng.pinduoduo.review.entity.a) super.parseResponseString(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.review.entity.a aVar) {
                if (com.xunmeng.pinduoduo.util.x.c(q.this.f) && aVar != null) {
                    if (aVar.f19772a != 0) {
                        String str2 = aVar.b;
                        if (!TextUtils.isEmpty(str2)) {
                            ToastUtil.showCustomToast(str2);
                            return;
                        } else {
                            ToastUtil.showCustomToast(ImString.get(R.string.app_review_anonymous_error_tip));
                            return;
                        }
                    }
                    a.C0806a c = aVar.c();
                    if (!TextUtils.equals(comment.review_id, c.e)) {
                        return;
                    }
                    comment.setAnonymous(c.f);
                    comment.name = c.d;
                    comment.avatar = c.c;
                    com.xunmeng.pinduoduo.review.h.e.x().y();
                    Message0 message0 = new Message0("msg_comment_anonymous_change");
                    message0.put("review_id", comment.review_id);
                    message0.put("name", comment.name);
                    message0.put("avatar", comment.avatar);
                    MessageCenter.getInstance().send(message0);
                    q.this.q();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int J() {
        ReviewSummary reviewSummary;
        if (com.xunmeng.pinduoduo.goods.a.b.k() && (reviewSummary = this.ah) != null && !reviewSummary.d && com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.d)) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int M() {
        ReviewSummary reviewSummary;
        if (com.xunmeng.pinduoduo.goods.a.b.k() && (reviewSummary = this.ah) != null && reviewSummary.d && com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.d)) {
            return 1;
        }
        return 0;
    }

    public void l(ReviewSummary reviewSummary) {
        if (com.xunmeng.pinduoduo.goods.a.b.k()) {
            this.ah = reviewSummary;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.review.a.q.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
                int itemViewType = q.this.getItemViewType(viewLayoutPosition);
                int itemViewType2 = q.this.getItemViewType(viewLayoutPosition + 1);
                if ((itemViewType == 2 || itemViewType == 8) && itemViewType2 != 5) {
                    rect.set(0, 0, 0, q.this.b);
                } else {
                    rect.set(0, 0, 0, 0);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        String string;
        super.onBindLoadingFooter(viewHolder);
        long av = av();
        int i = this.ap;
        if (av > i) {
            string = ImString.format(R.string.app_review_outer_comment_dialog_footer, String.valueOf(i));
        } else {
            string = ImString.getString((int) R.string.app_review_no_more_comments_hint);
        }
        if (!this.j) {
            if (this.loadingFooterHolder != null) {
                this.loadingFooterHolder.setNoMoreViewText(ImString.getString((int) R.string.app_review_no_more_comments_hint_old));
            }
        } else {
            SpannableString spannableString = new SpannableString(string + this.ar);
            spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a(this.aq)), com.xunmeng.pinduoduo.aop_defensor.l.m(string), com.xunmeng.pinduoduo.aop_defensor.l.m(string) + com.xunmeng.pinduoduo.aop_defensor.l.m(this.ar), 33);
            if (this.loadingFooterHolder != null) {
                this.loadingFooterHolder.setNoMoreViewSpanText(spannableString);
            }
            this.loadingFooterHolder.getNoMoreView().setTextSize(1, 13.0f);
            this.loadingFooterHolder.getNoMoreView().setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.a.t

                /* renamed from: a  reason: collision with root package name */
                private final q f19754a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19754a.C(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19754a = this;
                }
            });
        }
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.loadingFooterHolder.noMoreView);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.loadingFooterHolder.loadingText);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.loadingFooterHolder.netTipTextView);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.loadingFooterHolder.refreshTextView);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingFooter(ViewGroup viewGroup) {
        RecyclerView.ViewHolder onCreateLoadingFooter = super.onCreateLoadingFooter(viewGroup);
        onCreateLoadingFooter.itemView.getLayoutParams().height = ScreenUtil.dip2px(59.0f);
        return onCreateLoadingFooter;
    }

    public boolean s(int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 1 || itemViewType == 0 || itemViewType == 9999) {
            return true;
        }
        return false;
    }

    public void u(List<com.xunmeng.pinduoduo.goods.entity.l> list) {
        this.ab = list;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return false;
    }
}
