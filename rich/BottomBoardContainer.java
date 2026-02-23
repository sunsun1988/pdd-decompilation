package com.xunmeng.pinduoduo.rich;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.rich.emoji.EmojiEntity;
import com.xunmeng.pinduoduo.rich.emoji.i;
import com.xunmeng.pinduoduo.rich.emoji.p;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BottomBoardContainer extends FrameLayout implements p {
    private boolean A;
    private volatile boolean C;
    private int D;
    private FrameLayout E;
    private a F;
    private View G;
    private b H;
    private int I;
    private float J;
    private float K;
    private float L;
    private float M;
    private float N;

    /* renamed from: a  reason: collision with root package name */
    Runnable f19919a;
    private RecyclerView y;
    private FrameLayout z;
    private static final int x = ScreenUtil.dip2px(6.0f);
    private static final boolean B = AbTest.instance().isFlowControl("app_rich_enable_skip_empty_des_6500", false);

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void F(String str);

        void G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public boolean f19922a;
        public final List<EmojiEntity.Emoji> b;
        private final boolean i = AbTest.instance().isFlowControl("app_rich_disable_emoji_use_cache_5800", true);
        private final ItemFlex j;

        public void g() {
            this.f19922a = true;
            notifyDataSetChanged();
        }

        public void h() {
            this.f19922a = false;
            notifyDataSetChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 1) {
                return com.xunmeng.pinduoduo.rich.a.c.a(viewGroup);
            }
            if (i == 3) {
                return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c045d, viewGroup, false));
            }
            return com.xunmeng.pinduoduo.rich.a.a.a(viewGroup, BottomBoardContainer.this);
        }

        public b(List<EmojiEntity.Emoji> list) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            ItemFlex itemFlex = new ItemFlex();
            this.j = itemFlex;
            itemFlex.add(3, arrayList).add(1, new ICondition() { // from class: com.xunmeng.pinduoduo.rich.BottomBoardContainer.b.2
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (b.this.b.isEmpty() && b.this.f19922a && BottomBoardContainer.this.A) {
                        return true;
                    }
                    return false;
                }
            }).add(2, new ICondition() { // from class: com.xunmeng.pinduoduo.rich.BottomBoardContainer.b.1
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (b.this.b.isEmpty() && !b.this.f19922a && BottomBoardContainer.this.A) {
                        return true;
                    }
                    return false;
                }
            }).build();
            arrayList.clear();
            if (list != null) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    EmojiEntity.Emoji emoji = (EmojiEntity.Emoji) V.next();
                    if (emoji != null && emoji.valid()) {
                        this.b.add(emoji);
                    } else {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074FN", "0");
                    }
                }
            }
        }

        public void d(List<EmojiEntity.Emoji> list) {
            this.b.clear();
            if (list != null) {
                this.b.addAll(list);
            }
            notifyDataSetChanged();
        }

        public void f(final GridLayoutManager gridLayoutManager) {
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.rich.BottomBoardContainer.b.3
                @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (b.this.getItemViewType(i) != 1 && b.this.getItemViewType(i) != 2) {
                        return 1;
                    }
                    return gridLayoutManager.getSpanCount();
                }
            });
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.j.getCount();
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return this.j.getItemViewType(i);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder instanceof c) {
                ((c) viewHolder).b((EmojiEntity.Emoji) l.y(this.b, i), this.i);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
            super.onViewDetachedFromWindow(viewHolder);
            if (viewHolder instanceof com.xunmeng.pinduoduo.rich.a.c) {
                ((com.xunmeng.pinduoduo.rich.a.c) viewHolder).c();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            super.onViewRecycled(viewHolder);
            if (viewHolder instanceof c) {
                viewHolder.itemView.setAlpha(1.0f);
            }
        }

        public List<EmojiEntity.Emoji> e() {
            return this.b;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class c extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final ImageView c;
        private EmojiEntity.Emoji d;

        public c(View view) {
            super(view);
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
            this.itemView.setOnClickListener(this);
        }

        public void b(EmojiEntity.Emoji emoji, boolean z) {
            this.itemView.setTag(emoji);
            this.d = emoji;
            PLog.logI("BottomBoardContainer", "bindData emoji is " + emoji + ", emojiNoCache is " + z, "0");
            if (emoji.path != null) {
                if (z) {
                    GlideUtils.with(this.itemView.getContext()).load(emoji.path).memoryCache(false).diskCacheStrategy(DiskCacheStrategy.NONE).centerCrop().into(this.c);
                } else {
                    GlideUtils.with(this.itemView.getContext()).load(emoji.path).centerCrop().into(this.c);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BottomBoardContainer.this.F != null) {
                PLog.logI("BottomBoardContainer", "onClick des is " + this.d.desc, "0");
                if (BottomBoardContainer.B && TextUtils.isEmpty(this.d.desc)) {
                    return;
                }
                a aVar = BottomBoardContainer.this.F;
                aVar.F("[" + this.d.desc + "]");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class d extends RecyclerView.OnScrollListener implements com.xunmeng.pinduoduo.widget.nested.a.c {
        private d() {
        }

        private void b(int i) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) BottomBoardContainer.this.y.getLayoutManager();
            if (gridLayoutManager != null && BottomBoardContainer.this.K >= 0.0f && BottomBoardContainer.this.L >= 0.0f && BottomBoardContainer.this.J > 0.0f && BottomBoardContainer.this.M > 0.0f && BottomBoardContainer.this.N > 0.0f) {
                BottomBoardContainer.this.Q(gridLayoutManager, i);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            b(0);
        }

        @Override // com.xunmeng.pinduoduo.widget.nested.a.c
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            b(i2);
        }
    }

    public BottomBoardContainer(Context context) {
        this(context, null);
    }

    public BottomBoardContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean g(View view) {
        this.C = false;
        this.I = 0;
        PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ);
        int i = this.I;
        this.I = i + 1;
        mainHandler.postDelayed(R(i), this.f19919a, 500L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(GridLayoutManager gridLayoutManager, int i) {
        float f;
        if (this.J != 0.0f && this.N != 0.0f) {
            int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            double d2 = (findLastVisibleItemPosition - findFirstVisibleItemPosition) + 1;
            Double.isNaN(d2);
            for (int ceil = ((int) Math.ceil(d2 / 7.0d)) - 1; ceil >= 0; ceil--) {
                int i2 = (ceil * 7) + findFirstVisibleItemPosition;
                int min = Math.min((i2 + 7) - 1, findLastVisibleItemPosition);
                View findViewByPosition = gridLayoutManager.findViewByPosition(min);
                if (findViewByPosition != null) {
                    findViewByPosition.getTop();
                    findViewByPosition.getTranslationY();
                    float bottom = (findViewByPosition.getBottom() + findViewByPosition.getTranslationY()) - i;
                    while (min >= i2) {
                        View findViewByPosition2 = gridLayoutManager.findViewByPosition(min);
                        if (findViewByPosition2 != null) {
                            float left = findViewByPosition2.getLeft() + getTranslationX();
                            float right = findViewByPosition2.getRight() + getTranslationX();
                            float f2 = this.K;
                            if ((left >= f2 && left <= this.L) || (right >= f2 && right <= this.L)) {
                                float f3 = this.M + (this.J - bottom);
                                if (f3 < 0.0f) {
                                    f = 0.0f;
                                } else {
                                    float f4 = this.N;
                                    if (f3 > f4) {
                                        f = 1.0f;
                                    } else {
                                        f = f3 / f4;
                                    }
                                }
                                findViewByPosition2.setAlpha(f);
                            }
                        }
                        min--;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String R(int i) {
        return "BottomBoardContainer#deleteRunnable" + i;
    }

    static /* synthetic */ int k(BottomBoardContainer bottomBoardContainer) {
        int i = bottomBoardContainer.I;
        bottomBoardContainer.I = i + 1;
        return i;
    }

    static /* synthetic */ int m(BottomBoardContainer bottomBoardContainer) {
        int i = bottomBoardContainer.D;
        bottomBoardContainer.D = i + 1;
        return i;
    }

    private void setDeleteView(View view) {
        this.G = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.rich.a

            /* renamed from: a  reason: collision with root package name */
            private final BottomBoardContainer f19928a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f19928a.h(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19928a = this;
            }
        });
        view.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.rich.b

            /* renamed from: a  reason: collision with root package name */
            private final BottomBoardContainer f19930a;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                return this.f19930a.g(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19930a = this;
            }
        });
        view.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.rich.c

            /* renamed from: a  reason: collision with root package name */
            private final BottomBoardContainer f19932a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f19932a.f(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19932a = this;
            }
        });
    }

    public void b() {
        b bVar = this.H;
        if (bVar != null) {
            bVar.d(i.b());
        }
    }

    public void c() {
        View view = this.G;
        if (view != null) {
            view.setEnabled(true);
        }
    }

    public void d() {
        View view = this.G;
        if (view != null) {
            view.setEnabled(false);
            this.C = true;
            ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).removeCallbacks(this.f19919a);
        }
    }

    @Override // com.xunmeng.pinduoduo.rich.emoji.p
    public void e() {
        this.H.g();
        i.n(new i.b() { // from class: com.xunmeng.pinduoduo.rich.BottomBoardContainer.2
            @Override // com.xunmeng.pinduoduo.rich.emoji.i.b
            public void f() {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074FS", "0");
                if (com.xunmeng.pinduoduo.util.a.c(BottomBoardContainer.this.getContext())) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gt", "0");
                } else if (!i.g()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gu", "0");
                    BottomBoardContainer.this.H.h();
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074H3", "0");
                    BottomBoardContainer.this.H.d(i.b());
                }
            }

            @Override // com.xunmeng.pinduoduo.rich.emoji.i.b
            public void g() {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Hy", "0");
                if (com.xunmeng.pinduoduo.util.a.c(BottomBoardContainer.this.getContext())) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074I1", "0");
                } else if (!i.g()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074ID", "0");
                    BottomBoardContainer.this.H.h();
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074J5", "0");
                    BottomBoardContainer.this.H.d(i.b());
                }
            }
        });
    }

    public List<EmojiEntity.Emoji> getEmojiDatas() {
        b bVar = this.H;
        if (bVar == null) {
            return null;
        }
        return bVar.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        a aVar = this.F;
        if (aVar != null) {
            aVar.G();
        }
    }

    public void setAutoFetch(boolean z) {
        this.A = z;
        if (z && i.g()) {
            e();
        }
    }

    public void setEmojiDatas(List<EmojiEntity.Emoji> list) {
        b bVar = this.H;
        if (bVar != null) {
            bVar.d(list);
        }
    }

    public BottomBoardContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.D = 5;
        this.f19919a = new Runnable() { // from class: com.xunmeng.pinduoduo.rich.BottomBoardContainer.1
            @Override // java.lang.Runnable
            public void run() {
                if (BottomBoardContainer.this.C) {
                    return;
                }
                if (BottomBoardContainer.this.F != null) {
                    BottomBoardContainer.this.F.G();
                }
                PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ);
                BottomBoardContainer bottomBoardContainer = BottomBoardContainer.this;
                mainHandler.postDelayed(bottomBoardContainer.R(BottomBoardContainer.k(bottomBoardContainer)), BottomBoardContainer.this.f19919a, Math.max(50, 200 - (BottomBoardContainer.m(BottomBoardContainer.this) * 8)));
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.F);
        this.A = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        O(context);
    }

    private void O(Context context) {
        P(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c045b, this));
    }

    private void P(View view) {
        this.z = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09069f);
        ScrollingWrapperVerticalView scrollingWrapperVerticalView = (ScrollingWrapperVerticalView) view.findViewById(R.id.pdd_res_0x7f0914bd);
        this.y = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f090600);
        IconView iconView = (IconView) view.findViewById(R.id.pdd_res_0x7f090a50);
        this.E = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906c8);
        this.y.addItemDecoration(new f(0, ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(2.0f)));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 7);
        this.y.setLayoutManager(gridLayoutManager);
        b bVar = new b(i.b());
        this.H = bVar;
        bVar.f(gridLayoutManager);
        if (!i.g() && this.A && AbTest.instance().isFlowControl("app_rich_enable_auto_fetch_5430", true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Fd", "0");
            e();
        }
        this.y.setAdapter(this.H);
        setDeleteView(iconView);
        d dVar = new d();
        scrollingWrapperVerticalView.setOnScrollChangeListener(dVar);
        this.y.addOnScrollListener(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean f(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3 || actionMasked == 4) {
            this.D = 5;
            this.C = true;
            ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).removeCallbacks(this.f19919a);
            return false;
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.y.getLayoutManager();
        if (gridLayoutManager == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074FQ", "0");
            return;
        }
        View findViewByPosition = gridLayoutManager.findViewByPosition(gridLayoutManager.findFirstVisibleItemPosition());
        if (findViewByPosition == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074FR", "0");
            return;
        }
        float measuredHeight = findViewByPosition.getMeasuredHeight() / 2.0f;
        this.M = measuredHeight;
        this.N = measuredHeight + x;
        this.K = this.E.getLeft() + this.E.getTranslationX();
        this.L = this.E.getRight() + this.E.getTranslationX();
        float top = this.E.getTop() + this.E.getTranslationY();
        this.J = top;
        if (this.K >= 0.0f && this.L >= 0.0f && top > 0.0f && this.M > 0.0f && this.N > 0.0f) {
            Q(gridLayoutManager, 0);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        FrameLayout frameLayout = this.z;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(i);
        }
    }

    public void setBordContainerHeight(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
        }
    }

    public void setEmojiIconClickListener(a aVar) {
        this.F = aVar;
    }

    public RecyclerView getEmojiRecyclerView() {
        return this.y;
    }
}
