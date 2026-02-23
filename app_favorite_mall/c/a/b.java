package com.xunmeng.pinduoduo.app_favorite_mall.c.a;

import android.support.constraint.Group;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.adapter.u;
import com.xunmeng.pinduoduo.app_favorite_mall.c.h;
import com.xunmeng.pinduoduo.app_favorite_mall.c.i;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.o;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.v;
import com.xunmeng.pinduoduo.app_favorite_mall.f.ad;
import com.xunmeng.pinduoduo.app_favorite_mall.f.q;
import com.xunmeng.pinduoduo.app_favorite_mall.f.r;
import com.xunmeng.pinduoduo.app_favorite_mall.f.w;
import com.xunmeng.pinduoduo.app_favorite_mall.f.x;
import com.xunmeng.pinduoduo.app_favorite_mall.f.y;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.BrandMallView;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.e;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.live.RedPackLabelView;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.RecommendEntranceView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.util.aa;
import java.lang.ref.WeakReference;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class b extends RecyclerView.ViewHolder implements View.OnClickListener {
    private RedPackLabelView A;
    private final WeakReference<u> B;

    /* renamed from: a  reason: collision with root package name */
    protected FavoriteMallInfo f7335a;
    protected ViewStub b;
    protected View c;
    private TextView i;
    private TextView j;
    private Group k;
    private View l;
    private ImageView m;
    private BrandMallView n;
    private View o;
    private View p;
    private RecommendEntranceView q;
    private View r;
    private ImageView s;
    private TextView t;
    private ImageView u;
    private ImageView v;
    private ImageView w;
    private View x;
    private FlexibleView y;
    private o z;

    protected abstract int e();

    protected abstract void f();

    public static b d(LayoutInflater layoutInflater, ViewGroup viewGroup, u uVar, int i) {
        if (i != 3311 && i != 3312 && i != 3522) {
            return h.i(layoutInflater, viewGroup, uVar);
        }
        return i.i(layoutInflater, viewGroup, uVar);
    }

    public void g(FavoriteMallInfo favoriteMallInfo, int i, v vVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a aVar, boolean z, boolean z2, String str, int i2, String str2) {
        boolean z3;
        if (favoriteMallInfo != null && favoriteMallInfo.getGalleryItemEntity() != null) {
            this.f7335a = favoriteMallInfo;
            l.T(this.itemView, 0);
            this.z = favoriteMallInfo.getGalleryItemEntity();
            boolean a2 = x.a(this.p, this.k, this.o, this.l, this.q, aVar, vVar, i2, i, favoriteMallInfo.isEnableShowStatDate(), z);
            int a3 = com.xunmeng.pinduoduo.app_favorite_mall.widget.d.a(aVar, i, a2, i2);
            if (a2 && !TextUtils.isEmpty(str2) && (a3 == 4 || a3 == 3)) {
                l.O(this.j, str2);
            } else if (favoriteMallInfo.isEnableShowStatDate()) {
                l.O(this.j, favoriteMallInfo.getStatDate());
            }
            if (favoriteMallInfo.logo != null) {
                GlideUtils.with(this.itemView.getContext()).load(favoriteMallInfo.logo).fade().imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).transform(new com.xunmeng.pinduoduo.glide.c(this.itemView.getContext(), ScreenUtil.dip2px(2.0f))).placeHolder(R.drawable.pdd_res_0x7f07020e).error(R.drawable.pdd_res_0x7f07020e).build().into(this.m);
            }
            com.xunmeng.pinduoduo.app_favorite_mall.widget.a.b(favoriteMallInfo, this.n, true);
            e.a(favoriteMallInfo, this.r, this.s, this.t);
            o galleryItemEntity = favoriteMallInfo.getGalleryItemEntity();
            if (galleryItemEntity != null) {
                C(galleryItemEntity);
            }
            TextView textView = this.i;
            if (z2 && i == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.b.a(textView, z3, str, this.B.get(), i2);
            f();
            w.d(this.w, true);
            com.xunmeng.pinduoduo.glide.c cVar = new com.xunmeng.pinduoduo.glide.c(this.itemView.getContext(), ScreenUtil.dip2px(2.0f));
            o galleryItemEntity2 = this.f7335a.getGalleryItemEntity();
            if (galleryItemEntity2 != null) {
                e.b(galleryItemEntity2.h(), this.u, cVar);
            }
            l.U(this.v, 8);
            this.A.a(this.z.c());
            return;
        }
        l.T(this.itemView, 8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b(View view, u uVar) {
        super(view);
        this.B = new WeakReference<>(uVar);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091bae);
        this.o = view.findViewById(R.id.pdd_res_0x7f09167d);
        this.p = view.findViewById(R.id.pdd_res_0x7f091ca2);
        this.j = (TextView) view.findViewById(R.id.tv_date);
        this.k = (Group) view.findViewById(R.id.pdd_res_0x7f090867);
        this.l = view.findViewById(R.id.pdd_res_0x7f091d0f);
        this.m = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b33);
        this.n = (BrandMallView) view.findViewById(R.id.pdd_res_0x7f09197f);
        this.q = (RecommendEntranceView) view.findViewById(R.id.pdd_res_0x7f0916e1);
        this.r = view.findViewById(R.id.pdd_res_0x7f090587);
        this.s = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c7a);
        this.t = (TextView) view.findViewById(R.id.pdd_res_0x7f091752);
        this.u = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b0e);
        this.v = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b0f);
        this.b = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e8d);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090876);
        this.c = findViewById;
        l.T(findViewById, 8);
        this.w = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b10);
        this.x = view.findViewById(R.id.pdd_res_0x7f091d58);
        this.y = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091d57);
        view.findViewById(R.id.pdd_res_0x7f09167a).setOnClickListener(this);
        this.y.setOnClickListener(this);
        this.y.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.a.c

            /* renamed from: a  reason: collision with root package name */
            private final b f7336a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f7336a.h(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7336a = this;
            }
        });
        this.A = (RedPackLabelView) view.findViewById(R.id.pdd_res_0x7f091339);
    }

    private void C(o oVar) {
        int i;
        int g = oVar.g();
        com.xunmeng.pinduoduo.amui.flexibleview.a.a render = this.y.getRender();
        if (g != 0) {
            if (g == 1 || g == 10000) {
                View view = this.x;
                if (g == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                l.T(view, i);
                if (g == 1) {
                    render.T(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060124)).V(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060126)).ai(ScreenUtil.dip2px(2.0f));
                } else {
                    render.T(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f0602a8)).V(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060126)).ai(ScreenUtil.dip2px(2.0f));
                }
                w.d(this.w, true);
                if (!q.b()) {
                    e.b(oVar.h(), this.u, null);
                    l.U(this.v, 8);
                }
            }
        } else {
            l.T(this.x, 8);
            render.T(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060124)).V(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060126)).ai(ScreenUtil.dip2px(2.0f));
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.width = r.q;
            this.w.setLayoutParams(layoutParams);
            if (!q.b()) {
                e.b(oVar.h(), this.v, new RoundedCornersTransformation(this.itemView.getContext(), r.b, 0, RoundedCornersTransformation.CornerType.BOTTOM));
                l.U(this.u, 8);
            }
        }
        String e = oVar.e();
        if (!TextUtils.isEmpty(e)) {
            GlideUtils.with(this.itemView.getContext()).load(e).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).placeHolder(R.color.pdd_res_0x7f06012b).error(R.color.pdd_res_0x7f06012b).asBitmap().build().into(this.w);
            l.U(this.w, 0);
            this.w.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return;
        }
        l.U(this.w, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000b, code lost:
        if (r4 != 3) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ boolean h(android.view.View r3, android.view.MotionEvent r4) {
        /*
            r2 = this;
            int r4 = r4.getAction()
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L1c
            if (r4 == r1) goto Le
            r3 = 3
            if (r4 == r3) goto L11
            goto L26
        Le:
            r3.performClick()
        L11:
            android.view.View r3 = r2.x
            r3.setPressed(r0)
            com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView r3 = r2.y
            r3.setPressed(r0)
            goto L26
        L1c:
            com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView r3 = r2.y
            r3.setPressed(r1)
            android.view.View r3 = r2.x
            r3.setPressed(r1)
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_favorite_mall.c.a.b.h(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FavoriteMallInfo favoriteMallInfo;
        Map<String, String> track;
        Integer num;
        Map<String, String> track2;
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f09167a) {
            FavoriteMallInfo favoriteMallInfo2 = this.f7335a;
            if (favoriteMallInfo2 != null) {
                if (l.R(GalerieService.APPID_C, favoriteMallInfo2.getPublishSubjectType())) {
                    track2 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(2283077).appendSafely("is_unread", (Object) Integer.valueOf(this.f7335a.getUnreadValue())).appendSafely("publisher_id", this.f7335a.getPublisherId()).appendSafely("publisher_subject_type", this.f7335a.getPublishSubjectType()).appendSafely("view_element_type", this.f7335a.getViewElementType()).appendSafely("feeds_type", this.f7335a.getFeedsType()).appendSafely("feeds_id", this.f7335a.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.f7335a.getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(this.f7335a.getFeedsIdx())).appendSafely("p_rec", (Object) this.f7335a.getPRec()).click().track();
                } else {
                    track2 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(1364830).appendSafely("is_unread", (Object) Integer.valueOf(this.f7335a.getUnreadValue())).appendSafely("publisher_id", this.f7335a.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.f7335a.getPublisherType())).appendSafely("mall_type", this.f7335a.getMallShowType()).appendSafely("feeds_type", this.f7335a.getFeedsType()).click().track();
                }
                ad.b(track2, this.f7335a);
                y.a(view.getContext(), this.f7335a.getPublisherLink(), track2);
            }
        } else if (id == R.id.pdd_res_0x7f091d57 && (favoriteMallInfo = this.f7335a) != null && this.z != null) {
            if (!l.R(GalerieService.APPID_C, favoriteMallInfo.getPublishSubjectType()) && !l.R("4", this.f7335a.getPublishSubjectType())) {
                o galleryItemEntity = this.f7335a.getGalleryItemEntity();
                EventTrackSafetyUtils.Builder appendSafely = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(1364831).appendSafely("is_unread", (Object) Integer.valueOf(this.f7335a.getUnreadValue()));
                if (galleryItemEntity != null) {
                    num = Integer.valueOf(galleryItemEntity.g());
                } else {
                    num = null;
                }
                track = appendSafely.appendSafely("live_status", (Object) num).appendSafely("publisher_id", this.f7335a.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.f7335a.getPublisherType())).appendSafely("mall_type", this.f7335a.getMallShowType()).appendSafely("feeds_type", this.f7335a.getFeedsType()).click().track();
            } else {
                track = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(2283078).appendSafely("is_unread", (Object) Integer.valueOf(this.f7335a.getUnreadValue())).appendSafely("publisher_id", this.f7335a.getPublisherId()).appendSafely("publisher_subject_type", this.f7335a.getPublishSubjectType()).appendSafely("view_element_type", this.f7335a.getViewElementType()).appendSafely("feeds_type", this.f7335a.getFeedsType()).appendSafely("feeds_id", this.f7335a.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.f7335a.getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(this.f7335a.getFeedsIdx())).appendSafely("p_rec", (Object) this.f7335a.getPRec()).click().track();
            }
            ad.b(track, this.f7335a);
            y.a(view.getContext(), this.z.f(), track);
        }
    }
}
