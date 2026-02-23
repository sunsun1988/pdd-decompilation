package com.xunmeng.pinduoduo.goods.b;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.goods.b.a;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GroupTag;
import com.xunmeng.pinduoduo.goods.entity.MemberInfo;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.CountDownView;
import com.xunmeng.pinduoduo.goods.widget.af;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public static final int f15653a = com.xunmeng.android_ui.a.a.d + com.xunmeng.android_ui.a.a.f;
    public static final int b = com.xunmeng.android_ui.a.a.u + com.xunmeng.android_ui.a.a.d;
    public static final int c = (com.xunmeng.android_ui.a.a.h + com.xunmeng.android_ui.a.a.u) + com.xunmeng.android_ui.a.a.x;
    private final int f = 4;
    private final int g = 0;
    private final int h = 1;
    private final int i = 2;
    private final int j = 3;
    private List<CombineGroup> k = new ArrayList();
    private LayoutInflater l;
    private ItemFlex m;
    private com.xunmeng.pinduoduo.goods.holder.m n;
    private String o;
    private boolean p;
    private boolean q;
    private int r;
    private boolean s;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0656a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        protected TextView f15654a;
        protected TextView b;
        protected TextView c;
        protected View d;
        private TextView f;
        private int g;
        private NearbyViewWithText h;
        private boolean i;

        public void e(final CombineGroup combineGroup, final com.xunmeng.pinduoduo.goods.holder.m mVar, boolean z, boolean z2, int i) {
            float f;
            MemberInfo memberInfo;
            int i2;
            TextView textView;
            int i3;
            if (combineGroup != null && combineGroup.getGroupType() == 1) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                List<MemberInfo> memberInfoList = combineGroup.getMemberInfoList();
                CollectionUtils.removeNull(memberInfoList);
                if (memberInfoList.isEmpty()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
                    return;
                }
                TextView textView2 = this.f15654a;
                if (z) {
                    f = 15.0f;
                } else {
                    f = 14.0f;
                }
                textView2.setTextSize(1, f);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, combineGroup.getButtonDesc());
                StringBuilder sb = new StringBuilder();
                MemberInfo memberInfo2 = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(memberInfoList, 0);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(memberInfoList) > 1) {
                    memberInfo = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(memberInfoList, 1);
                } else {
                    memberInfo = null;
                }
                if (memberInfo2.isFriend()) {
                    memberInfo = null;
                }
                List<GroupTag> tagList = combineGroup.getTagList();
                CollectionUtils.removeNull(tagList);
                if (!this.i && combineGroup.enableShowTag() && !tagList.isEmpty()) {
                    GroupTag groupTag = (GroupTag) com.xunmeng.pinduoduo.aop_defensor.l.y(tagList, 0);
                    i2 = groupTag.getType();
                    ay.t(this.b, groupTag.getDesc());
                    memberInfo = null;
                } else {
                    this.b.setVisibility(8);
                    i2 = 0;
                }
                if (mVar != null) {
                    mVar.imprGroupTag(i2, combineGroup.getImprTrackList());
                }
                this.h.q(36, 0, 0, false);
                ArrayList arrayList = new ArrayList();
                if (memberInfo2 != null) {
                    arrayList.add(memberInfo2.getAvatar());
                    String nickname = memberInfo2.getNickname();
                    if (memberInfo == null) {
                        i3 = Integer.MAX_VALUE;
                    } else {
                        i3 = this.g;
                    }
                    sb.append(com.xunmeng.pinduoduo.goods.util.q.q(nickname, i3));
                }
                if (memberInfo != null) {
                    arrayList.add(memberInfo.getAvatar());
                    sb.append((char) 12289);
                    sb.append(com.xunmeng.pinduoduo.goods.util.q.q(memberInfo.getNickname(), this.g));
                } else if (z2) {
                    this.h.q(36, 0, 18, false);
                }
                if (!arrayList.isEmpty()) {
                    this.h.o(arrayList, null);
                    this.h.setVisibility(0);
                } else {
                    this.h.setVisibility(8);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f15654a, sb);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.b.a.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073z1", "0");
                        com.xunmeng.pinduoduo.goods.holder.m mVar2 = mVar;
                        if (mVar2 != null) {
                            mVar2.onItemClick(combineGroup);
                        }
                    }
                };
                this.f.setVisibility(combineGroup.isSelfGroup() ? 0 : 8);
                this.c.setOnClickListener(onClickListener);
                this.itemView.setOnClickListener(onClickListener);
                this.itemView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(a.c, 1073741824));
                com.xunmeng.pinduoduo.goods.util.q.k(this.f15654a, textView.getMeasuredWidth());
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073z2", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        }

        public C0656a(View view, boolean z) {
            super(view);
            this.g = 3;
            this.h = (NearbyViewWithText) view.findViewById(R.id.pdd_res_0x7f090539);
            this.f15654a = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0918e0);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091925);
            this.d = view.findViewById(R.id.pdd_res_0x7f090531);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f8);
            this.i = z;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public CountDownView f15657a;
        private TextView d;
        private TextView e;
        private TextView f;
        private TextView g;
        private LinearLayout h;
        private TextView i;
        private NearbyViewWithText j;
        private View k;
        private boolean l;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void c(com.xunmeng.pinduoduo.goods.holder.m mVar, CombineGroup combineGroup, View view) {
            if (mVar != null) {
                mVar.onItemClick(combineGroup);
            }
        }

        public void b(final CombineGroup combineGroup, final com.xunmeng.pinduoduo.goods.holder.m mVar, boolean z, boolean z2, int i) {
            int i2;
            int i3;
            if (combineGroup != null && combineGroup.getGroupType() == 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                if (combineGroup.isSelfGroup()) {
                    this.i.setVisibility(0);
                    this.f15657a.setVisibility(8);
                } else {
                    this.i.setVisibility(8);
                    this.f15657a.setVisibility(0);
                    this.f15657a.d(new CountDownView.b() { // from class: com.xunmeng.pinduoduo.goods.b.a.b.1
                        @Override // com.xunmeng.pinduoduo.goods.widget.CountDownView.b, com.xunmeng.pinduoduo.goods.widget.CountDownView.a
                        public void b() {
                            super.b();
                            if (b.this.f15657a != null) {
                                b.this.f15657a.setVisibility(4);
                            }
                        }
                    }).e(com.xunmeng.pinduoduo.basekit.commonutil.b.b(combineGroup.getExpireTime()));
                }
                List<GroupTag> tagList = combineGroup.getTagList();
                CollectionUtils.removeNull(tagList);
                if (!this.l && combineGroup.enableShowTag() && !tagList.isEmpty()) {
                    GroupTag groupTag = (GroupTag) com.xunmeng.pinduoduo.aop_defensor.l.y(tagList, 0);
                    i2 = groupTag.getType();
                    ay.t(this.f, groupTag.getDesc());
                } else {
                    this.f.setVisibility(8);
                    i2 = 0;
                }
                if (mVar != null) {
                    mVar.imprGroupTag(i2, combineGroup.getImprTrackList());
                }
                if (this.f.getVisibility() == 8) {
                    this.d.setVisibility(0);
                } else {
                    this.d.setVisibility(8);
                }
                View view = this.k;
                if (z2) {
                    i3 = a.b;
                } else {
                    i3 = a.f15653a;
                }
                ay.o(view, i3);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, StringUtil.opt(combineGroup.getNickname(0), ImString.get(R.string.goods_detail_nickname_empty)));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, ImString.format(R.string.goods_detail_count_down_right_tip_local_group, Integer.valueOf(combineGroup.getRequireNum())));
                this.j.o(Collections.singletonList(combineGroup.getAvatar(0)), null);
                View.OnClickListener onClickListener = new View.OnClickListener(mVar, combineGroup) { // from class: com.xunmeng.pinduoduo.goods.b.c

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.goods.holder.m f15661a;
                    private final CombineGroup b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        a.b.c(this.f15661a, this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15661a = mVar;
                        this.b = combineGroup;
                    }
                };
                this.itemView.setOnClickListener(onClickListener);
                this.g.setOnClickListener(onClickListener);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, combineGroup.getButtonDesc());
                this.itemView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(a.c, 1073741824));
                TextView textView = this.e;
                com.xunmeng.pinduoduo.goods.util.q.k(textView, textView.getMeasuredWidth());
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073z0", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        }

        public b(View view, boolean z) {
            super(view);
            NearbyViewWithText nearbyViewWithText = (NearbyViewWithText) view.findViewById(R.id.pdd_res_0x7f090539);
            this.j = nearbyViewWithText;
            nearbyViewWithText.q(36, 0, 0, false);
            this.k = view.findViewById(R.id.pdd_res_0x7f0913e1);
            this.h = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fa5);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091963);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091931);
            this.f15657a = (CountDownView) view.findViewById(R.id.pdd_res_0x7f09055b);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0918e0);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091960);
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091961);
            this.l = z;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        protected TextView f15659a;
        protected TextView b;
        protected TextView c;
        protected View d;
        private NearbyViewWithText f;

        public void e(final CombineGroup combineGroup, final com.xunmeng.pinduoduo.goods.holder.m mVar, boolean z, boolean z2, int i) {
            float f;
            if (combineGroup != null && combineGroup.getGroupType() == 2) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                List<MemberInfo> memberInfoList = combineGroup.getMemberInfoList();
                CollectionUtils.removeNull(memberInfoList);
                if (memberInfoList.isEmpty()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                TextView textView = this.f15659a;
                if (z) {
                    f = 15.0f;
                } else {
                    f = 14.0f;
                }
                textView.setTextSize(1, f);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, combineGroup.getButtonDesc());
                StringBuilder sb = new StringBuilder();
                MemberInfo memberInfo = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(memberInfoList, 0);
                this.f.q(36, 0, 0, false);
                ArrayList arrayList = new ArrayList();
                if (memberInfo != null) {
                    arrayList.add(memberInfo.getAvatar());
                    sb.append(com.xunmeng.pinduoduo.goods.util.q.q(memberInfo.getNickname(), Integer.MAX_VALUE));
                }
                if (z2) {
                    this.f.q(36, 0, 18, false);
                }
                if (!arrayList.isEmpty()) {
                    this.f.o(arrayList, null);
                    this.f.setVisibility(0);
                } else {
                    this.f.setVisibility(8);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f15659a, sb);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.b.a.c.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073yW", "0");
                        com.xunmeng.pinduoduo.goods.holder.m mVar2 = mVar;
                        if (mVar2 != null) {
                            mVar2.onItemClick(combineGroup);
                        }
                    }
                };
                this.c.setOnClickListener(onClickListener);
                this.itemView.setOnClickListener(onClickListener);
                this.itemView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(a.c, 1073741824));
                TextView textView2 = this.f15659a;
                com.xunmeng.pinduoduo.goods.util.q.k(textView2, textView2.getMeasuredWidth());
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073yY", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        }

        public c(View view) {
            super(view);
            this.f = (NearbyViewWithText) view.findViewById(R.id.pdd_res_0x7f090539);
            this.f15659a = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0918e0);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091925);
            this.d = view.findViewById(R.id.pdd_res_0x7f090531);
            this.b.setVisibility(8);
        }
    }

    public void d(List<CombineGroup> list, String str, boolean z, boolean z2, int i) {
        if (list != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) > 0) {
                this.k.clear();
            }
            this.k.addAll(list);
        }
        this.p = z;
        this.q = z2;
        this.o = str;
        this.r = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int e() {
        List<CombineGroup> list = this.k;
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(this.o)) {
            return 1;
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.m.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int positionStart;
        CombineGroup combineGroup;
        int itemViewType = this.m.getItemViewType(i);
        if (itemViewType == 0 && (positionStart = i - this.m.getPositionStart(itemViewType)) < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) && positionStart >= 0 && (combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, positionStart)) != null) {
            return combineGroup.getGroupType();
        }
        return itemViewType;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CombineGroup combineGroup;
        int positionStart = i - this.m.getPositionStart(0);
        if (positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) && positionStart >= 0) {
            combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, positionStart);
        } else {
            combineGroup = null;
        }
        CombineGroup combineGroup2 = combineGroup;
        if (viewHolder instanceof b) {
            ((b) viewHolder).b(combineGroup2, this.n, this.p, this.q, this.r);
        } else if (viewHolder instanceof C0656a) {
            ((C0656a) viewHolder).e(combineGroup2, this.n, this.p, this.q, this.r);
        } else if (viewHolder instanceof c) {
            ((c) viewHolder).e(combineGroup2, this.n, this.p, this.q, this.r);
        } else if (viewHolder instanceof SimpleHolder) {
            ((SimpleHolder) viewHolder).setText(R.id.tv_content, this.o);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (this.l == null) {
            this.l = LayoutInflater.from(viewGroup.getContext());
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return EmptyHolder.create(viewGroup, R.layout.pdd_res_0x7f0c00ad);
                    }
                    return new SimpleHolder(this.l.inflate(R.layout.pdd_res_0x7f0c0770, viewGroup, false));
                }
                return new c(this.l.inflate(R.layout.pdd_res_0x7f0c075c, viewGroup, false));
            }
            return new C0656a(this.l.inflate(R.layout.pdd_res_0x7f0c075c, viewGroup, false), this.s);
        }
        return new b(this.l.inflate(R.layout.pdd_res_0x7f0c0771, viewGroup, false), this.s);
    }

    public a(LayoutInflater layoutInflater, com.xunmeng.pinduoduo.goods.holder.m mVar) {
        ItemFlex itemFlex = new ItemFlex();
        this.m = itemFlex;
        this.p = true;
        this.l = layoutInflater;
        itemFlex.add(0, this.k).add(3, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.goods.b.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).build();
        this.n = mVar;
        this.s = ScreenUtil.getDisplayWidth(layoutInflater.getContext()) < ScreenUtil.dip2px(330.0f);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addItemDecoration(new af());
    }
}
