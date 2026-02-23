package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ProductListView extends PDDRecyclerView implements com.xunmeng.pinduoduo.app_base_ui.widget.a {
    protected BaseLoadingListAdapter adapter;
    private a canPullRefreshListener;
    private boolean donotRefresh;
    private boolean dragging;
    float initialX;
    float initialY;
    private boolean isPullRefreshEnabled;
    float lastY;
    protected int loadingHeight;
    long loadingStartTime;
    private boolean mIsWeakRefreshListenerAb;
    private float mLastX;
    private float mLastY;
    protected int maxHeight;
    private b onRefreshHeightChangeListener;
    private OnRefreshListener onRefreshListener;
    private WeakReference<OnRefreshListener> onRefreshListenerRef;
    protected int status;
    protected int touchSlop;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface OnRefreshListener {
        void onPassivePullRefresh(int i);

        void onPullRefresh();

        void onPullRefreshComplete();

        void startAnimation();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        boolean a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void a(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class c implements OnRefreshListener {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<OnRefreshListener> f7012a;

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
        public void onPassivePullRefresh(int i) {
            OnRefreshListener onRefreshListener = this.f7012a.get();
            if (onRefreshListener == null) {
                return;
            }
            onRefreshListener.onPassivePullRefresh(i);
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
        public void onPullRefresh() {
            OnRefreshListener onRefreshListener = this.f7012a.get();
            if (onRefreshListener == null) {
                return;
            }
            onRefreshListener.onPullRefresh();
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
        public void onPullRefreshComplete() {
            OnRefreshListener onRefreshListener = this.f7012a.get();
            if (onRefreshListener == null) {
                return;
            }
            onRefreshListener.onPullRefreshComplete();
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
        public void startAnimation() {
            OnRefreshListener onRefreshListener = this.f7012a.get();
            if (onRefreshListener == null) {
                return;
            }
            onRefreshListener.startAnimation();
        }

        public c(OnRefreshListener onRefreshListener) {
            this.f7012a = new WeakReference<>(onRefreshListener);
        }
    }

    public void stopRefreshInstantly() {
        switchToStatus(4);
    }

    private void switchToStatus(int i) {
        LoadingHeader loadingHeader;
        BaseLoadingListAdapter baseLoadingListAdapter = this.adapter;
        if (baseLoadingListAdapter == null || (loadingHeader = baseLoadingListAdapter.getLoadingHeader()) == null) {
            return;
        }
        int i2 = 0;
        if (i != 1) {
            if (i == 4) {
                i2 = 1;
            }
        } else {
            i2 = this.loadingHeight;
        }
        ViewGroup.LayoutParams layoutParams = loadingHeader.getLayoutParams();
        layoutParams.height = i2;
        loadingHeader.setLayoutParams(layoutParams);
        OnRefreshListener onRefreshListener = getOnRefreshListener();
        if (onRefreshListener != null) {
            onRefreshListener.onPullRefreshComplete();
        }
        setStatus(i);
    }

    protected void animateToStatus(final int i) {
        LoadingHeader loadingHeader;
        BaseLoadingListAdapter baseLoadingListAdapter = this.adapter;
        if (baseLoadingListAdapter == null || (loadingHeader = baseLoadingListAdapter.getLoadingHeader()) == null) {
            return;
        }
        int i2 = 0;
        if (i != 1) {
            if (i == 4) {
                i2 = 1;
            }
        } else {
            i2 = this.loadingHeight;
        }
        int i3 = loadingHeader.getLayoutParams().height;
        com.xunmeng.pinduoduo.app_base_ui.a.a aVar = new com.xunmeng.pinduoduo.app_base_ui.a.a(loadingHeader);
        aVar.a(i3, i2);
        double abs = Math.abs(i3 - i2);
        Double.isNaN(abs);
        int i4 = (int) ((abs * 1.0d) / 3.0d);
        if (i4 < 300) {
            i4 = 300;
        }
        aVar.setDuration(i4);
        aVar.setInterpolator(new DecelerateInterpolator());
        startAnimation(aVar);
        aVar.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                OnRefreshListener onRefreshListener;
                if (i == 4 && (onRefreshListener = ProductListView.this.getOnRefreshListener()) != null) {
                    onRefreshListener.onPullRefreshComplete();
                }
                ProductListView.this.setStatus(i);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (i == 4) {
                    if (ProductListView.this.adapter.getLoadingHeader() != null) {
                        ProductListView.this.adapter.getLoadingHeader().c();
                        ProductListView.this.adapter.getLoadingHeader().setVisibility(8);
                    }
                    OnRefreshListener onRefreshListener = ProductListView.this.getOnRefreshListener();
                    if (onRefreshListener != null) {
                        onRefreshListener.startAnimation();
                    }
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
    }

    public OnRefreshListener getOnRefreshListener() {
        if (this.mIsWeakRefreshListenerAb) {
            WeakReference<OnRefreshListener> weakReference = this.onRefreshListenerRef;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return this.onRefreshListener;
    }

    public void manuallyPullRefresh() {
        final LoadingHeader loadingHeader;
        if (this.status != 4 || (loadingHeader = this.adapter.getLoadingHeader()) == null) {
            return;
        }
        com.xunmeng.pinduoduo.app_base_ui.a.a aVar = new com.xunmeng.pinduoduo.app_base_ui.a.a(loadingHeader);
        aVar.setDuration(300L);
        aVar.a(loadingHeader.getHeight(), this.loadingHeight);
        aVar.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                OnRefreshListener onRefreshListener = ProductListView.this.getOnRefreshListener();
                if (onRefreshListener != null) {
                    onRefreshListener.onPullRefresh();
                }
                ProductListView.this.setStatus(1);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (loadingHeader.getVisibility() == 8) {
                    loadingHeader.setVisibility(0);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        startAnimation(aVar);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        float f;
        a aVar;
        boolean z2 = false;
        if (this.isPullRefreshEnabled && !this.donotRefresh && ((aVar = this.canPullRefreshListener) == null || aVar.a())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return super.onTouchEvent(motionEvent);
        }
        if (shouldTouch()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5 || actionMasked == 6) {
                            this.lastY = -1.0f;
                        }
                    }
                } else {
                    int actionIndex = motionEvent.getActionIndex();
                    if (this.lastY == -1.0f) {
                        this.lastY = motionEvent.getY(actionIndex);
                    }
                    if (this.initialX == -1.0f) {
                        this.initialX = motionEvent.getX(actionIndex);
                        this.initialY = motionEvent.getY(actionIndex);
                    }
                    float x = motionEvent.getX(actionIndex);
                    float y = motionEvent.getY(actionIndex);
                    if (!this.dragging && this.status == 4) {
                        if (y - this.initialY > this.touchSlop) {
                            double d = x - this.initialX;
                            Double.isNaN(d);
                            if (y - f > d * 2.5d) {
                                this.dragging = true;
                                setStatus(2);
                            }
                        }
                    }
                    if (this.dragging && ((i = this.status) == 2 || i == 3)) {
                        refreshLoadingViewHeight(y - this.lastY);
                        z2 = true;
                    }
                    this.lastY = motionEvent.getY(actionIndex);
                    if (z2) {
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
            int i2 = this.status;
            if (i2 != 2 && i2 != 1) {
                if (i2 == 3) {
                    OnRefreshListener onRefreshListener = getOnRefreshListener();
                    if (onRefreshListener != null) {
                        onRefreshListener.onPullRefresh();
                    }
                    animateToStatus(1);
                }
            } else {
                stopRefresh();
            }
            this.initialX = -1.0f;
            this.initialY = -1.0f;
            this.lastY = -1.0f;
            this.dragging = false;
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 1 || actionMasked2 == 3) {
            this.initialX = -1.0f;
            this.initialY = -1.0f;
            this.lastY = -1.0f;
            this.dragging = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void passivePullRefresh(final int i) {
        final LoadingHeader loadingHeader;
        if (this.status != 4 || (loadingHeader = this.adapter.getLoadingHeader()) == null) {
            return;
        }
        com.xunmeng.pinduoduo.app_base_ui.a.a aVar = new com.xunmeng.pinduoduo.app_base_ui.a.a(loadingHeader);
        aVar.setDuration(300L);
        aVar.a(loadingHeader.getHeight(), this.loadingHeight);
        aVar.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                OnRefreshListener onRefreshListener = ProductListView.this.getOnRefreshListener();
                if (onRefreshListener != null) {
                    onRefreshListener.onPassivePullRefresh(i);
                }
                ProductListView.this.setStatus(1);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (loadingHeader.getVisibility() == 8) {
                    loadingHeader.setVisibility(0);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        startAnimation(aVar);
    }

    protected void refreshLoadingViewHeight(float f) {
        double d;
        double d2;
        double d3;
        LoadingHeader loadingHeader = this.adapter.getLoadingHeader();
        if (loadingHeader == null) {
            return;
        }
        if (loadingHeader.getVisibility() == 8) {
            loadingHeader.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = loadingHeader.getLayoutParams();
        int i = layoutParams.height;
        Double.isNaN(i);
        Double.isNaN(this.maxHeight);
        Double.isNaN(f);
        int min = Math.min(Math.max(i + ((int) (d * (1.0d - ((d2 * 1.0d) / d3)))), 1), this.maxHeight);
        int i2 = this.loadingHeight;
        if (min >= i2 && this.status == 2) {
            setStatus(3);
        } else if (min < i2 && this.status == 3) {
            setStatus(2);
        }
        layoutParams.height = min;
        b bVar = this.onRefreshHeightChangeListener;
        if (bVar != null) {
            bVar.a(min);
        }
        loadingHeader.setLayoutParams(layoutParams);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter == null) {
            this.adapter = null;
            super.setAdapter(adapter);
        } else if (adapter instanceof BaseLoadingListAdapter) {
            BaseLoadingListAdapter baseLoadingListAdapter = (BaseLoadingListAdapter) adapter;
            this.adapter = baseLoadingListAdapter;
            baseLoadingListAdapter.setRecyclerView(this);
            super.setAdapter(adapter);
        } else {
            throw new IllegalArgumentException("invalid adapter type");
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.a
    public void setLoadingViewShowEnable(boolean z) {
        BaseLoadingListAdapter baseLoadingListAdapter = this.adapter;
        if (baseLoadingListAdapter != null) {
            baseLoadingListAdapter.showLoadingImg(z);
        }
    }

    public void setOnRefreshListener(OnRefreshListener onRefreshListener) {
        if (this.mIsWeakRefreshListenerAb) {
            this.onRefreshListenerRef = new WeakReference<>(onRefreshListener);
        } else {
            this.onRefreshListener = onRefreshListener;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setStatus(int i) {
        this.status = i;
        updateLoadingStatus();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateLoadingStatus() {
        int i = this.status;
        if (i != 1) {
            if (i == 4 && this.adapter.getLoadingHeader() != null) {
                this.adapter.getLoadingHeader().c();
                return;
            }
            return;
        }
        if (this.adapter.getLoadingHeader() != null) {
            this.adapter.getLoadingHeader().b();
        }
        this.loadingStartTime = System.currentTimeMillis();
    }

    public ProductListView(Context context) {
        super(context);
        this.status = 4;
        this.initialX = -1.0f;
        this.initialY = -1.0f;
        this.lastY = -1.0f;
        boolean z = false;
        this.mIsWeakRefreshListenerAb = (AbTest.instance().isFlowControl("ab_base_ui_weak_refresh_listener_5300", false) || NewAppConfig.debuggable()) ? true : true;
        this.isPullRefreshEnabled = true;
        init();
    }

    public ProductListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.status = 4;
        this.initialX = -1.0f;
        this.initialY = -1.0f;
        this.lastY = -1.0f;
        boolean z = false;
        this.mIsWeakRefreshListenerAb = (AbTest.instance().isFlowControl("ab_base_ui_weak_refresh_listener_5300", false) || NewAppConfig.debuggable()) ? true : true;
        this.isPullRefreshEnabled = true;
        init();
    }

    public ProductListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.status = 4;
        this.initialX = -1.0f;
        this.initialY = -1.0f;
        this.lastY = -1.0f;
        boolean z = false;
        this.mIsWeakRefreshListenerAb = (AbTest.instance().isFlowControl("ab_base_ui_weak_refresh_listener_5300", false) || NewAppConfig.debuggable()) ? true : true;
        this.isPullRefreshEnabled = true;
        init();
    }

    private void init() {
        this.maxHeight = (int) (getContext().getResources().getDisplayMetrics().scaledDensity * 250.0f);
        this.loadingHeight = (int) (getContext().getResources().getDisplayMetrics().scaledDensity * 60.0f);
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private boolean shouldTouch() {
        int[] t;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || this.adapter == null) {
            return false;
        }
        int i = -1;
        if (layoutManager instanceof LinearLayoutManager) {
            i = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            int i2 = Integer.MAX_VALUE;
            for (int i3 : ((StaggeredGridLayoutManager) layoutManager).t(null)) {
                if (i3 != -1 && i3 < i2) {
                    i2 = i3;
                }
            }
            i = i2;
        }
        if (i != 0) {
            return false;
        }
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float abs = Math.abs(this.mLastX - x);
                float abs2 = Math.abs(this.mLastY - y);
                if (abs > this.touchSlop && abs > abs2) {
                    this.donotRefresh = true;
                }
            }
        } else {
            this.donotRefresh = false;
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void stopRefresh() {
        long currentTimeMillis = System.currentTimeMillis();
        int i = this.status;
        if (i != 3 && (i != 1 || currentTimeMillis - this.loadingStartTime >= 800)) {
            animateToStatus(4);
        } else {
            postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.3
                @Override // java.lang.Runnable
                public void run() {
                    ProductListView.this.stopRefresh();
                }
            }, 200L);
        }
    }

    public void setCanPullRefreshListener(a aVar) {
        this.canPullRefreshListener = aVar;
    }

    public void setOnRefreshHeightChangeListener(b bVar) {
        this.onRefreshHeightChangeListener = bVar;
    }

    public void setPullRefreshEnabled(boolean z) {
        this.isPullRefreshEnabled = z;
    }

    public a getCanPullRefreshListener() {
        return this.canPullRefreshListener;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isPullRefreshEnabled() {
        return this.isPullRefreshEnabled;
    }
}
