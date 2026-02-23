package com.xunmeng.pinduoduo.goods.dynamic.section;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentResponse;
import com.xunmeng.pinduoduo.goods.entity.comment.PgcInfo;
import com.xunmeng.pinduoduo.goods.entity.comment.PgcPicture;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends RecyclerView.ViewHolder implements View.OnClickListener, com.xunmeng.pinduoduo.goods.holder.c {
    private View E;
    private ImageView[] F;
    private View G;
    private com.xunmeng.pinduoduo.goods.model.m H;

    /* renamed from: a  reason: collision with root package name */
    protected RoundedImageView f15771a;
    protected TextView b;
    protected TextView c;
    protected String d;
    protected String e;
    protected int f;
    protected PgcInfo g;
    protected ProductDetailFragment h;
    protected ItemFlex i;
    protected ImageView j;
    protected TextView k;
    protected int l;
    protected int m;
    protected int n;
    protected int o;
    protected String p;
    protected TextView q;
    protected TextView r;
    protected String s;
    protected String t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Comment.VideoEntity B(List list) {
        return (Comment.VideoEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    public static PgcInfo x(com.xunmeng.pinduoduo.goods.model.m mVar) {
        GoodsCommentResponse goodsCommentResponse;
        if (mVar != null) {
            goodsCommentResponse = mVar.x;
        } else {
            goodsCommentResponse = null;
        }
        if (goodsCommentResponse != null) {
            List<PgcInfo> pgcInfoList = goodsCommentResponse.getPgcInfoList();
            CollectionUtils.removeNull(pgcInfoList);
            if (pgcInfoList == null || pgcInfoList.isEmpty()) {
                return null;
            }
            return (PgcInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(pgcInfoList, 0);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean A(int i, List list) {
        if (list != null && !list.isEmpty() && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean C(List list) {
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073AW", "0");
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        w(false, -1, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void u() {
        /*
            r11 = this;
            android.widget.ImageView[] r0 = r11.F
            if (r0 == 0) goto Ld6
            r0 = 4
            com.xunmeng.pinduoduo.goods.entity.comment.PgcInfo r1 = r11.g
            r2 = 0
            if (r1 == 0) goto Lf
            java.util.List r1 = r1.getVideos()
            goto L10
        Lf:
            r1 = r2
        L10:
            r3 = 0
            if (r1 == 0) goto L20
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L20
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.y(r1, r3)
            com.xunmeng.pinduoduo.api_review.entity.Comment$VideoEntity r1 = (com.xunmeng.pinduoduo.api_review.entity.Comment.VideoEntity) r1
            goto L21
        L20:
            r1 = r2
        L21:
            r4 = 1
            r5 = 8
            if (r1 == 0) goto L61
            java.lang.String r1 = r1.getCoverImageUrl()
            boolean r6 = android.text.TextUtils.isEmpty(r1)
            if (r6 != 0) goto L5b
            android.widget.ImageView[] r6 = r11.F
            r6 = r6[r3]
            android.content.Context r7 = r6.getContext()
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r7 = com.xunmeng.pinduoduo.glide.GlideUtils.with(r7)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r7.load(r1)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r1.centerCrop()
            r1.into(r6)
            boolean r1 = com.xunmeng.pinduoduo.goods.aa.a.a()
            if (r1 == 0) goto L53
            android.widget.ImageView r1 = r11.j
            com.xunmeng.pinduoduo.aop_defensor.l.U(r1, r3)
            goto L58
        L53:
            android.widget.ImageView r1 = r11.j
            com.xunmeng.pinduoduo.aop_defensor.l.U(r1, r5)
        L58:
            r1 = 1
            r6 = 1
            goto L68
        L5b:
            android.widget.ImageView r1 = r11.j
            com.xunmeng.pinduoduo.aop_defensor.l.U(r1, r5)
            goto L66
        L61:
            android.widget.ImageView r1 = r11.j
            com.xunmeng.pinduoduo.aop_defensor.l.U(r1, r5)
        L66:
            r1 = 0
            r6 = 0
        L68:
            android.widget.ImageView[] r7 = r11.F
            int r7 = r7.length
            if (r1 >= r7) goto Ld6
            com.xunmeng.pinduoduo.goods.entity.comment.PgcInfo r7 = r11.g
            if (r7 == 0) goto L78
            int r8 = r1 - r6
            java.lang.String r7 = r7.getImage(r8)
            goto L79
        L78:
            r7 = r2
        L79:
            android.widget.ImageView[] r8 = r11.F
            r8 = r8[r1]
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 == 0) goto L8b
            if (r1 != 0) goto L87
            r0 = 8
        L87:
            com.xunmeng.pinduoduo.aop_defensor.l.U(r8, r0)
            goto Ld3
        L8b:
            if (r7 == 0) goto Ld3
            android.content.Context r9 = r8.getContext()
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r9 = com.xunmeng.pinduoduo.glide.GlideUtils.with(r9)
            com.xunmeng.pinduoduo.glide.GlideUtils$ImageQuality r10 = com.xunmeng.pinduoduo.glide.GlideUtils.ImageQuality.HALF
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r9 = r9.quality(r10)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r9 = r9.isWebp(r4)
            android.view.View r10 = r11.itemView
            android.content.Context r10 = r10.getContext()
            int r10 = com.xunmeng.pinduoduo.basekit.util.ScreenUtil.getDisplayWidth(r10)
            int r10 = r10 / 3
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r9 = r9.width(r10)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r9 = r9.hd(r4)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r7 = r9.load(r7)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r7 = r7.centerCrop()
            if (r1 != 0) goto Lcd
            com.bumptech.glide.load.engine.DiskCacheStrategy r9 = com.bumptech.glide.load.engine.DiskCacheStrategy.ALL
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r9 = r7.diskCache(r9)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r9 = r9.nonUsePdic()
            java.lang.String r9 = r9.getRealLoadUrl()
            r11.t = r9
        Lcd:
            r7.into(r8)
            com.xunmeng.pinduoduo.aop_defensor.l.U(r8, r3)
        Ld3:
            int r1 = r1 + 1
            goto L68
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.dynamic.section.t.u():void");
    }

    protected void v() {
        this.E = this.itemView.findViewById(R.id.pdd_res_0x7f0905ce);
        this.f15771a = (RoundedImageView) this.itemView.findViewById(R.id.pdd_res_0x7f0909c6);
        this.b = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0919bc);
        this.c = (TextView) this.itemView.findViewById(R.id.tv_content);
        this.j = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090c72);
        this.k = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f09178f);
        this.r = (TextView) this.itemView.findViewById(R.id.tv_title);
        this.q = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f09189c);
        this.G = this.itemView.findViewById(R.id.pdd_res_0x7f090406);
        int[] iArr = {R.id.pdd_res_0x7f090aa6, R.id.pdd_res_0x7f090aa7, R.id.pdd_res_0x7f090aa8};
        this.F = new ImageView[3];
        for (final int i = 0; i < 3; i++) {
            ImageView imageView = (ImageView) this.itemView.findViewById(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i));
            imageView.getLayoutParams().width = this.f;
            imageView.getLayoutParams().height = this.f;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.t.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073AR", "0");
                    if (com.xunmeng.pinduoduo.util.aa.a()) {
                        return;
                    }
                    t.this.w(true, i, view);
                }
            });
            this.F[i] = imageView;
        }
        this.G.setOnClickListener(this);
    }

    public void w(boolean z, final int i, View view) {
        String str;
        PgcInfo pgcInfo;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(this.d);
        String str3 = com.pushsdk.a.d;
        if (isEmpty) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073AX", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.a(50000, "GoodsDetail.PgcViewHolder#click", "linkUrl is null");
            return;
        }
        if (z) {
            b.a b = com.xunmeng.pinduoduo.goods.utils.track.b.b(this.itemView.getContext());
            PgcInfo pgcInfo2 = this.g;
            if (pgcInfo2 != null) {
                str2 = pgcInfo2.getPgcId();
            } else {
                str2 = com.pushsdk.a.d;
            }
            b.h("pgc_id", str2).b(765204).n().p();
        } else {
            b.a b2 = com.xunmeng.pinduoduo.goods.utils.track.b.b(this.itemView.getContext());
            PgcInfo pgcInfo3 = this.g;
            if (pgcInfo3 != null) {
                str = pgcInfo3.getPgcId();
            } else {
                str = com.pushsdk.a.d;
            }
            b2.h("pgc_id", str).b(765203).n().p();
        }
        if (i >= 0 && (pgcInfo = this.g) != null) {
            Comment.VideoEntity videoEntity = (Comment.VideoEntity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(pgcInfo.getVideos()).g(v.f15773a).h(w.f15774a).j(null);
            if (videoEntity != null && !TextUtils.isEmpty(videoEntity.getCoverImageUrl()) && i == 0) {
                str3 = videoEntity.getCoverImageUrl();
            } else {
                if (videoEntity != null) {
                    i--;
                }
                str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.g.getImages()).g(new com.xunmeng.pinduoduo.arch.foundation.a.d(i) { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.x

                    /* renamed from: a  reason: collision with root package name */
                    private final int f15775a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj) {
                        return t.A(this.f15775a, (List) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15775a = i;
                    }
                }).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.y

                    /* renamed from: a  reason: collision with root package name */
                    private final int f15776a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        return t.z(this.f15776a, (List) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15776a = i;
                    }
                }).h(z.f15777a).j(com.pushsdk.a.d);
            }
        }
        com.xunmeng.pinduoduo.goods.w.c.c cVar = new com.xunmeng.pinduoduo.goods.w.c.c(this.H, this.d, this.p, this.e, this.t, str3);
        ProductDetailFragment productDetailFragment = this.h;
        if (productDetailFragment != null && productDetailFragment.isAdded()) {
            this.h.A(cVar);
        }
    }

    public t(View view) {
        super(view);
        this.m = ScreenUtil.dip2px(36.0f);
        this.n = ScreenUtil.dip2px(24.0f);
        this.o = ScreenUtil.dip2px(32.0f);
        this.f = ((ScreenUtil.getDisplayWidth(view.getContext()) - (view.getContext().getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080177) * 2)) - (ScreenUtil.dip2px(9.0f) * 2)) / 3;
        v();
    }

    public static boolean y(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (x(mVar) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ PgcPicture z(int i, List list) {
        return (PgcPicture) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(GoodsResponse goodsResponse) {
        this.p = goodsResponse.getThumb_url();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        PgcInfo x = x(mVar);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.goods.util.ab.a(mVar)).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.u
            private final t b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.D((GoodsResponse) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.g = x;
        this.h = productDetailFragment;
        if (mVar != null && x != null) {
            this.H = mVar;
            this.s = mVar.u();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            this.itemView.setOnClickListener(this);
            String avatar = x.getAvatar();
            if (!TextUtils.isEmpty(avatar) && avatar != null) {
                GlideUtils.with(this.itemView.getContext()).load(avatar).into(this.f15771a);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, x.getName());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, x.getPgcModuleText());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, x.getForwardText());
            com.xunmeng.pinduoduo.rich.g.a(x.getContent()).c().q(this.c);
            u();
            this.d = x.getLinkUrl();
            this.e = x.getTitleText();
            ViewGroup.LayoutParams layoutParams = this.f15771a.getLayoutParams();
            String expertCategoriesText = x.getExpertCategoriesText();
            if (!TextUtils.isEmpty(expertCategoriesText)) {
                this.k.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, expertCategoriesText);
                if (layoutParams != null) {
                    layoutParams.height = this.m;
                    layoutParams.width = this.m;
                }
                this.f15771a.setCornerRadius(this.m / 2);
                com.xunmeng.pinduoduo.goods.util.q.k(this.b, (ScreenUtil.getDisplayWidth(this.itemView.getContext()) - this.o) - this.m);
            } else {
                this.k.setVisibility(8);
                if (layoutParams != null) {
                    layoutParams.height = this.n;
                    layoutParams.width = this.n;
                }
                this.f15771a.setCornerRadius(this.n / 2);
                com.xunmeng.pinduoduo.goods.util.q.k(this.b, (ScreenUtil.getDisplayWidth(this.itemView.getContext()) - this.o) - this.n);
            }
            if (layoutParams != null) {
                this.f15771a.setLayoutParams(layoutParams);
            }
            if (productDetailFragment != null) {
                this.l = productDetailFragment.af();
            }
            ay.j(this.G, x.getContentDescription());
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        this.i = itemFlex;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        com.xunmeng.pinduoduo.goods.holder.d.a(this, mVar, productDetailFragment, i);
    }
}
