package com.xunmeng.pinduoduo.timeline.j;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.view.PxqIconSVGView;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.timeline.c.bu;
import com.xunmeng.pinduoduo.timeline.j.a.i;
import com.xunmeng.pinduoduo.timeline.listener.h;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements q {
    private static final int g = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(70.0f);
    public h b;
    private Context h;
    private bu i;
    private ViewStub j;
    private FrameLayout k;
    private View l;
    private boolean m;

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        if (this.b != null) {
            EventTrackSafetyUtils.with(this.h).pageElSn(5651067).click().track();
            this.b.d();
        }
    }

    public void c(boolean z) {
        int i;
        if (!this.m && z) {
            this.j.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.xunmeng.pinduoduo.timeline.j.c

                /* renamed from: a  reason: collision with root package name */
                private final b f23417a;

                @Override // android.view.ViewStub.OnInflateListener
                public void onInflate(ViewStub viewStub, View view) {
                    this.f23417a.f(viewStub, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23417a = this;
                }
            });
            this.j.inflate();
            return;
        }
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
        }
    }

    public void d(RecyclerView recyclerView) {
        if (this.i != null && recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                RecyclerView.ViewHolder findViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition());
                boolean z = true;
                if (findViewHolderForLayoutPosition instanceof i) {
                    int[] iArr = new int[2];
                    findViewHolderForLayoutPosition.itemView.getLocationOnScreen(iArr);
                    if (l.b(iArr, 0) < g) {
                        z = false;
                    }
                    PLog.logD("RecStarFriendController", "refreshView:isFloat=" + z, "0");
                    c(z);
                    return;
                }
                c((!this.i.b() || this.i.c()) ? false : false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean e(View view, MotionEvent motionEvent) {
        if (this.l == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l.setAlpha(1.0f);
            }
        } else {
            this.l.setAlpha(0.5f);
        }
        return false;
    }

    public b(View view, bu buVar, h hVar) {
        this.h = view.getContext();
        this.i = buVar;
        this.b = hVar;
        this.j = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ebe);
    }

    private void n(View view) {
        this.k = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090758);
        this.l = view.findViewById(R.id.pdd_res_0x7f090f33);
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            this.k.setOnClickListener(this);
            this.k.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.j.d

                /* renamed from: a  reason: collision with root package name */
                private final b f23418a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f23418a.e(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23418a = this;
                }
            });
        }
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091bfd);
        PxqIconSVGView pxqIconSVGView = (PxqIconSVGView) view.findViewById(R.id.pdd_res_0x7f091bfe);
        if (pxqIconSVGView != null) {
            pxqIconSVGView.edit().d(-2085340).e(-2085340).b(ImString.get(R.string.app_timeline_new_top_ugc_icon_star_friend_rec_confirm)).g();
        }
        if (textView != null) {
            textView.setTextColor(-2085340);
            l.O(textView, ImString.get(R.string.app_timeline_top_ugc_star_friend_rec_confirm));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(ViewStub viewStub, View view) {
        n(view);
        this.m = true;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return r.b(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        r.a(this, view);
    }
}
