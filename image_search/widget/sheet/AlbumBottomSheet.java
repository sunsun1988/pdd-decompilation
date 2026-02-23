package com.xunmeng.pinduoduo.image_search.widget.sheet;

import android.arch.lifecycle.Lifecycle;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.support.design.widget.CoordinatorLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.image_search.a.a;
import com.xunmeng.pinduoduo.image_search.a.b;
import com.xunmeng.pinduoduo.image_search.widget.sheet.AlbumBottomSheet;
import com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior;
import com.xunmeng.pinduoduo.ui.widget.LimitedRecyclerView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AlbumBottomSheet extends CoordinatorLayout implements View.OnClickListener, AlbumMediaLoadService.a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f16614a = ScreenUtil.getDisplayHeight() - ScreenUtil.dip2px(44.0f);
    public static int b = ScreenUtil.getDisplayHeight() / 4;
    RecyclerView.i F;
    private TextView aA;
    private TextView aB;
    private LinearLayout aC;
    private TextView aD;
    private View aE;
    private View aF;
    private boolean aG;
    private PopupWindow aH;
    private CustomBottomSheetBehavior.a aI;
    private IconSVGView aJ;
    private IconSVGView aK;
    private com.xunmeng.pinduoduo.app_album_resource.entity.b aL;
    private TextView aM;
    private View aN;
    private View aO;
    private b aP;
    private boolean aQ;
    private String aR;
    private String aS;
    private com.xunmeng.pinduoduo.image_search.widget.sheet.footprint.c aT;
    private int aU;
    private String aV;
    private String aW;
    private final AlbumMediaLoadService au;
    private CustomBottomSheetBehavior av;
    private RecyclerView aw;
    private LimitedRecyclerView ax;
    private com.xunmeng.pinduoduo.image_search.a.b ay;
    private com.xunmeng.pinduoduo.image_search.a.a az;
    k c;
    View d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.widget.sheet.AlbumBottomSheet$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements TabLayout.b {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
        public void onTabSelected(TabLayout.d dVar) {
            if (TextUtils.equals(String.valueOf(dVar.c()), "my_album")) {
                if (AlbumBottomSheet.this.c != null) {
                    AlbumBottomSheet.this.c.j();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(AlbumBottomSheet.this.aN, 0);
                if (AlbumBottomSheet.this.aT != null) {
                    AlbumBottomSheet.this.aT.k();
                }
                EventTrackSafetyUtils.with(AlbumBottomSheet.this.getContext()).pageElSn(5530504).click().track();
            } else if (TextUtils.equals(String.valueOf(dVar.c()), "recent_search")) {
                EventTrackSafetyUtils.with(AlbumBottomSheet.this.getContext()).pageElSn(329366).click().track();
                if (AlbumBottomSheet.this.c == null) {
                    AlbumBottomSheet albumBottomSheet = AlbumBottomSheet.this;
                    albumBottomSheet.c = new k(albumBottomSheet.aO, AlbumBottomSheet.this.aR, AlbumBottomSheet.this.d);
                    AlbumBottomSheet.this.c.m(AlbumBottomSheet.this.aV);
                    AlbumBottomSheet.this.c.n(AlbumBottomSheet.this.aW);
                    AlbumBottomSheet.this.c.g(AlbumBottomSheet.this.aS);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(AlbumBottomSheet.this.aN, 8);
                AlbumBottomSheet.this.c.h(AlbumBottomSheet.this.aQ);
                if (AlbumBottomSheet.this.aT != null) {
                    AlbumBottomSheet.this.aT.k();
                }
            } else if (TextUtils.equals(String.valueOf(dVar.c()), "footprint")) {
                if (AlbumBottomSheet.this.c != null) {
                    AlbumBottomSheet.this.c.j();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(AlbumBottomSheet.this.aN, 8);
                if (AlbumBottomSheet.this.aT == null) {
                    AlbumBottomSheet albumBottomSheet2 = AlbumBottomSheet.this;
                    albumBottomSheet2.aT = new com.xunmeng.pinduoduo.image_search.widget.sheet.footprint.c(albumBottomSheet2.aO, AlbumBottomSheet.this.aR, AlbumBottomSheet.this.d);
                    AlbumBottomSheet.this.aT.o(AlbumBottomSheet.this.aS);
                    AlbumBottomSheet.this.aT.q(AlbumBottomSheet.this.aW);
                    AlbumBottomSheet.this.aT.p(AlbumBottomSheet.this.aV);
                }
                EventTrackSafetyUtils.with(AlbumBottomSheet.this.getContext()).pageElSn(5803280).click().track();
                AlbumBottomSheet.this.aT.h(AlbumBottomSheet.this.aQ);
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_image_search_sheet_tag_change_listener_5920", true)) {
                final String valueOf = String.valueOf(dVar.c());
                PLog.logI("AlbumBottomSheet", "sheet tag changed:" + valueOf, "0");
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(AlbumBottomSheet.this.aP, new com.xunmeng.pinduoduo.chat.api.foundation.c(valueOf) { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.f

                    /* renamed from: a  reason: collision with root package name */
                    private final String f16626a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((AlbumBottomSheet.b) obj).a(this.f16626a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16626a = valueOf;
                    }
                });
            }
        }

        @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
        public void onTabReselected(TabLayout.d dVar) {
        }

        @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
        public void onTabUnselected(TabLayout.d dVar) {
        }

        @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
        public void onTabSelected(TabLayout.d dVar, boolean z, boolean z2) {
            com.xunmeng.android_ui.tablayout.g.b(this, dVar, z, z2);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.widget.sheet.AlbumBottomSheet$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 extends CustomBottomSheetBehavior.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f16617a;

        AnonymousClass3(a aVar) {
            this.f16617a = aVar;
        }

        @Override // com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.a
        public void c(View view, int i) {
            if (AlbumBottomSheet.this.aG && i == 3) {
                Context context = AlbumBottomSheet.this.getContext();
                if (!(context instanceof FragmentActivity)) {
                    return;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (fragmentActivity.getLifecycle().c().isAtLeast(Lifecycle.State.RESUMED) && !fragmentActivity.isFinishing()) {
                    if (AlbumBottomSheet.this.aH != null) {
                        AlbumBottomSheet.this.aH.showAsDropDown(AlbumBottomSheet.this.aE, 0, -ScreenUtil.dip2px(44.0f));
                    }
                    RecyclerView.LayoutManager layoutManager = AlbumBottomSheet.this.ax.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
                    }
                    AlbumBottomSheet.this.aG = false;
                    AlbumBottomSheet.this.aK.setRotation(180.0f);
                } else {
                    return;
                }
            }
            if (i == 3) {
                AlbumBottomSheet.this.L(false);
                AlbumBottomSheet.this.aQ = false;
                AlbumBottomSheet albumBottomSheet = AlbumBottomSheet.this;
                albumBottomSheet.aY(albumBottomSheet.aU);
            } else if (i == 4) {
                AlbumBottomSheet.this.L(true);
                AlbumBottomSheet.this.aQ = true;
            }
            a aVar = this.f16617a;
            if (aVar != null) {
                aVar.a(i);
            }
        }

        @Override // com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.a
        public void d(View view, float f) {
            if (AlbumBottomSheet.this.ay.o()) {
                AlbumBottomSheet.this.ay.q(false);
            }
            float f2 = 0.0f;
            if (!com.xunmeng.pinduoduo.image_search.api.a.e.a()) {
                AlbumBottomSheet.this.aC.setVisibility(0);
                if (f > 0.0f) {
                    f2 = ((AlbumBottomSheet.f16614a - AlbumBottomSheet.this.av.x()) - ScreenUtil.dip2px(44.0f)) * f;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) AlbumBottomSheet.this.aC.getLayoutParams();
                marginLayoutParams.height = (int) (AlbumBottomSheet.b + f2);
                AlbumBottomSheet.this.aC.setLayoutParams(marginLayoutParams);
            } else {
                AlbumBottomSheet.this.aC.setVisibility(8);
                if (!AlbumBottomSheet.this.ay.u()) {
                    AlbumBottomSheet.this.aB.setVisibility(8);
                } else {
                    AlbumBottomSheet.this.aB.setVisibility(0);
                    if (f > 0.0f) {
                        f2 = ((AlbumBottomSheet.f16614a - AlbumBottomSheet.this.av.x()) - ScreenUtil.dip2px(44.0f)) * f;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) AlbumBottomSheet.this.aB.getLayoutParams();
                    marginLayoutParams2.height = (int) ((AlbumBottomSheet.b - ScreenUtil.dip2px(44.0f)) + f2);
                    AlbumBottomSheet.this.aB.setLayoutParams(marginLayoutParams2);
                }
            }
            if (f > 0.5d) {
                AlbumBottomSheet.this.L(false);
                com.xunmeng.pinduoduo.chat.api.foundation.m.b(AlbumBottomSheet.this.c, g.f16637a);
                com.xunmeng.pinduoduo.chat.api.foundation.m.b(AlbumBottomSheet.this.aT, h.f16638a);
                return;
            }
            AlbumBottomSheet.this.L(true);
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(AlbumBottomSheet.this.c, i.f16639a);
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(AlbumBottomSheet.this.aT, j.f16640a);
        }

        @Override // com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.a
        public void e(int i) {
            super.e(i);
            AlbumBottomSheet.this.aU = i;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class c extends RecyclerView.ItemDecoration {
        c() {
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            rect.left = ((ScreenUtil.getDisplayWidth(AlbumBottomSheet.this.getContext()) - ScreenUtil.dip2px(3.0f)) / 4) * (recyclerView.getChildAdapterPosition(view) % 4);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int dip2px = (ScreenUtil.dip2px(1.0f) * 5) / 4;
            int i = childAdapterPosition % 4;
            int i2 = i + 1;
            rect.left = (ScreenUtil.dip2px(1.0f) * i2) - (i * dip2px);
            rect.right = (dip2px * i2) - (ScreenUtil.dip2px(1.0f) * i2);
            if (childAdapterPosition >= 4) {
                rect.top = ScreenUtil.dip2px(1.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aY(int i) {
        if (i == 1) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(4737205).op(IEventTrack.Op.UP_SLIDE).track();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService.a
    public void i(List<BaseMedia> list, List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list2, boolean z) {
        int i;
        BaseMedia baseMedia;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            this.aB.setVisibility(8);
        } else {
            ViewGroup.LayoutParams layoutParams = this.aB.getLayoutParams();
            if (this.av.A() == 4) {
                i = b;
            } else {
                i = f16614a;
            }
            layoutParams.height = i - ScreenUtil.dip2px(44.0f);
            this.aB.setLayoutParams(layoutParams);
            this.aB.setVisibility(0);
        }
        com.xunmeng.pinduoduo.app_album_resource.entity.b bVar = new com.xunmeng.pinduoduo.app_album_resource.entity.b();
        bVar.d = list;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            baseMedia = (BaseMedia) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        } else {
            baseMedia = null;
        }
        bVar.c = baseMedia;
        bVar.f6926a = ImString.getString((int) R.string.app_image_search_album_sheet_folder);
        bVar.b = com.pushsdk.a.d;
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.C(list2, 0, bVar);
        if (com.xunmeng.pinduoduo.app_search_common.g.a.c() && !this.aQ && this.ay.o()) {
            this.ay.p(false);
        }
        if (this.aL != null && list2.contains(bVar)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_album_resource.entity.b bVar2 = (com.xunmeng.pinduoduo.app_album_resource.entity.b) V.next();
                if (bVar2.equals(this.aL)) {
                    this.aL = bVar2;
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.aA, bVar2.f6926a);
                    this.ay.h(this.aL.d);
                }
            }
        } else {
            this.aL = bVar;
            this.ay.h(list);
            if (list != null && !list.isEmpty()) {
                EventTrackSafetyUtils.with(getContext()).pageElSn(4737212).impr().track();
            }
        }
        this.az.h(list2);
    }

    private void aZ() {
        if (this.aC != null && this.aN != null) {
            if (com.xunmeng.pinduoduo.image_search.api.a.e.a()) {
                if (this.aQ) {
                    this.aN.setTranslationY(-ScreenUtil.dip2px(42.0f));
                } else {
                    this.aN.setTranslationY(-ScreenUtil.dip2px(0.0f));
                }
                this.aC.setVisibility(8);
                return;
            }
            this.aC.setVisibility(0);
            this.aN.setTranslationY(0.0f);
        }
    }

    public void G(LayoutInflater layoutInflater) {
        PopupWindow popupWindow = new PopupWindow(getContext());
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        this.aH = popupWindow;
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c02a6, (ViewGroup) null);
        inflate.setOnClickListener(this);
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f091cb9);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        this.aH.setAnimationStyle(R.style.pdd_res_0x7f110247);
        LimitedRecyclerView limitedRecyclerView = (LimitedRecyclerView) inflate.findViewById(R.id.pdd_res_0x7f09145c);
        this.ax = limitedRecyclerView;
        double displayHeight = ScreenUtil.getDisplayHeight(getContext());
        Double.isNaN(displayHeight);
        limitedRecyclerView.setMaxHeight((int) (displayHeight * 0.56d));
        this.ax.setLayoutManager(new LinearLayoutManager(getContext()));
        this.ax.setAdapter(this.az);
        this.aH.setWidth(-1);
        this.aH.setHeight(-2);
        this.aH.setClippingEnabled(false);
        this.aH.setContentView(inflate);
        this.aH.setBackgroundDrawable(new ColorDrawable());
        this.aH.setOutsideTouchable(false);
        this.aH.setFocusable(true);
        this.aH.setOnDismissListener(new PopupWindow.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.a

            /* renamed from: a  reason: collision with root package name */
            private final AlbumBottomSheet f16623a;

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                this.f16623a.S();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16623a = this;
            }
        });
    }

    public void J() {
        this.aw.setLayoutManager(new GridLayoutManager(getContext(), 4));
        com.xunmeng.pinduoduo.image_search.a.b bVar = new com.xunmeng.pinduoduo.image_search.a.b(getContext());
        this.ay = bVar;
        this.aw.setAdapter(bVar);
        this.aw.addItemDecoration(new c());
        com.xunmeng.pinduoduo.image_search.a.a aVar = new com.xunmeng.pinduoduo.image_search.a.a(getContext());
        this.az = aVar;
        aVar.o(new a.b(this) { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.b
            private final AlbumBottomSheet b;

            @Override // com.xunmeng.pinduoduo.image_search.a.a.b
            public void a(com.xunmeng.pinduoduo.app_album_resource.entity.b bVar2) {
                this.b.R(bVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public boolean K() {
        if (this.av.A() == 3) {
            return true;
        }
        return false;
    }

    public void L(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.aM, ImString.getString((int) R.string.app_image_search_album_sheet_up));
            this.aJ.setRotation(180.0f);
            if (com.xunmeng.pinduoduo.image_search.api.a.e.a()) {
                this.aN.setTranslationY(-ScreenUtil.dip2px(42.0f));
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.aM, ImString.getString((int) R.string.app_image_search_album_sheet_down));
        this.aJ.setRotation(0.0f);
        this.aN.setTranslationY(0.0f);
    }

    public void M() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.c, d.f16624a);
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.aT, e.f16625a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R(com.xunmeng.pinduoduo.app_album_resource.entity.b bVar) {
        this.aL = bVar;
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.aA, bVar.f6926a);
        this.ay.h(bVar.d);
        if (bVar.d != null && com.xunmeng.pinduoduo.aop_defensor.l.u(bVar.d) != 0) {
            this.aB.setVisibility(8);
        } else {
            ViewGroup.LayoutParams layoutParams = this.aB.getLayoutParams();
            layoutParams.height = f16614a - ScreenUtil.dip2px(44.0f);
            this.aB.setLayoutParams(layoutParams);
            this.aB.setVisibility(0);
        }
        PopupWindow popupWindow = this.aH;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.aH.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S() {
        this.aK.setRotation(0.0f);
    }

    public void setBottomSheetCallback(a aVar) {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(aVar);
        this.aI = anonymousClass3;
        this.av.y(anonymousClass3);
    }

    public void setListener(b.InterfaceC0682b interfaceC0682b) {
        this.ay.n(interfaceC0682b);
    }

    public void setRecShowing(boolean z) {
        this.ay.s(z);
    }

    public void setState(int i) {
        CustomBottomSheetBehavior customBottomSheetBehavior = this.av;
        if (customBottomSheetBehavior != null) {
            customBottomSheetBehavior.z(i);
        }
    }

    public AlbumBottomSheet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.au = (AlbumMediaLoadService) Router.build("album_media_load").getModuleService(AlbumMediaLoadService.class);
        this.aG = false;
        this.aQ = true;
        this.aU = 0;
        this.F = new RecyclerView.i() { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.AlbumBottomSheet.2
            @Override // android.support.v7.widget.RecyclerView.i
            public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                o.a(AlbumBottomSheet.this.d, recyclerView);
                return false;
            }

            @Override // android.support.v7.widget.RecyclerView.i
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // android.support.v7.widget.RecyclerView.i
            public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            }
        };
        aX();
    }

    public AlbumBottomSheet(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.au = (AlbumMediaLoadService) Router.build("album_media_load").getModuleService(AlbumMediaLoadService.class);
        this.aG = false;
        this.aQ = true;
        this.aU = 0;
        this.F = new RecyclerView.i() { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.AlbumBottomSheet.2
            @Override // android.support.v7.widget.RecyclerView.i
            public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                o.a(AlbumBottomSheet.this.d, recyclerView);
                return false;
            }

            @Override // android.support.v7.widget.RecyclerView.i
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // android.support.v7.widget.RecyclerView.i
            public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            }
        };
    }

    private void aX() {
        int displayHeight;
        if (com.xunmeng.pinduoduo.image_search.h.k.p()) {
            displayHeight = (ScreenUtil.getDisplayHeight() * 35) / 100;
        } else {
            displayHeight = ScreenUtil.getDisplayHeight() / 4;
        }
        b = displayHeight;
        LayoutInflater from = LayoutInflater.from(getContext());
        View inflate = from.inflate(R.layout.pdd_res_0x7f0c02a3, (ViewGroup) this, true);
        this.aO = inflate;
        I(inflate);
        J();
        G(from);
        this.au.addListener(this);
        this.aE.setOnClickListener(this);
    }

    public void H() {
        aZ();
        if (com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.k.b()) {
            this.au.load(3);
        } else {
            this.au.load(0);
        }
    }

    public void I(View view) {
        TabLayout tabLayout = (TabLayout) findViewById(R.id.pdd_res_0x7f09160b);
        if (tabLayout != null) {
            tabLayout.setTabFakeBold(true);
            TabLayout.d newTab = tabLayout.newTab();
            newTab.d("my_album");
            newTab.o(ImString.getString((int) R.string.app_image_search_album_sheet_tab1));
            tabLayout.addTab(newTab);
            TabLayout.d newTab2 = tabLayout.newTab();
            newTab2.d("recent_search");
            newTab2.o(ImString.getString((int) R.string.app_image_search_album_sheet_tab2));
            tabLayout.addTab(newTab2);
            if (com.xunmeng.pinduoduo.image_search.h.k.l()) {
                TabLayout.d newTab3 = tabLayout.newTab();
                newTab3.d("footprint");
                newTab3.o(ImString.getString((int) R.string.app_image_search_album_sheet_tab3));
                tabLayout.addTab(newTab3);
            }
            tabLayout.setIndicatorWidthWrapContent(true);
            tabLayout.setSelectedTabIndicatorHeight(ScreenUtil.dip2px(2.0f));
            tabLayout.setTabGravity(1);
            tabLayout.requestLayout();
            tabLayout.addOnTabSelectedListener(new AnonymousClass1());
        }
        this.aM = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.aF = view.findViewById(R.id.pdd_res_0x7f091cba);
        this.aJ = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090c5a);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aF, 0);
        this.aJ.setRotation(180.0f);
        this.aN = findViewById(R.id.pdd_res_0x7f091092);
        this.aF.setOnClickListener(this);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09109f);
        this.d = findViewById;
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        layoutParams.height = f16614a;
        this.d.setLayoutParams(layoutParams);
        this.aA = (TextView) view.findViewById(R.id.pdd_res_0x7f091b2e);
        CustomBottomSheetBehavior M = CustomBottomSheetBehavior.M(this.d);
        this.av = M;
        M.w(b);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09146a);
        this.aw = recyclerView;
        recyclerView.addOnItemTouchListener(this.F);
        this.aB = (TextView) view.findViewById(R.id.pdd_res_0x7f091838);
        this.aE = view.findViewById(R.id.pdd_res_0x7f091cbb);
        this.aK = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0909be);
        this.aA.setMaxWidth((ScreenUtil.getDisplayWidth(getContext()) / 2) - ScreenUtil.dip2px(66.0f));
        if (this.aQ) {
            this.aN.setTranslationY(-ScreenUtil.dip2px(42.0f));
        } else {
            this.aN.setTranslationY(-ScreenUtil.dip2px(0.0f));
        }
        this.aC = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ef2);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0919d8);
        this.aD = textView;
        textView.setOnClickListener(this);
        aZ();
        ViewGroup.LayoutParams layoutParams2 = this.aC.getLayoutParams();
        layoutParams2.height = b - ScreenUtil.dip2px(44.0f);
        this.aC.setLayoutParams(layoutParams2);
    }

    public void N() {
        com.xunmeng.pinduoduo.image_search.widget.sheet.footprint.c cVar;
        if (com.xunmeng.pinduoduo.image_search.h.k.l() && (cVar = this.aT) != null) {
            cVar.j();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091cbb) {
            Context context = getContext();
            if (!(context instanceof FragmentActivity)) {
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (fragmentActivity.getLifecycle().c().isAtLeast(Lifecycle.State.RESUMED) && !fragmentActivity.isFinishing()) {
                EventTrackSafetyUtils.with(getContext()).pageElSn(4737206).click().track();
                if (this.av.A() == 3) {
                    PopupWindow popupWindow = this.aH;
                    if (popupWindow != null) {
                        popupWindow.showAsDropDown(this.aE, 0, -ScreenUtil.dip2px(44.0f));
                    }
                    RecyclerView.LayoutManager layoutManager = this.ax.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
                    }
                    this.aK.setRotation(180.0f);
                } else {
                    this.aG = true;
                }
                this.av.z(3);
            } else {
                return;
            }
        } else if (id == R.id.pdd_res_0x7f091cba) {
            if (this.av.A() == 4) {
                this.av.z(3);
            } else if (this.av.A() == 3) {
                this.av.z(4);
            }
            EventTrackSafetyUtils.with(getContext()).pageElSn(4737209).click().track();
        } else if (id == R.id.pdd_res_0x7f091d5a) {
            PopupWindow popupWindow2 = this.aH;
            if (popupWindow2 != null) {
                popupWindow2.dismiss();
            }
        } else if (id == R.id.pdd_res_0x7f091cb9) {
            PopupWindow popupWindow3 = this.aH;
            if (popupWindow3 != null) {
                popupWindow3.dismiss();
            }
            this.av.z(4);
        } else if (id == R.id.pdd_res_0x7f0919d8) {
            com.xunmeng.pinduoduo.image_search.api.a.e.b(new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.c
                private final AlbumBottomSheet c;

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z) {
                    this.c.Q(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                }
            });
        }
        this.ay.s(false);
    }

    @Override // android.support.design.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.au.removeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(boolean z) {
        H();
    }

    public void setExt(String str) {
        this.aV = str;
    }

    public void setSceneId(String str) {
        this.aW = str;
    }

    public void setSearchMetPrefix(String str) {
        this.aS = str;
    }

    public void setSheetCollapsed(boolean z) {
        this.aQ = z;
    }

    public void setSource(String str) {
        this.aR = str;
    }

    public void setTabSelecteListener(b bVar) {
        this.aP = bVar;
    }
}
