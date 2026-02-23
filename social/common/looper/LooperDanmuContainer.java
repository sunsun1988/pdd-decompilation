package com.xunmeng.pinduoduo.social.common.looper;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.x;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class LooperDanmuContainer extends RecyclerView implements f {
    private b looperDanmuAdapter;
    private c looperDanmuHandler;
    private int state;

    public LooperDanmuContainer(Context context) {
        this(context, null);
    }

    public LooperDanmuContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void init() {
        b bVar = new b();
        this.looperDanmuAdapter = bVar;
        setAdapter(bVar);
        setLayoutManager(new LooperDanmuLayoutManager());
        addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.social.common.looper.LooperDanmuContainer.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                rect.set(ScreenUtil.dip2px(12.0f), 0, 0, 0);
            }
        });
        setOnTouchListener(a.f21851a);
        this.looperDanmuHandler = new c(new WeakReference(this), ScreenUtil.dip2px(40.0f), 60);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause(LifecycleOwner lifecycleOwner) {
        if (this.state == 1) {
            pause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume(LifecycleOwner lifecycleOwner) {
        if (this.state == 2) {
            start();
        }
    }

    public void pause() {
        c cVar = this.looperDanmuHandler;
        if (cVar != null) {
            cVar.c();
            this.state = 2;
        }
    }

    public void resetData(List<User> list) {
        b bVar = this.looperDanmuAdapter;
        if (bVar != null) {
            bVar.c(list);
        }
    }

    public void stop() {
        c cVar = this.looperDanmuHandler;
        if (cVar != null) {
            cVar.c();
            this.state = 0;
        }
    }

    public LooperDanmuContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.state = 0;
        init();
    }

    public void start() {
        ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.PXQ, "LooperDanmuContainer#start") { // from class: com.xunmeng.pinduoduo.social.common.looper.LooperDanmuContainer.2
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                if (LooperDanmuContainer.this.looperDanmuHandler != null && x.a(LooperDanmuContainer.this.getContext()) && LooperDanmuContainer.this.state != 1) {
                    LooperDanmuContainer.this.looperDanmuHandler.b();
                    LooperDanmuContainer.this.state = 1;
                    return false;
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$init$0$LooperDanmuContainer(View view, MotionEvent motionEvent) {
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        stop();
    }
}
