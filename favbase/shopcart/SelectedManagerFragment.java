package com.xunmeng.pinduoduo.favbase.shopcart;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.android_ui.swipe.SwipeItemLayout;
import com.xunmeng.android_ui.swipe.SwipeMenuLayout;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.favbase.FavListNewFragment;
import com.xunmeng.pinduoduo.favbase.SwipeMenuLayoutViewModel;
import com.xunmeng.pinduoduo.favbase.ao;
import com.xunmeng.pinduoduo.favbase.entity.BaseTextItemBean;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.entity.i;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.FavViewModel;
import com.xunmeng.pinduoduo.favbase.n.z;
import com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SelectedManagerFragment extends DialogFragment {

    /* renamed from: a  reason: collision with root package name */
    ao f15236a;
    TextView b;
    RecyclerView c;
    RecyclerView.Adapter d;
    View e;
    boolean f = false;
    ViewTreeObserver.OnGlobalLayoutListener g = new c();
    public FavListModel h;
    private FavViewModel s;
    private int t;
    private boolean u;
    private boolean v;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        LayoutInflater f15239a;
        private final List<d> i = new ArrayList();
        private String j;

        a(List<com.xunmeng.pinduoduo.favbase.model.f> list, String str) {
            this.f15239a = LayoutInflater.from(SelectedManagerFragment.this.getContext());
            this.j = str;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.favbase.model.f fVar = (com.xunmeng.pinduoduo.favbase.model.f) V.next();
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.O());
                while (V2.hasNext()) {
                    SkuInfo skuInfo = (SkuInfo) V2.next();
                    if (skuInfo != null) {
                        this.i.add(new d(fVar, skuInfo));
                    }
                }
                SelectedManagerFragment.this.h.F().observe(SelectedManagerFragment.this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.g

                    /* renamed from: a  reason: collision with root package name */
                    private final SelectedManagerFragment.a f15249a;

                    @Override // android.arch.lifecycle.Observer
                    public void onChanged(Object obj) {
                        this.f15249a.e((SkuInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15249a = this;
                    }
                });
            }
        }

        void c(List<com.xunmeng.pinduoduo.favbase.model.f> list) {
            this.i.clear();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.favbase.model.f fVar = (com.xunmeng.pinduoduo.favbase.model.f) V.next();
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.O());
                while (V2.hasNext()) {
                    SkuInfo skuInfo = (SkuInfo) V2.next();
                    if (skuInfo != null) {
                        this.i.add(new d(fVar, skuInfo));
                    }
                }
                SelectedManagerFragment.this.h.F().observe(SelectedManagerFragment.this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.h

                    /* renamed from: a  reason: collision with root package name */
                    private final SelectedManagerFragment.a f15250a;

                    @Override // android.arch.lifecycle.Observer
                    public void onChanged(Object obj) {
                        this.f15250a.e((SkuInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15250a = this;
                    }
                });
            }
        }

        void d() {
            if (SelectedManagerFragment.this.v) {
                notifyItemChanged(getItemCount() - 1);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void e(SkuInfo skuInfo) {
            if (skuInfo != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.i);
                while (V.hasNext()) {
                    d dVar = (d) V.next();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(dVar.b.getSkuId(), skuInfo.getSkuId())) {
                        int indexOf = this.i.indexOf(dVar);
                        V.remove();
                        notifyItemRemoved(indexOf);
                    }
                }
                if (getItemCount() <= 0) {
                    SelectedManagerFragment.this.i();
                }
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) + (SelectedManagerFragment.this.v ? 1 : 0);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            if (SelectedManagerFragment.this.v && i + 1 >= getItemCount()) {
                return 1;
            }
            return 0;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 0) {
                return new e(this.f15239a.inflate(R.layout.pdd_res_0x7f0c01ee, viewGroup, false));
            }
            return com.xunmeng.pinduoduo.favbase.j.b.a(this.f15239a, viewGroup);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean f(final d dVar, final View view) {
            Context context = view.getContext();
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (fragmentActivity.isFinishing() || !fragmentActivity.getLifecycle().c().isAtLeast(Lifecycle.State.RESUMED)) {
                    return true;
                }
            }
            view.setSelected(true);
            View inflate = this.f15239a.inflate(R.layout.pdd_res_0x7f0c01ec, (ViewGroup) null);
            final PopupWindow popupWindow = new PopupWindow(view.getContext());
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            popupWindow.setWidth(com.xunmeng.pinduoduo.favbase.f.a.Q);
            popupWindow.setHeight(com.xunmeng.pinduoduo.favbase.f.a.D);
            popupWindow.setTouchable(true);
            popupWindow.setClippingEnabled(false);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(true);
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            inflate.findViewById(R.id.pdd_res_0x7f09180b).setOnClickListener(new View.OnClickListener(this, popupWindow, dVar) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.j

                /* renamed from: a  reason: collision with root package name */
                private final SelectedManagerFragment.a f15252a;
                private final PopupWindow b;
                private final SelectedManagerFragment.d c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15252a.h(this.b, this.c, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15252a = this;
                    this.b = popupWindow;
                    this.c = dVar;
                }
            });
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener(view) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.k

                /* renamed from: a  reason: collision with root package name */
                private final View f15253a;

                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    this.f15253a.setSelected(false);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15253a = view;
                }
            });
            popupWindow.setContentView(inflate);
            View findViewById = view.findViewById(R.id.pdd_res_0x7f090611);
            popupWindow.showAsDropDown(findViewById, (findViewById.getWidth() - com.xunmeng.pinduoduo.favbase.f.a.Q) / 2, 0);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(PopupWindow popupWindow, d dVar, View view) {
            if (popupWindow.isShowing()) {
                NewEventTrackerUtils.with(SelectedManagerFragment.this.getContext()).pageElSn(431165).click().track();
                popupWindow.dismiss();
                SelectedManagerFragment.this.f15236a.r().au(SelectedManagerFragment.this.f15236a, dVar.f15241a, dVar.b);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            if (getItemViewType(i) == 0) {
                final d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
                if (viewHolder instanceof e) {
                    ((e) viewHolder).q(dVar.f15241a, dVar.b, new View.OnLongClickListener(this, dVar) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.i

                        /* renamed from: a  reason: collision with root package name */
                        private final SelectedManagerFragment.a f15251a;
                        private final SelectedManagerFragment.d b;

                        @Override // android.view.View.OnLongClickListener
                        public boolean onLongClick(View view) {
                            return this.f15251a.f(this.b, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f15251a = this;
                            this.b = dVar;
                        }
                    }, this.j);
                }
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.favbase.j.b) {
                ((com.xunmeng.pinduoduo.favbase.j.b) viewHolder).b(SelectedManagerFragment.this.h.x().getValue());
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(boolean z, String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        int f15240a;

        c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View view;
            Rect rect = new Rect();
            FragmentActivity activity = SelectedManagerFragment.this.getActivity();
            if (activity != null) {
                activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            }
            if (this.f15240a != 0 && rect.height() > this.f15240a + CommandConfig.VIDEO_DUMP && (view = SelectedManagerFragment.this.getView()) != null) {
                view.clearFocus();
            }
            this.f15240a = rect.height();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    class e extends SimpleHolder {
        private com.xunmeng.pinduoduo.favbase.model.f B;
        private SkuInfo C;

        /* renamed from: a  reason: collision with root package name */
        ConstraintLayout f15242a;
        SwipeMenuLayout b;
        ImageView c;
        TextView d;
        TextView e;
        TextView f;
        TextView g;
        TextView h;
        TextView i;
        SwipeItemLayout j;
        EditText k;
        View l;
        View m;
        View n;

        e(View view) {
            super(view);
            int i;
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b27);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f090148);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091b79);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091b03);
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091119);
            this.k = (EditText) view.findViewById(R.id.pdd_res_0x7f090611);
            this.l = view.findViewById(R.id.pdd_res_0x7f091d46);
            this.m = view.findViewById(R.id.pdd_res_0x7f091d25);
            this.n = view.findViewById(R.id.pdd_res_0x7f09035d);
            this.f15242a = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090465);
            this.b = (SwipeMenuLayout) view.findViewById(R.id.pdd_res_0x7f0915ef);
            this.j = (SwipeItemLayout) view.findViewById(R.id.pdd_res_0x7f090387);
            final Context context = view.getContext();
            if (context instanceof FragmentActivity) {
                SwipeMenuLayoutViewModel swipeMenuLayoutViewModel = (SwipeMenuLayoutViewModel) ViewModelProviders.of((FragmentActivity) context).get(SwipeMenuLayoutViewModel.class);
                SwipeMenuLayout swipeMenuLayout = this.b;
                if (swipeMenuLayout != null) {
                    swipeMenuLayout.setProvider(swipeMenuLayoutViewModel);
                    this.b.setSwipeEnable(com.xunmeng.pinduoduo.favbase.model.h.c(SelectedManagerFragment.this.h.aF()));
                }
            }
            ConstraintLayout constraintLayout = this.f15242a;
            if (constraintLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) constraintLayout.getLayoutParams();
                if (SelectedManagerFragment.this.v) {
                    i = com.xunmeng.pinduoduo.favbase.f.a.R;
                } else {
                    i = com.xunmeng.pinduoduo.favbase.f.a.T;
                }
                layoutParams.height = i;
                this.f15242a.setOnClickListener(new View.OnClickListener(this, context) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.l

                    /* renamed from: a  reason: collision with root package name */
                    private final SelectedManagerFragment.e f15254a;
                    private final Context b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f15254a.A(this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15254a = this;
                        this.b = context;
                    }
                });
            }
            this.j.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.m

                /* renamed from: a  reason: collision with root package name */
                private final SelectedManagerFragment.e f15255a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15255a.y(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15255a = this;
                }
            });
            this.k.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.n

                /* renamed from: a  reason: collision with root package name */
                private final SelectedManagerFragment.e f15256a;

                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(View view2, boolean z) {
                    this.f15256a.x(view2, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15256a = this;
                }
            });
            this.l.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.o

                /* renamed from: a  reason: collision with root package name */
                private final SelectedManagerFragment.e f15257a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15257a.v(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15257a = this;
                }
            });
            this.m.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.p

                /* renamed from: a  reason: collision with root package name */
                private final SelectedManagerFragment.e f15258a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15258a.t(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15258a = this;
                }
            });
        }

        private boolean D(com.xunmeng.pinduoduo.favbase.model.f fVar) {
            List<i.a> list;
            if (!SelectedManagerFragment.this.v) {
                return false;
            }
            this.i.setVisibility(8);
            this.e.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.m.getLayoutParams();
            layoutParams.bottomToBottom = R.id.pdd_res_0x7f091a6f;
            com.xunmeng.pinduoduo.favbase.entity.i iVar = fVar.M;
            if (iVar != null && (list = iVar.c) != null && !list.isEmpty()) {
                List<BaseTextItemBean> list2 = null;
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (true) {
                    if (!V.hasNext()) {
                        break;
                    }
                    i.a aVar = (i.a) V.next();
                    SkuInfo skuInfo = this.C;
                    if (skuInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R(skuInfo.getSkuId(), aVar.f15068a)) {
                        com.xunmeng.pinduoduo.favbase.entity.a aVar2 = aVar.b;
                        if (aVar2 != null && !aVar2.c().isEmpty()) {
                            list2 = aVar2.c();
                        }
                    }
                }
                if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == 3) {
                    this.e.setVisibility(0);
                    com.xunmeng.pinduoduo.favbase.n.k.g(this.e, (BaseTextItemBean) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 0), 13);
                    com.xunmeng.pinduoduo.favbase.n.k.g(this.g, (BaseTextItemBean) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 1), 13);
                    com.xunmeng.pinduoduo.favbase.n.k.g(this.h, (BaseTextItemBean) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 2), 17);
                    this.i.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, ImString.format(R.string.app_favorite_ori_price_v2, SourceReFormat.regularReFormatPrice(this.C.skuPrice * this.C.amount)));
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.h.getLayoutParams();
                    layoutParams2.bottomToBottom = -1;
                    layoutParams2.topToBottom = R.id.pdd_res_0x7f091b79;
                    layoutParams2.topMargin = com.xunmeng.pinduoduo.favbase.f.a.h;
                    layoutParams.bottomToBottom = R.id.pdd_res_0x7f091119;
                    return true;
                }
            }
            return false;
        }

        private void E(com.xunmeng.pinduoduo.favbase.model.f fVar) {
            String str;
            SkuInfo skuInfo = this.C;
            if (skuInfo != null) {
                str = skuInfo.getSkuThumbUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            if (TextUtils.isEmpty(str)) {
                str = fVar.k;
                if (TextUtils.isEmpty(str)) {
                    str = fVar.j;
                }
            }
            if (!str.isEmpty()) {
                GlideUtils.with(this.c.getContext()).hd(true).isWebp(true).load(str).transform(new com.xunmeng.android_ui.transforms.d(SelectedManagerFragment.this.getContext(), com.xunmeng.pinduoduo.favbase.f.a.f, -328966)).build().into(this.c);
            } else {
                this.c.setImageDrawable(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void A(Context context, View view) {
            com.xunmeng.pinduoduo.favbase.model.f fVar = this.B;
            if (fVar != null) {
                fVar.am(context);
            }
        }

        void p() {
            try {
                this.B.ar(SelectedManagerFragment.this.getContext(), SelectedManagerFragment.this.getDialog().getWindow(), com.xunmeng.pinduoduo.basekit.commonutil.b.b(this.k.getText().toString()), this.C, SelectedManagerFragment.this.f15236a.r(), SelectedManagerFragment.this.s, new b(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.q
                    private final SelectedManagerFragment.e b;

                    @Override // com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment.b
                    public void a(boolean z, String str) {
                        this.b.s(z, str);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            } catch (NumberFormatException unused) {
            }
        }

        void q(com.xunmeng.pinduoduo.favbase.model.f fVar, SkuInfo skuInfo, View.OnLongClickListener onLongClickListener, String str) {
            int i;
            int i2;
            this.B = fVar;
            this.C = skuInfo;
            ConstraintLayout constraintLayout = this.f15242a;
            if (constraintLayout != null) {
                constraintLayout.setOnLongClickListener(onLongClickListener);
            }
            E(fVar);
            boolean z = SelectedManagerFragment.this.v;
            String str2 = null;
            String str3 = com.pushsdk.a.d;
            if (z) {
                this.d.setSingleLine();
                String str4 = fVar.c;
                if (!TextUtils.isEmpty(fVar.d)) {
                    str4 = fVar.d;
                }
                if (str4 != null) {
                    if (this.d.getPaint().measureText(str4) > SelectedManagerFragment.this.t) {
                        String a2 = z.a(this.d.getPaint(), str4, SelectedManagerFragment.this.t);
                        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, a2)) {
                            str4 = a2;
                        }
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, str4);
                }
                this.d.setEllipsize(null);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, fVar.c);
                this.d.setEllipsize(TextUtils.TruncateAt.END);
                this.d.setMaxLines(2);
            }
            long j = 0;
            if (skuInfo != null) {
                str3 = skuInfo.getSkuText();
                if (SelectedManagerFragment.this.v) {
                    j = skuInfo.amount * skuInfo.skuPrice;
                } else {
                    j = skuInfo.skuPrice;
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, str3);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f.getLayoutParams();
            if (SelectedManagerFragment.this.v) {
                i = com.xunmeng.pinduoduo.favbase.f.a.h;
            } else {
                i = -com.xunmeng.pinduoduo.favbase.f.a.d;
            }
            layoutParams.topMargin = i;
            if (!D(fVar)) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.h.getLayoutParams();
                layoutParams2.bottomToBottom = R.id.pdd_res_0x7f090b27;
                layoutParams2.topToBottom = -1;
                layoutParams2.topMargin = 0;
                if (SelectedManagerFragment.this.v) {
                    this.g.setTextColor(-2085340);
                    this.h.setTextColor(-2085340);
                } else {
                    this.g.setTextColor(SelectedManagerFragment.this.getResources().getColor(R.color.pdd_res_0x7f060361));
                    this.h.setTextColor(SelectedManagerFragment.this.getResources().getColor(R.color.pdd_res_0x7f060361));
                }
                this.g.setTextSize(1, 15.0f);
                this.h.setTextSize(1, 15.0f);
                if (com.xunmeng.pinduoduo.favbase.n.a.w() && skuInfo != null && com.xunmeng.pinduoduo.favbase.model.h.a(str) && (i2 = (int) skuInfo.amount) >= 2) {
                    str2 = ImString.getString(R.string.app_favorite_total_pieces, Integer.valueOf(i2)) + ImString.getString((int) R.string.rmb);
                }
                if (TextUtils.isEmpty(str2)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, ImString.getString((int) R.string.rmb));
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, str2);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, SourceReFormat.regularReFormatPrice(j));
            }
            r(fVar);
        }

        void r(com.xunmeng.pinduoduo.favbase.model.f fVar) {
            long j;
            long j2;
            long j3;
            boolean z;
            SkuInfo skuInfo = this.C;
            if (skuInfo != null) {
                j = skuInfo.amount;
                j2 = this.C.skuQuantity;
                j3 = fVar.as(this.C.skuPrice);
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            this.k.setText(String.valueOf(j));
            View view = this.l;
            boolean z2 = true;
            if (j > 0) {
                z = true;
            } else {
                z = false;
            }
            view.setEnabled(z);
            this.m.setActivated((j >= j2 || j >= j3 || j >= fVar.E) ? false : false);
            if (j == 0) {
                SelectedManagerFragment.this.i();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void s(boolean z, String str) {
            if (z) {
                r(this.B);
            } else if (TextUtils.isEmpty(str)) {
                r(this.B);
            } else {
                Dialog dialog = SelectedManagerFragment.this.getDialog();
                if (dialog != null) {
                    ActivityToastUtil.showActivityToastWithWindow(SelectedManagerFragment.this.getActivity(), dialog.getWindow(), str);
                } else {
                    ActivityToastUtil.showActivityToast(SelectedManagerFragment.this.getActivity(), str);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void u(boolean z, String str) {
            if (z) {
                r(this.B);
            } else if (!this.m.isActivated()) {
            } else {
                if (TextUtils.isEmpty(str)) {
                    r(this.B);
                    return;
                }
                Dialog dialog = SelectedManagerFragment.this.getDialog();
                if (dialog != null) {
                    ActivityToastUtil.showActivityToastWithWindow(SelectedManagerFragment.this.getActivity(), dialog.getWindow(), str);
                } else {
                    ActivityToastUtil.showActivityToast(SelectedManagerFragment.this.getActivity(), str);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void w(boolean z, String str) {
            if (z) {
                r(this.B);
            } else if (TextUtils.isEmpty(str)) {
                r(this.B);
            } else {
                Dialog dialog = SelectedManagerFragment.this.getDialog();
                if (dialog != null) {
                    ActivityToastUtil.showActivityToastWithWindow(SelectedManagerFragment.this.getActivity(), dialog.getWindow(), str);
                } else {
                    ActivityToastUtil.showActivityToast(SelectedManagerFragment.this.getActivity(), str);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void x(View view, boolean z) {
            if (!z) {
                p();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void z(boolean z, String str) {
            if (z) {
                r(this.B);
            } else if (TextUtils.isEmpty(str)) {
                r(this.B);
            } else {
                Dialog dialog = SelectedManagerFragment.this.getDialog();
                if (dialog != null) {
                    ActivityToastUtil.showActivityToastWithWindow(SelectedManagerFragment.this.getActivity(), dialog.getWindow(), str);
                } else {
                    ActivityToastUtil.showActivityToast(SelectedManagerFragment.this.getActivity(), str);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void t(View view) {
            if (aa.a()) {
                return;
            }
            NewEventTrackerUtils.with(SelectedManagerFragment.this.getContext()).pageElSn(431164).append("changevalue", 1).click().track();
            this.B.ar(SelectedManagerFragment.this.getContext(), SelectedManagerFragment.this.getDialog().getWindow(), this.C.amount + 1, this.C, SelectedManagerFragment.this.f15236a.r(), SelectedManagerFragment.this.s, new b(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.r
                private final SelectedManagerFragment.e b;

                @Override // com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment.b
                public void a(boolean z, String str) {
                    this.b.u(z, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void v(View view) {
            if (aa.a()) {
                return;
            }
            NewEventTrackerUtils.with(SelectedManagerFragment.this.getContext()).pageElSn(431164).append("changevalue", 0).click().track();
            this.B.ar(SelectedManagerFragment.this.getContext(), SelectedManagerFragment.this.getDialog().getWindow(), this.C.amount - 1, this.C, SelectedManagerFragment.this.f15236a.r(), SelectedManagerFragment.this.s, new b(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.s
                private final SelectedManagerFragment.e b;

                @Override // com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment.b
                public void a(boolean z, String str) {
                    this.b.w(z, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void y(View view) {
            if (aa.a()) {
                return;
            }
            this.B.ar(SelectedManagerFragment.this.getContext(), SelectedManagerFragment.this.getDialog().getWindow(), 0L, this.C, SelectedManagerFragment.this.f15236a.r(), SelectedManagerFragment.this.s, new b(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.t
                private final SelectedManagerFragment.e b;

                @Override // com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment.b
                public void a(boolean z, String str) {
                    this.b.z(z, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        com.xunmeng.pinduoduo.favbase.model.f f15241a;
        SkuInfo b;

        d(com.xunmeng.pinduoduo.favbase.model.f fVar, SkuInfo skuInfo) {
            this.f15241a = fVar;
            this.b = skuInfo;
        }
    }

    public void i() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (getContext() == null) {
            return;
        }
        this.e.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.pdd_res_0x7f010043));
        if (getDialog().getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getDialog().getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(250L);
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    SelectedManagerFragment.this.f15236a.u();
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
            ofFloat.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        this.f15236a.t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str, Long l) {
        int i;
        if (l != null) {
            if (FavListModel.aw(str) <= 10) {
                EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(getContext());
                if (this.u) {
                    i = 4085362;
                } else {
                    i = 431162;
                }
                with.pageElSn(i).append("selectedamount", FavListModel.aa(str).size()).impr().track();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, ImString.format(R.string.app_favorite_selected_fragment_title, Integer.valueOf(FavListModel.aw(str))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(com.xunmeng.pinduoduo.favbase.entity.b bVar) {
        ((a) this.d).d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(String str, Boolean bool) {
        if (bool != null) {
            a aVar = (a) this.d;
            ArrayList arrayList = new ArrayList(FavListModel.aa(str).values());
            Collections.reverse(arrayList);
            aVar.c(arrayList);
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        com.xunmeng.pinduoduo.aop_defensor.o oVar = new com.xunmeng.pinduoduo.aop_defensor.o(getActivity(), getTheme()) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment.1
            {
                com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
            }

            @Override // android.app.Dialog, android.view.Window.Callback
            public boolean dispatchKeyEvent(KeyEvent keyEvent) {
                FragmentActivity activity;
                if (keyEvent.getKeyCode() == 4 && (activity = SelectedManagerFragment.this.getActivity()) != null) {
                    return activity.dispatchKeyEvent(keyEvent);
                }
                return super.dispatchKeyEvent(keyEvent);
            }
        };
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment$1");
        Window window = oVar.getWindow();
        if (window != null) {
            window.setFlags(32, 32);
            window.setLayout(-1, this.f15236a.v());
            window.setGravity(48);
            if (Build.VERSION.SDK_INT >= 21) {
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(getResources().getColor(R.color.pdd_res_0x7f06011a));
            }
        }
        return oVar;
    }

    public SelectedManagerFragment() {
        setRetainInstance(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        NewEventTrackerUtils.with(getContext()).click().pageElSn(4085363).track();
        this.f15236a.r().at();
        this.f15236a.t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        NewEventTrackerUtils.with(getContext()).pageElSn(431163).click().track();
        this.f15236a.t();
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ao aoVar = (ao) getParentFragment();
        this.f15236a = aoVar;
        this.v = aoVar instanceof FavListNewFragment;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.pdd_res_0x7f110237);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c01ed, viewGroup, false);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getWindow().getDecorView().getViewTreeObserver().removeGlobalOnLayoutListener(this.g);
        }
        super.onDestroyView();
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.t = ScreenUtil.getDisplayWidth(view.getContext()) - com.xunmeng.pinduoduo.favbase.f.a.U;
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090470);
        this.e = findViewById;
        findViewById.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.pdd_res_0x7f010042));
        if (getDialog().getWindow() != null) {
            getDialog().getWindow().getDecorView().startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.pdd_res_0x7f010041));
        }
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091b37);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091442);
        this.c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.c.setItemAnimator(null);
        final String y = this.f15236a.y();
        ArrayList arrayList = new ArrayList(FavListModel.aa(y).values());
        Collections.reverse(arrayList);
        this.h = (FavListModel) ViewModelProviders.of(requireActivity()).get(FavListModel.class);
        this.s = (FavViewModel) ViewModelProviders.of(requireActivity()).get(FavViewModel.class);
        a aVar = new a(arrayList, y);
        this.d = aVar;
        this.c.setAdapter(aVar);
        this.c.addItemDecoration(new com.xunmeng.pinduoduo.favbase.view.a(this.d));
        this.h.G().observe(this, new Observer(this, y) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.a

            /* renamed from: a  reason: collision with root package name */
            private final SelectedManagerFragment f15243a;
            private final String b;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15243a.o(this.b, (Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15243a = this;
                this.b = y;
            }
        });
        this.h.x().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.b

            /* renamed from: a  reason: collision with root package name */
            private final SelectedManagerFragment f15244a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15244a.n((com.xunmeng.pinduoduo.favbase.entity.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15244a = this;
            }
        });
        this.h.w().observe(this, new Observer(this, y) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.c

            /* renamed from: a  reason: collision with root package name */
            private final SelectedManagerFragment f15245a;
            private final String b;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15245a.m(this.b, (Long) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15245a = this;
                this.b = y;
            }
        });
        view.findViewById(R.id.pdd_res_0x7f091cd0).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.d

            /* renamed from: a  reason: collision with root package name */
            private final SelectedManagerFragment f15246a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15246a.l(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15246a = this;
            }
        });
        view.findViewById(R.id.pdd_res_0x7f091cbd).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.e

            /* renamed from: a  reason: collision with root package name */
            private final SelectedManagerFragment f15247a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15247a.k(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15247a = this;
            }
        });
        view.findViewById(R.id.pdd_res_0x7f0917a0).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.shopcart.f

            /* renamed from: a  reason: collision with root package name */
            private final SelectedManagerFragment f15248a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15248a.j(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15248a = this;
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this.g);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
