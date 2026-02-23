package com.xunmeng.pinduoduo.map.express;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.k;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.map.base.utils.ABMapUtils;
import com.xunmeng.pinduoduo.map.base.utils.MapViewUtils;
import com.xunmeng.pinduoduo.map.express.MapFragment;
import com.xunmeng.pinduoduo.pddmap.CameraPosition;
import com.xunmeng.pinduoduo.pddmap.CameraUpdateFactory;
import com.xunmeng.pinduoduo.pddmap.LngLat;
import com.xunmeng.pinduoduo.pddmap.MapChangeListener;
import com.xunmeng.pinduoduo.pddmap.MapController;
import com.xunmeng.pinduoduo.pddmap.MapView;
import com.xunmeng.pinduoduo.pddmap.Marker;
import com.xunmeng.pinduoduo.pddmap.MarkerPickListener;
import com.xunmeng.pinduoduo.pddmap.MarkerPickResult;
import com.xunmeng.pinduoduo.pddmap.SceneError;
import com.xunmeng.pinduoduo.pddmap.TouchInput;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MapFragment extends PDDFragment implements MapController.SceneLoadListener, MapView.MapReadyCallback, MarkerPickListener, TouchInput.DoubleTapResponder, TouchInput.ScaleResponder, TouchInput.TapResponder {
    public static long f;
    public static long g;
    private static final Rect w = new Rect(100, 160, 100, 0);
    private String A;
    private String B;
    private String O;

    /* renamed from: a  reason: collision with root package name */
    protected MapController f18021a;
    protected MapView b;
    protected MapExpressData c;
    protected Rect d = w;
    protected boolean e = false;
    private String x = com.pushsdk.a.d;
    private String y = com.pushsdk.a.d;
    private String z = com.pushsdk.a.d;
    private boolean C = false;
    private boolean D = false;
    private int E = 0;
    private String F = null;
    private boolean G = false;
    private boolean H = false;
    private boolean I = false;
    private boolean J = false;
    private boolean K = false;
    private boolean L = false;
    private boolean M = false;
    private String N = null;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.map.express.MapFragment$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements MapChangeListener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            MapFragment.this.f18021a.captureFrame(new MapController.FrameCaptureCallback() { // from class: com.xunmeng.pinduoduo.map.express.MapFragment.2.1
                @Override // com.xunmeng.pinduoduo.pddmap.MapController.FrameCaptureCallback
                public void onCaptured(Bitmap bitmap) {
                    if (MapFragment.this.b != null) {
                        MapFragment.this.b.setMapPlaceHolder(bitmap);
                    }
                }
            }, false);
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onViewComplete() {
            if (MapFragment.this.f18021a != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Wh", "0");
                if (!MapFragment.this.H) {
                    if (ABMapUtils.enableMapSlide()) {
                        Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.map.express.i

                            /* renamed from: a  reason: collision with root package name */
                            private final MapFragment.AnonymousClass2 f18027a;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f18027a.b();
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f18027a = this;
                            }
                        };
                        if (ABMapUtils.enableDelayCapture()) {
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Map).postDelayed("MapFragment#setMapListener", runnable, 5000L);
                        } else {
                            runnable.run();
                        }
                    }
                    MapFragment.this.H = true;
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onRegionDidChange(boolean z) {
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onRegionWillChange(boolean z) {
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onRegionIsChanging() {
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onViewStart() {
        }
    }

    private void P(MapController mapController) {
        mapController.setMaximumZoomLevel(14.0f);
        mapController.setMinimumZoomLevel(3.0f);
        mapController.setSceneLoadListener(this);
        mapController.setDoubleTapResponder(this);
        mapController.setTapResponder(this);
        mapController.setScaleResponder(this);
        mapController.setMarkerPickListener(this);
        mapController.setRenderMode(0);
    }

    private void Q() {
        if (this.f18021a != null && this.c != null && !this.J) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Wk", "0");
            this.J = true;
            if (!this.c.P) {
                this.c.R = true;
                return;
            }
            ThreadPool.getInstance().computeTask(ThreadBiz.Map, "MapFragment#playCarAnim", new Runnable() { // from class: com.xunmeng.pinduoduo.map.express.MapFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (MapFragment.this.c != null) {
                            MapFragment.this.c.ai();
                        }
                    } catch (Error | Exception e) {
                        PLog.logE("MapFragment", "startPlayAnim" + Log.getStackTraceString(e), "0");
                    }
                }
            });
        }
    }

    public static boolean s(Context context) {
        if (k.r(context, "pddmap")) {
            try {
                aa.a("c++_shared");
                aa.a("pddmap");
                return true;
            } catch (NullPointerException | SecurityException | UnsatisfiedLinkError e) {
                PLog.e("MapFragment", "Failed to load native pddmap libraries", e);
                return false;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073WR", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b.f18026a.b();
        i();
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c084a, viewGroup, false);
    }

    protected void j() {
        MapController mapController = this.f18021a;
        if (mapController != null) {
            mapController.setMapChangeListener(new AnonymousClass2());
        }
    }

    protected void k(Rect rect) {
        MapExpressData mapExpressData;
        if (this.f18021a != null && (mapExpressData = this.c) != null) {
            if (this.G && mapExpressData.t != null) {
                this.f18021a.setMaximumZoomLevel(14.0f);
                this.f18021a.updateCameraPosition(CameraUpdateFactory.newLngLatBounds(this.c.t, this.c.t, rect));
                this.f18021a.setMaximumZoomLevel(16.0f);
                return;
            }
            this.f18021a.updateCameraPosition(CameraUpdateFactory.newLngLatBounds(this.c.F, this.c.G, rect));
        }
    }

    protected void l(Rect rect) {
        MapExpressData mapExpressData;
        if (this.f18021a != null && (mapExpressData = this.c) != null) {
            if (this.G && mapExpressData.t != null) {
                this.f18021a.setMaximumZoomLevel(16.0f);
                this.f18021a.updateCameraPosition(CameraUpdateFactory.newLngLatBounds(this.c.t, this.c.t, rect), 400, MapController.EaseType.LINEAR);
                return;
            }
            this.f18021a.updateCameraPosition(CameraUpdateFactory.newLngLatBounds(this.c.F, this.c.G, rect), 400, MapController.EaseType.LINEAR);
        }
    }

    public void m(int i, int i2, boolean z) {
        int i3;
        MapExpressData mapExpressData = this.c;
        if (mapExpressData != null) {
            if (this.D) {
                i3 = mapExpressData.Z();
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                Rect rect = w;
                this.d = new Rect(rect.left, i + 100, rect.right, i2);
            } else {
                Rect rect2 = w;
                this.d = new Rect(rect2.left, i + 80, rect2.right, i2 + 15);
            }
            if (ABMapUtils.enableNewMapFocus() && this.E == 2 && this.e && !z) {
                this.E = 0;
                return;
            }
            if (z) {
                l(this.d);
            } else {
                k(this.d);
            }
            if (this.I) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Wm", "0");
                MapExpressData mapExpressData2 = this.c;
                if (mapExpressData2 != null) {
                    mapExpressData2.V();
                }
                Q();
                this.I = false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.DoubleTapResponder
    public boolean onDoubleTap(float f2, float f3) {
        MapController mapController = this.f18021a;
        if (mapController == null) {
            return true;
        }
        LngLat screenPositionToLngLat = mapController.screenPositionToLngLat(new PointF(f2, f3));
        CameraPosition cameraPosition = this.f18021a.getCameraPosition();
        if (cameraPosition != null && screenPositionToLngLat != null) {
            cameraPosition.longitude = (screenPositionToLngLat.longitude + cameraPosition.longitude) * 0.5d;
            cameraPosition.latitude = (screenPositionToLngLat.latitude + cameraPosition.latitude) * 0.5d;
            cameraPosition.zoom += 1.0f;
            this.f18021a.updateCameraPosition(CameraUpdateFactory.newCameraPosition(cameraPosition), 500, MapController.EaseType.CUBIC);
            if (!this.K && ABMapUtils.enableMapTrace()) {
                NewEventTrackerUtils.with(this).pageElSn(4796936).appendSafely("startzoom", (Object) Float.valueOf(cameraPosition.zoom - 1.0f)).op(EventStat.Op.DBCLICK).track();
                this.K = true;
            }
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.pddmap.MapView.MapReadyCallback
    public void onMapReady(MapController mapController) {
        MapController mapController2;
        this.f18021a = mapController;
        if (isAdded() && (mapController2 = this.f18021a) != null) {
            P(mapController2);
            MapExpressData mapExpressData = this.c;
            if (mapExpressData != null) {
                mapExpressData.U(this.f18021a);
                this.c.aa(this.x, this.y, this.z, this.F, this.A, this.B, this.O);
                if (this.C) {
                    k(this.d);
                    PLog.logI("MapFragment", "onMapReadyPadding," + this.d, "0");
                    this.C = false;
                }
                j();
            }
            h("onMapReady");
        }
    }

    @Override // com.xunmeng.pinduoduo.pddmap.MarkerPickListener
    public void onMarkerPickComplete(MarkerPickResult markerPickResult) {
        Object userData;
        if (markerPickResult != null && ABMapUtils.enableJumpNaviPage() && !TextUtils.isEmpty(this.N) && this.c != null) {
            boolean z = false;
            Marker marker = markerPickResult.getMarker();
            if (marker != null && (userData = marker.getUserData()) != null && (userData instanceof String) && l.R(String.valueOf(userData), "cabinetStore")) {
                z = true;
            }
            int i = this.c.M;
            double d = this.c.v.latitude;
            double d2 = this.c.v.longitude;
            Uri.Builder appendQueryParameter = new Uri.Builder().path("buy_vegetable_map.html").appendQueryParameter("order_sn", this.N);
            Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("cab_type", i + com.pushsdk.a.d);
            Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("dest_lat", d + com.pushsdk.a.d);
            Uri.Builder appendQueryParameter4 = appendQueryParameter3.appendQueryParameter("dest_lng", d2 + com.pushsdk.a.d).appendQueryParameter("pr_remote", "1");
            if (z) {
                appendQueryParameter4.appendQueryParameter("show_store_picture", "1");
            }
            Uri build = appendQueryParameter4.build();
            RouterService.getInstance().go(getContext(), build.toString(), null);
            PLog.logI("MapFragment", "JumpNaviPage" + build.toString(), "0");
            if (ABMapUtils.enableMapTrace() && !z) {
                NewEventTrackerUtils.with(this).pageElSn(5747449).click().track();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ScaleResponder
    public boolean onScale(float f2, float f3, float f4, float f5) {
        int i;
        MapController mapController = this.f18021a;
        if (mapController != null) {
            TouchInput.ScaleResponder scaleResponder = mapController.getScaleResponder();
            if (ABMapUtils.enableMapTrace()) {
                double d = f4;
                if (d > 1.0d && !this.L) {
                    i = 4796934;
                    this.L = true;
                } else if (d < 1.0d && !this.M) {
                    i = 4796935;
                    this.M = true;
                } else {
                    i = 0;
                }
                try {
                    NewEventTrackerUtils.with(this).pageElSn(i).appendSafely("startzoom", (Object) Float.valueOf(this.f18021a.getCameraPosition().zoom)).click().track();
                } catch (Error | Exception e) {
                    PLog.logE("MapFragment", Log.getStackTraceString(e), "0");
                }
            }
            if (scaleResponder != null) {
                return scaleResponder.onScale(f2, f3, f4, f5);
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ScaleResponder
    public boolean onScaleBegin() {
        TouchInput.ScaleResponder scaleResponder;
        MapController mapController = this.f18021a;
        if (mapController != null && (scaleResponder = mapController.getScaleResponder()) != null) {
            return scaleResponder.onScaleBegin();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ScaleResponder
    public boolean onScaleEnd() {
        TouchInput.ScaleResponder scaleResponder;
        MapController mapController = this.f18021a;
        if (mapController != null && (scaleResponder = mapController.getScaleResponder()) != null) {
            return scaleResponder.onScaleEnd();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.TapResponder
    public boolean onSingleTapConfirmed(float f2, float f3) {
        MapController mapController = this.f18021a;
        if (mapController == null || mapController.screenPositionToLngLat(new PointF(f2, f3)) == null) {
            return true;
        }
        this.f18021a.pickFeature(f2, f3);
        this.f18021a.pickLabel(f2, f3);
        this.f18021a.pickMarker(f2, f3);
        return true;
    }

    public void p(GisTrace gisTrace, String str) throws NullPointerException {
        int intValue;
        int intValue2;
        int i = 0;
        if (this.c != null && ABMapUtils.enableNewMapFocus()) {
            this.E++;
            if (gisTrace.locStatus != null && gisTrace.locStatus.intValue() == 1) {
                this.c.L = true;
            } else {
                this.c.L = false;
            }
        }
        this.A = gisTrace.scene;
        this.x = gisTrace.traces;
        this.y = gisTrace.carLocation;
        this.B = gisTrace.warehouse;
        this.O = gisTrace.secondTraces;
        this.G = false;
        if (ABMapUtils.enableMapCabinet()) {
            this.F = gisTrace.cabinet;
            MapExpressData mapExpressData = this.c;
            if (gisTrace.bigStatus == null) {
                intValue = 0;
            } else {
                intValue = gisTrace.bigStatus.intValue();
            }
            mapExpressData.O = intValue;
            MapExpressData mapExpressData2 = this.c;
            if (gisTrace.cabType == null) {
                intValue2 = 0;
            } else {
                intValue2 = gisTrace.cabType.intValue();
            }
            mapExpressData2.N = intValue2;
            MapExpressData mapExpressData3 = this.c;
            if (gisTrace.pickupNavigateButton != null) {
                i = gisTrace.pickupNavigateButton.intValue();
            }
            mapExpressData3.Q = i;
            this.c.S = gisTrace.cabinetPicUrl;
            if (gisTrace.bigStatus != null && gisTrace.bigStatus.intValue() == 400) {
                this.G = true;
            }
        }
        this.z = str;
        this.C = true;
        h("setDeliveryLayer before");
        MapController mapController = this.f18021a;
        if (mapController == null) {
            return;
        }
        this.c.U(mapController);
        this.c.aa(this.x, this.y, str, this.F, gisTrace.scene, this.B, this.O);
        if (this.e) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073WP", "0");
            if (this.d.bottom <= 0) {
                this.I = true;
            } else {
                this.c.V();
                Q();
            }
        }
        h("setDeliveryLayer after");
    }

    public void q() {
        MapView mapView = this.b;
        if (mapView != null && this.f18021a != null) {
            this.f18021a.centerXY(mapView.getWidth(), this.b.getHeight());
        }
    }

    public void r() {
        MapController mapController = this.f18021a;
        if (mapController != null) {
            NewEventTrackerUtils.with(this).pageElSn(4912544).appendSafely("zoom", (Object) Float.valueOf(mapController.getCameraPosition().zoom)).impr().track();
        }
    }

    public void t(String str) {
        MapExpressData mapExpressData = this.c;
        if (mapExpressData != null) {
            mapExpressData.K = str;
        }
    }

    protected static void h(String str) {
        PLog.logD("MapFragment", com.xunmeng.pinduoduo.aop_defensor.h.h("[TIME] Total: %dms, Delta: %dms %s", Long.valueOf(System.currentTimeMillis() - g), Long.valueOf(System.currentTimeMillis() - f), str), "0");
        f = System.currentTimeMillis();
    }

    protected static void i() {
        f = System.currentTimeMillis();
        g = System.currentTimeMillis();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        MapExpressData mapExpressData = this.c;
        if (mapExpressData != null) {
            mapExpressData.ak();
            this.c = null;
        }
        MapView mapView = this.b;
        if (mapView != null) {
            mapView.onDestroy();
            this.b = null;
        }
        this.f18021a = null;
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        MapView mapView = this.b;
        if (mapView != null) {
            mapView.onLowMemory();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        MapView mapView = this.b;
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        MapView mapView = this.b;
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override // com.xunmeng.pinduoduo.pddmap.MapController.SceneLoadListener
    public void onSceneReady(int i, SceneError sceneError) {
        hideLoading();
        this.e = true;
        k(this.d);
        MapExpressData mapExpressData = this.c;
        if (mapExpressData != null) {
            mapExpressData.V();
            Q();
            q();
            r();
            h("onSceneReady");
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        showLoading(com.pushsdk.a.d, new String[0]);
        this.b = (MapView) view.findViewById(R.id.pdd_res_0x7f09105f);
        this.c = new MapExpressData(this, view);
        MapView mapView = this.b;
        if (mapView != null) {
            MapViewUtils.showMap(mapView, this, "EXPRESS");
        }
        h("onViewCreated");
    }

    public void n(boolean z) {
        this.D = z;
    }

    public void o(String str) {
        this.N = str;
    }

    @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.TapResponder
    public boolean onSingleTapUp(float f2, float f3) {
        return false;
    }
}
