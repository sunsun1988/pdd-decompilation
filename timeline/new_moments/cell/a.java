package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.os.Parcelable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.c.a;
import com.xunmeng.pinduoduo.timeline.entity.trackable.AddFriendItemTrackable;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.a> implements IViewHolderLifecycle, a.InterfaceC0903a {
    public static com.android.efix.a f;
    public static Map<String, Parcelable> g = new HashMap();
    private boolean P;
    private final TextView p;
    private final FlexibleIconView q;
    private final RecyclerView r;
    private final com.xunmeng.pinduoduo.timeline.c.a s;
    private final LinearLayoutManager t;

    private String Q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 23575);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(k.f24117a).h(l.f24134a).j(com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.a.InterfaceC0903a
    public void a(AddFriendItemTrackable addFriendItemTrackable) {
        com.xunmeng.pinduoduo.timeline.new_moments.c.a aVar;
        int i;
        if (com.android.efix.d.c(new Object[]{addFriendItemTrackable}, this, f, false, 23554).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f h = com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(r.f24241a);
        String str = com.pushsdk.a.d;
        String str2 = (String) h.j(com.pushsdk.a.d);
        String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(s.f24242a).h(t.f24243a).j(com.pushsdk.a.d);
        if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
            aVar = (com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y;
        } else {
            aVar = null;
        }
        FriendInfo friendInfo = (FriendInfo) addFriendItemTrackable.t;
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(8815218);
        if (friendInfo != null) {
            str = friendInfo.getScid();
        }
        EventTrackSafetyUtils.Builder appendSafely = pageElSn.appendSafely("scid", str).appendSafely("friend_index", (Object) Integer.valueOf(addFriendItemTrackable.getPosition()));
        if (aVar != null) {
            i = aVar.cb(str2, str3);
        } else {
            i = -1;
        }
        appendSafely.appendSafely("index", (Object) Integer.valueOf(i)).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.a.InterfaceC0903a
    public void b(int i, FriendInfo friendInfo) {
        com.xunmeng.pinduoduo.timeline.new_moments.c.a aVar;
        int i2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), friendInfo}, this, f, false, 23555).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f h = com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(u.f24244a);
        String str = com.pushsdk.a.d;
        String str2 = (String) h.j(com.pushsdk.a.d);
        String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(v.f24245a).h(w.f24246a).j(com.pushsdk.a.d);
        if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
            aVar = (com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y;
        } else {
            aVar = null;
        }
        EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(8815218).appendSafely("friend_index", (Object) Integer.valueOf(i));
        if (friendInfo != null) {
            str = friendInfo.getScid();
        }
        EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("scid", str);
        if (aVar != null) {
            i2 = aVar.cb(str2, str3);
        } else {
            i2 = -1;
        }
        appendSafely2.appendSafely("index", (Object) Integer.valueOf(i2)).click().track();
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.a.InterfaceC0903a
    public void c(FriendInfo friendInfo) {
        com.xunmeng.pinduoduo.timeline.new_moments.c.a aVar;
        int i;
        if (com.android.efix.d.c(new Object[]{friendInfo}, this, f, false, 23559).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f h = com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(d.f23957a);
        String str = com.pushsdk.a.d;
        String str2 = (String) h.j(com.pushsdk.a.d);
        String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(e.f23985a).h(f.f24008a).j(com.pushsdk.a.d);
        if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
            aVar = (com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y;
        } else {
            aVar = null;
        }
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(8815219);
        if (friendInfo != null) {
            str = friendInfo.getScid();
        }
        EventTrackSafetyUtils.Builder appendSafely = pageElSn.appendSafely("scid", str).appendSafely("friend_index", (Object) Integer.valueOf(getAdapterPosition()));
        if (aVar != null) {
            i = aVar.cb(str2, str3);
        } else {
            i = -1;
        }
        appendSafely.appendSafely("index", (Object) Integer.valueOf(i)).click().track();
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: h */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.b.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f, false, 23562).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076iu", "0");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, ImString.getString((int) R.string.app_timeline_add_friends_horizontal_scroll_title));
        this.s.b(aVar.g());
        final Parcelable parcelable = (Parcelable) com.xunmeng.pinduoduo.aop_defensor.l.h(g, Q());
        if (parcelable != null) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.r).h(g.f24024a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(parcelable) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.h
                private final Parcelable b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((RecyclerView.LayoutManager) obj).onRestoreInstanceState(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = parcelable;
                }
            });
        } else {
            this.r.scrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f, false, 23569).f1422a) {
            return;
        }
        String Q = Q();
        Parcelable parcelable = (Parcelable) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.r).h(i.f24066a).h(j.f24094a).j(null);
        if (parcelable != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(g, Q, parcelable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(Lifecycle lifecycle) {
        lifecycle.a(new DefaultLifecycleObserver() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.AddFriendsHorizontalScrollCell$3
            public static com.android.efix.a efixTag;

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onCreate(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 23542).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.a(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onDestroy(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 23540).f1422a) {
                    return;
                }
                a.g.clear();
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onPause(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 23547).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.d(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onResume(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 23545).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.c(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onStart(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 23543).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.b(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onStop(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 23550).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.e(this, lifecycleOwner);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view, View view2) {
        com.xunmeng.pinduoduo.social.common.util.bk.b(100, 3);
        EventTrackSafetyUtils.with(view.getContext()).pageElSn(8815220).click().track();
        if (TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(m.f24152a).j(com.pushsdk.a.d), "tl_friend_rec_optimize")) {
            if (this.y != null) {
                this.y.i(100);
            }
        } else if (this.y != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("broadcast_sn", com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.b.a) this.i).h(o.f24190a).h(p.f24214a).j(com.pushsdk.a.d));
            } catch (Exception e) {
                PLog.e("ModuleAddFriendsHorizontalScrollCell", "clickClose", e);
            }
            this.y.h(SectionEvent.obtain("cell_action_remove_add_friends_horizontal_scroll", jSONObject));
        }
    }

    public a(final View view) {
        super(view);
        RecyclerView al;
        this.p = (TextView) view.findViewById(R.id.tv_title);
        FlexibleIconView flexibleIconView = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090674);
        this.q = flexibleIconView;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091445);
        this.r = recyclerView;
        com.xunmeng.pinduoduo.timeline.c.a aVar = new com.xunmeng.pinduoduo.timeline.c.a(recyclerView, this);
        this.s = aVar;
        final android.support.v7.widget.aa aaVar = new android.support.v7.widget.aa(view.getContext()) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.a.1
            @Override // android.support.v7.widget.aa
            public float j(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // android.support.v7.widget.aa
            public int m() {
                return -1;
            }
        };
        final Context context = view.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.a_5$2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23887a;

            @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public void smoothScrollToPosition(RecyclerView recyclerView2, RecyclerView.State state, int i) {
                if (com.android.efix.d.c(new Object[]{recyclerView2, state, new Integer(i)}, this, f23887a, false, 23556).f1422a) {
                    return;
                }
                aaVar.u(i);
                startSmoothScroll(aaVar);
            }
        };
        this.t = linearLayoutManager;
        recyclerView.setAdapter(aVar);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addItemDecoration(new com.xunmeng.pinduoduo.timeline.f.a());
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(recyclerView, aVar, aVar);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        ImpressionTracker impressionTracker = new ImpressionTracker(childRecyclerViewTrackableManager);
        ChildRecyclerViewTrackableStateManager childRecyclerViewTrackableStateManager = new ChildRecyclerViewTrackableStateManager();
        if ((this.v instanceof BaseSocialFragment) && (al = ((BaseSocialFragment) this.v).al()) != null) {
            childRecyclerViewTrackableStateManager.init(impressionTracker, recyclerView, al, this.v);
        }
        recyclerView.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.b

            /* renamed from: a  reason: collision with root package name */
            private final a f23910a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f23910a.o(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23910a = this;
            }
        });
        flexibleIconView.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.c

            /* renamed from: a  reason: collision with root package name */
            private final a f23936a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23936a.n(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23936a = this;
                this.b = view;
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.v).h(n.f24170a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.q
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.m((Lifecycle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean o(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && action != 2) {
            if (action == 3 || action == 1) {
                if (this.P) {
                    com.xunmeng.pinduoduo.social.common.util.bk.b(100, 1);
                }
                this.P = false;
            }
        } else {
            this.P = true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
    }
}
