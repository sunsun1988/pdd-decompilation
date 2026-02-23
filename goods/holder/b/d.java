package com.xunmeng.pinduoduo.goods.holder.b;

import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.clip.impl.ClipLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PromotionSimplifyCell;
import com.xunmeng.pinduoduo.goods.entity.section.data.DiscountSectionData;
import com.xunmeng.pinduoduo.goods.holder.b.d;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.TagsContainer;
import com.xunmeng.pinduoduo.goods.widget.countdown.CountBorderTextView;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends com.xunmeng.pinduoduo.goods.holder.b.a<List<PromotionSimplifyCell.CellList>> implements View.OnClickListener, com.xunmeng.pinduoduo.goods.o.b<Integer>, TagsContainer.a {
    public static final int m = ScreenUtil.dip2px(65.0f);
    public TagsContainer n;
    public IconSVGView o;
    private LayoutInflater t;
    private View u;
    private boolean v;
    private final List<a> w = new ArrayList();
    private List<PromotionSimplifyCell.CellList> x;
    private Boolean y;
    private com.xunmeng.pinduoduo.goods.promotions.a z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements PddHandler.e {

        /* renamed from: a  reason: collision with root package name */
        public final View f15928a;
        public final CountBorderTextView b;
        public PromotionSimplifyCell.CellList c;
        private final ImageView j;
        private final FlexibleTextView k;
        private final FlexibleView l;
        private final int m;
        private com.xunmeng.pinduoduo.goods.promotions.d n;
        private final PddHandler o;
        private TextAppearanceSpan p;
        private TextAppearanceSpan q;
        private CountBorderTextView.a r;

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i(int i) {
            if (i == 0) {
                com.xunmeng.pinduoduo.goods.promotions.d dVar = this.n;
                if (dVar == null) {
                    return;
                }
                this.o.sendEmptyMessageDelayed("CouponServiceSimplifySection#TagsChildHolder#getCountListener", 0, dVar.g());
            } else if (this.o.hasMessages(0)) {
                this.o.removeMessages(0);
            }
        }

        private a(View view, CountBorderTextView countBorderTextView) {
            int i;
            this.o = ThreadPool.getInstance().newMainHandler(ThreadBiz.Goods, this);
            this.f15928a = view;
            this.b = countBorderTextView;
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
            this.j = imageView;
            FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f09056b);
            this.k = flexibleTextView;
            this.l = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f090566);
            com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 22.0f, countBorderTextView);
            com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, countBorderTextView);
            com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 22.0f, flexibleTextView);
            com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, flexibleTextView);
            com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, 22.0f, 22.0f, imageView);
            if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
                i = com.xunmeng.pinduoduo.goods.utils.a.y;
            } else {
                i = com.xunmeng.pinduoduo.goods.utils.a.v;
            }
            this.m = i;
        }

        private CountBorderTextView.a t() {
            if (this.r == null) {
                this.r = new CountBorderTextView.a(this) { // from class: com.xunmeng.pinduoduo.goods.holder.b.g
                    private final d.a b;

                    @Override // com.xunmeng.pinduoduo.goods.widget.countdown.CountBorderTextView.a
                    public void a(int i) {
                        this.b.i(i);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                };
            }
            return this.r;
        }

        private SpannableString u(String str, int i) {
            SpannableString spannableString = new SpannableString(str);
            if (i == -1) {
                i = 0;
            }
            if (spannableString.length() >= 8) {
                int i2 = i + 2;
                spannableString.setSpan(v(), i, i2, 33);
                int i3 = i + 3;
                spannableString.setSpan(w(), i2, i3, 33);
                int i4 = i + 5;
                spannableString.setSpan(v(), i3, i4, 33);
                int i5 = i + 6;
                spannableString.setSpan(w(), i4, i5, 33);
                spannableString.setSpan(v(), i5, i + 8, 33);
            }
            return spannableString;
        }

        private TextAppearanceSpan v() {
            if (this.p == null) {
                this.p = new TextAppearanceSpan(this.f15928a.getContext(), R.style.pdd_res_0x7f11026d);
            }
            return this.p;
        }

        private TextAppearanceSpan w() {
            if (this.q == null) {
                this.q = new TextAppearanceSpan(this.f15928a.getContext(), R.style.pdd_res_0x7f11026c);
            }
            return this.q;
        }

        private void x() {
            if (this.f15928a.getVisibility() != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f15928a, 0);
            }
        }

        private void y() {
            if (this.f15928a.getVisibility() != 8) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f15928a, 8);
            }
        }

        private void z() {
            com.xunmeng.pinduoduo.goods.promotions.d dVar = this.n;
            if (dVar == null) {
                return;
            }
            dVar.f();
            if (this.n.e()) {
                this.b.setText(u(this.n.b(), this.n.d()));
                x();
                com.xunmeng.pinduoduo.goods.promotions.d dVar2 = this.n;
                if (dVar2 == null) {
                    return;
                }
                this.o.sendEmptyMessageDelayed("CouponServiceSimplifySection#updateCountDownView#PromotionCountDownCycle", 0, dVar2.g());
                return;
            }
            y();
            if (d.this.n != null && d.this.n.getVisibleChildCount() == 0 && d.this.b != null) {
                if (com.xunmeng.pinduoduo.goods.util.j.br()) {
                    d.this.o.setVisibility(8);
                    d.this.b.getLayoutParams().height = com.xunmeng.pinduoduo.goods.utils.a.m;
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(d.this.b, 8);
            }
        }

        public void e(PromotionSimplifyCell.CellList cellList) {
            this.o.removeMessages(0);
            this.b.setCountListener(null);
            this.c = cellList;
            if (cellList != null && cellList.isTwoPartStyleType()) {
                s(cellList);
                return;
            }
            String iconUrl = cellList.getIconUrl();
            if (TextUtils.isEmpty(iconUrl)) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.j, 8);
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.j, 0);
                GlideUtils.with(d.this.d).load(iconUrl).centerCrop().into(this.j);
            }
            View view = this.f15928a;
            if (view instanceof ClipLinearLayout) {
                ClipLinearLayout clipLinearLayout = (ClipLinearLayout) view;
                clipLinearLayout.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(cellList.getBackgroundColor(), -1));
                clipLinearLayout.setStrokeColor(com.xunmeng.pinduoduo.util.r.b(cellList.getFrameColor(), -2085340));
            }
            this.b.setTextColor(com.xunmeng.pinduoduo.util.r.b(cellList.getCopyWritingColor(), -2085340));
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R("5", cellList.getCellType())) {
                x();
                this.b.setText(cellList.getCopyWriting());
                return;
            }
            long endTime = cellList.getEndTime() * 1000;
            long c = endTime - com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
            if (c <= 0) {
                y();
                return;
            }
            com.xunmeng.pinduoduo.goods.promotions.d dVar = new com.xunmeng.pinduoduo.goods.promotions.d(cellList.getCopyWriting(), String.valueOf(endTime));
            this.n = dVar;
            if (c <= 86400000) {
                this.b.setCountListener(t());
                z();
                return;
            }
            this.b.setText(dVar.b());
            x();
        }

        public int f() {
            int i;
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.j)) {
                i = this.m;
            } else {
                i = 0;
            }
            return com.xunmeng.pinduoduo.goods.utils.a.q + i + ay.x(this.b);
        }

        public int g() {
            int i;
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.j)) {
                i = this.m;
            } else {
                i = 0;
            }
            return com.xunmeng.pinduoduo.goods.utils.a.q + i;
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
        public void handleMessage(Message message) {
            if (message.what == 0) {
                if (this.o.hasMessages(0)) {
                    this.o.removeMessages(0);
                }
                z();
            }
        }

        private void s(PromotionSimplifyCell.CellList cellList) {
            if (!com.xunmeng.pinduoduo.goods.util.j.bn()) {
                return;
            }
            long endTime = cellList.getEndTime() * 1000;
            long c = endTime - com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
            if (c <= 0) {
                y();
                return;
            }
            this.b.setTextColor(com.xunmeng.pinduoduo.util.r.b(cellList.getFrameColor(), -2085340));
            this.b.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(cellList.getBackgroundColor(), -1));
            com.xunmeng.pinduoduo.goods.promotions.d dVar = new com.xunmeng.pinduoduo.goods.promotions.d("#time#", String.valueOf(endTime));
            this.n = dVar;
            if (c <= 86400000) {
                this.b.setCountListener(t());
                z();
            } else {
                this.b.setText(dVar.b());
            }
            FlexibleTextView flexibleTextView = this.k;
            if (flexibleTextView != null) {
                flexibleTextView.setText(cellList.getCopyWriting());
                this.k.setTextColor(com.xunmeng.pinduoduo.util.r.b(cellList.getCopyWritingColor(), -1));
                this.k.getRender().T(com.xunmeng.pinduoduo.util.r.b(cellList.getFrameColor(), -2085340));
            }
            FlexibleView flexibleView = this.l;
            if (flexibleView != null) {
                flexibleView.getRender().ab(com.xunmeng.pinduoduo.util.r.b(cellList.getFrameColor(), -2085340));
            }
        }

        public PromotionSimplifyCell.CellList h() {
            return this.c;
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: p */
    public List<PromotionSimplifyCell.CellList> j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        if (goodsDynamicSection != null) {
            return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c((DiscountSectionData) goodsDynamicSection.getSectionData(DiscountSectionData.class)).h(e.f15929a).h(f.f15930a).j(null);
        }
        return null;
    }

    private boolean B() {
        if (this.y == null) {
            this.y = Boolean.valueOf(DeviceUtil.enableAccessibility());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.y);
    }

    private com.xunmeng.pinduoduo.goods.promotions.a C() {
        if (this.z == null) {
            this.z = new com.xunmeng.pinduoduo.goods.promotions.a(this.d);
        }
        return this.z;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.goods.promotions.a aVar;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cd", "0");
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (!com.xunmeng.pinduoduo.goods.util.j.l() && com.xunmeng.pinduoduo.goods.util.j.m() && (aVar = this.z) != null) {
            aVar.c();
        }
        JSONArray jSONArray = new JSONArray();
        List<PromotionSimplifyCell.CellList> list = this.x;
        if (list != null && this.n != null) {
            int min = Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(list), this.n.getVisibleChildCount());
            for (int i = 0; i < min; i++) {
                PromotionSimplifyCell.CellList cellList = (PromotionSimplifyCell.CellList) com.xunmeng.pinduoduo.aop_defensor.l.y(this.x, i);
                if (cellList != null) {
                    jSONArray.put(cellList.getCellType());
                }
            }
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(4289914).i("type", jSONArray).n().p();
        HashMap hashMap = new HashMap(8);
        GoodsResponse a2 = com.xunmeng.pinduoduo.goods.util.ab.a(this.c);
        if (a2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", a2.getGoods_id());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event_type", String.valueOf(a2.getEvent_type()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "35162");
        }
        com.xunmeng.pinduoduo.goods.e.a.b(this.d, this.c, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: q */
    public void l(List<PromotionSimplifyCell.CellList> list) {
        if (this.b != null && this.n != null) {
            this.x = list;
            int displayWidth = ScreenUtil.getDisplayWidth(this.d);
            ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                displayWidth = (displayWidth - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
            }
            int i = 0;
            if (com.xunmeng.pinduoduo.goods.util.j.br()) {
                this.o.setVisibility(0);
                int i2 = com.xunmeng.pinduoduo.goods.h.b.a.b;
                if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
                    i2 = com.xunmeng.pinduoduo.goods.h.b.a.f15882a;
                }
                this.b.getLayoutParams().height = i2;
            }
            A(this.n, list, displayWidth);
            View view = this.b;
            if (this.n.getVisibleChildCount() == 0) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.widget.TagsContainer.a
    public void r(int i) {
        List<PromotionSimplifyCell.CellList> list;
        if (!this.v && i != 0 && com.xunmeng.pinduoduo.util.x.a(this.d) && (list = this.x) != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.x) && i2 < i; i2++) {
                PromotionSimplifyCell.CellList cellList = (PromotionSimplifyCell.CellList) com.xunmeng.pinduoduo.aop_defensor.l.y(this.x, i2);
                if (cellList != null) {
                    jSONArray.put(cellList.getCellType());
                }
            }
            this.v = true;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(4289914).i("type", jSONArray).o().p();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: s */
    public void update(Integer num) {
        com.xunmeng.pinduoduo.goods.promotions.a aVar;
        if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) > 1 && com.xunmeng.pinduoduo.goods.util.j.m() && (aVar = this.z) != null) {
            aVar.c();
        }
    }

    public d(ProductDetailFragment productDetailFragment) {
        GoodsViewModel ac;
        if (productDetailFragment != null && (ac = productDetailFragment.ac()) != null) {
            ac.getScrollFirstPosObservable().a(this);
        }
    }

    private void A(TagsContainer tagsContainer, List<PromotionSimplifyCell.CellList> list, int i) {
        View view;
        boolean z;
        a aVar;
        View inflate;
        CollectionUtils.removeNull(list);
        this.w.clear();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean z2 = true;
            if (i3 >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                break;
            }
            PromotionSimplifyCell.CellList cellList = (PromotionSimplifyCell.CellList) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3);
            if (cellList != null && (!cellList.isTwoPartStyleType() || com.xunmeng.pinduoduo.goods.util.j.bn())) {
                if (i3 < tagsContainer.getChildCount()) {
                    view = tagsContainer.getChildAt(i3);
                } else {
                    view = null;
                }
                if (view == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (view != null && com.xunmeng.pinduoduo.goods.util.j.bn()) {
                    View findViewById = view.findViewById(R.id.pdd_res_0x7f090566);
                    if ((findViewById != null || !cellList.isTwoPartStyleType()) && (findViewById == null || cellList.isTwoPartStyleType())) {
                        z2 = false;
                    }
                    z = z2;
                }
                if (z) {
                    if (cellList.isTwoPartStyleType()) {
                        inflate = this.t.inflate(R.layout.pdd_res_0x7f0c07e9, (ViewGroup) null, false);
                    } else {
                        inflate = this.t.inflate(R.layout.pdd_res_0x7f0c07e8, (ViewGroup) null, false);
                    }
                    aVar = new a(inflate, (CountBorderTextView) inflate.findViewById(R.id.pdd_res_0x7f0903b0));
                    inflate.setTag(aVar);
                } else {
                    aVar = (a) view.getTag();
                }
                aVar.e(cellList);
                this.w.add(aVar);
            }
            i3++;
        }
        tagsContainer.removeAllViewsInLayout();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.w);
        String str = com.pushsdk.a.d;
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            a aVar2 = (a) V.next();
            if (aVar2.f15928a.getVisibility() == 0) {
                int f = aVar2.f();
                C().a(aVar2.c, tagsContainer, aVar2.f15928a);
                int i4 = f + i2;
                if (i4 < i) {
                    tagsContainer.addView(aVar2.f15928a);
                    if (B()) {
                        str = str + ((Object) aVar2.b.getText());
                    }
                    i2 = i4;
                } else {
                    PromotionSimplifyCell.CellList h = aVar2.h();
                    int g = ((i - i2) - aVar2.g()) - 1;
                    if (g >= m && h != null && !com.xunmeng.pinduoduo.aop_defensor.l.R("5", h.getCellType())) {
                        String charSequence = TextUtils.ellipsize(aVar2.b.getText(), aVar2.b.getPaint(), g, TextUtils.TruncateAt.END).toString();
                        if (!TextUtils.isEmpty(charSequence)) {
                            aVar2.b.setText(charSequence);
                            tagsContainer.addView(aVar2.f15928a);
                            if (B()) {
                                str = str + ((Object) aVar2.b.getText());
                            }
                        }
                    }
                }
            }
        }
        if (B()) {
            ay.j(this.u, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.n = (TagsContainer) view.findViewById(R.id.pdd_res_0x7f09162d);
        this.o = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091379);
        this.u = view.findViewById(R.id.pdd_res_0x7f091cc8);
        TagsContainer tagsContainer = this.n;
        if (tagsContainer == null) {
            return;
        }
        tagsContainer.setListener(this);
        this.t = LayoutInflater.from(view.getContext());
        this.u.setOnClickListener(this);
        ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.rightMargin = ay.f(this.o);
            this.n.setLayoutParams(marginLayoutParams);
        }
    }
}
