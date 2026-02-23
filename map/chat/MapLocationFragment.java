package com.xunmeng.pinduoduo.map.chat;

import android.arch.lifecycle.ViewModelProviders;
import android.graphics.PointF;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.map.base.utils.MapViewUtils;
import com.xunmeng.pinduoduo.pddmap.CameraPosition;
import com.xunmeng.pinduoduo.pddmap.CameraUpdateFactory;
import com.xunmeng.pinduoduo.pddmap.LngLat;
import com.xunmeng.pinduoduo.pddmap.MapChangeListener;
import com.xunmeng.pinduoduo.pddmap.MapController;
import com.xunmeng.pinduoduo.pddmap.MapView;
import com.xunmeng.pinduoduo.pddmap.SceneError;
import com.xunmeng.pinduoduo.pddmap.TouchInput;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import javax.net.SocketFactory;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MapLocationFragment extends Fragment {
    public ChatMapViewModel i;

    /* renamed from: a  reason: collision with root package name */
    protected a f17998a = new a(this);
    protected m b = new m(this);
    protected View c = null;
    protected SocketFactory d = null;
    protected String e = null;
    protected okhttp3.v f = null;
    protected HashMap<String, MapView.MapReadyCallback> g = new HashMap<>();
    protected HashMap<String, b> h = new HashMap<>();
    private MapController y = null;
    private MapView z = null;
    private boolean A = false;
    private boolean B = false;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    protected class a implements MapChangeListener, MapController.SceneLoadListener, MapView.MapReadyCallback, TouchInput.DoubleTapResponder, TouchInput.PanResponder {

        /* renamed from: a  reason: collision with root package name */
        protected WeakReference<MapLocationFragment> f17999a;

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onRegionDidChange(boolean z) {
            Logger.logD("MapLocationFragment", com.xunmeng.pinduoduo.aop_defensor.h.h("onRegionDidChange animated: %s", Boolean.valueOf(z)), "0");
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onRegionIsChanging() {
            Logger.logD("MapLocationFragment", com.xunmeng.pinduoduo.aop_defensor.h.h("onRegionIsChanging", new Object[0]), "0");
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onRegionWillChange(boolean z) {
            Logger.logD("MapLocationFragment", com.xunmeng.pinduoduo.aop_defensor.h.h("onRegionWillChange animated: %s", Boolean.valueOf(z)), "0");
        }

        public a(MapLocationFragment mapLocationFragment) {
            this.f17999a = new WeakReference<>(mapLocationFragment);
        }

        public void c() {
            MapLocationFragment mapLocationFragment = this.f17999a.get();
            if (mapLocationFragment != null && mapLocationFragment.isAdded()) {
                mapLocationFragment.i.q(true);
            }
        }

        public void d() {
            MapLocationFragment mapLocationFragment = this.f17999a.get();
            if (mapLocationFragment != null && mapLocationFragment.isAdded() && MapLocationFragment.this.y != null) {
                mapLocationFragment.i.f(new LngLat(MapLocationFragment.this.y.getCameraPosition().longitude, MapLocationFragment.this.y.getCameraPosition().latitude));
                mapLocationFragment.i.q(false);
            }
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onCancelFling() {
            if (MapLocationFragment.this.y != null && MapLocationFragment.this.y.getPanResponder() != null) {
                return MapLocationFragment.this.y.getPanResponder().onCancelFling();
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.DoubleTapResponder
        public boolean onDoubleTap(float f, float f2) {
            if (this.f17999a.get() != null && MapLocationFragment.this.z != null) {
                f = MapLocationFragment.this.z.getWidth() / 2.0f;
                f2 = MapLocationFragment.this.z.getHeight() / 2.0f;
            }
            if (MapLocationFragment.this.y == null) {
                return false;
            }
            LngLat screenPositionToLngLat = MapLocationFragment.this.y.screenPositionToLngLat(new PointF(f, f2));
            CameraPosition cameraPosition = MapLocationFragment.this.y.getCameraPosition();
            if (cameraPosition == null || screenPositionToLngLat == null) {
                return false;
            }
            cameraPosition.longitude = (screenPositionToLngLat.longitude + cameraPosition.longitude) * 0.5d;
            cameraPosition.latitude = (screenPositionToLngLat.latitude + cameraPosition.latitude) * 0.5d;
            cameraPosition.zoom += 1.0f;
            MapLocationFragment.this.y.updateCameraPosition(CameraUpdateFactory.newCameraPosition(cameraPosition), 500, MapController.EaseType.CUBIC);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onFling(float f, float f2, float f3, float f4) {
            if (MapLocationFragment.this.y != null && MapLocationFragment.this.y.getPanResponder() != null) {
                return MapLocationFragment.this.y.getPanResponder().onFling(f, f2, f3, f4);
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapView.MapReadyCallback
        public void onMapReady(MapController mapController) {
            if (mapController != null && MapLocationFragment.this.isAdded()) {
                MapLocationFragment.this.y = mapController;
                MapLocationFragment.this.y.setMaximumZoomLevel(25.5f);
                MapLocationFragment.this.y.setMinimumZoomLevel(3.0f);
                MapLocationFragment.this.y.setSceneLoadListener(this);
                MapLocationFragment.this.y.setMapChangeListener(this);
                MapLocationFragment.this.y.setDoubleTapResponder(this);
                MapLocationFragment.this.y.setPanResponder(this);
                MapLocationFragment.this.A = true;
                if (MapLocationFragment.this.g.size() > 0) {
                    for (MapView.MapReadyCallback mapReadyCallback : MapLocationFragment.this.g.values()) {
                        mapReadyCallback.onMapReady(MapLocationFragment.this.y);
                    }
                    MapLocationFragment.this.g.clear();
                }
                MapLocationFragment.this.y.requestRender();
            }
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onPanBegin() {
            if (MapLocationFragment.this.y != null && MapLocationFragment.this.y.getPanResponder() != null) {
                return MapLocationFragment.this.y.getPanResponder().onPanBegin();
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapController.SceneLoadListener
        public void onSceneReady(int i, SceneError sceneError) {
            MapLocationFragment.this.B = true;
            MapLocationFragment mapLocationFragment = this.f17999a.get();
            if (MapLocationFragment.this.z != null && mapLocationFragment != null && mapLocationFragment.z != null && mapLocationFragment.isAdded()) {
                int width = mapLocationFragment.z.getWidth();
                int height = mapLocationFragment.z.getHeight();
                if (MapLocationFragment.this.y != null) {
                    MapLocationFragment.this.y.centerXY(width, height);
                }
            }
            if (MapLocationFragment.this.h.size() > 0) {
                for (b bVar : MapLocationFragment.this.h.values()) {
                    bVar.a(MapLocationFragment.this.y);
                }
                MapLocationFragment.this.h.clear();
            }
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onViewComplete() {
            MapLocationFragment mapLocationFragment = this.f17999a.get();
            if (mapLocationFragment != null && mapLocationFragment.isAdded()) {
                mapLocationFragment.i.p(false);
                if (mapLocationFragment.i.e()) {
                    mapLocationFragment.i.d(false);
                    d();
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.pddmap.MapChangeListener
        public void onViewStart() {
            MapLocationFragment mapLocationFragment = this.f17999a.get();
            if (mapLocationFragment != null && mapLocationFragment.isAdded()) {
                mapLocationFragment.i.p(true);
            }
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onPan(float f, float f2, float f3, float f4) {
            c();
            if (MapLocationFragment.this.y != null && MapLocationFragment.this.y.getPanResponder() != null) {
                return MapLocationFragment.this.y.getPanResponder().onPan(f, f2, f3, f4);
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onPanEnd() {
            d();
            if (MapLocationFragment.this.y != null && MapLocationFragment.this.y.getPanResponder() != null) {
                return MapLocationFragment.this.y.getPanResponder().onPanEnd();
            }
            return false;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(MapController mapController);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void s(LngLat lngLat, float f, int i, MapController mapController) {
        Logger.logD("MapLocationFragment", com.xunmeng.pinduoduo.aop_defensor.h.h("updateCameraPosition started", new Object[0]), "0");
        if (mapController != null) {
            if (f == -1.0f) {
                f = mapController.getCameraPosition().zoom;
            }
            mapController.updateCameraPosition(CameraUpdateFactory.newLngLatZoom(lngLat, f), i);
        }
    }

    public void j(LngLat lngLat) {
        this.b.f(lngLat);
    }

    public void k(LngLat lngLat) {
        this.b.g(lngLat);
    }

    public void l() {
        this.b.h();
    }

    public boolean m(final LngLat lngLat, final float f, final int i) {
        q("focusOnLocation", new MapView.MapReadyCallback(lngLat, f, i) { // from class: com.xunmeng.pinduoduo.map.chat.u

            /* renamed from: a  reason: collision with root package name */
            private final LngLat f18016a;
            private final float b;
            private final int c;

            @Override // com.xunmeng.pinduoduo.pddmap.MapView.MapReadyCallback
            public void onMapReady(MapController mapController) {
                MapLocationFragment.s(this.f18016a, this.b, this.c, mapController);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18016a = lngLat;
                this.b = f;
                this.c = i;
            }
        });
        return true;
    }

    public boolean n(LngLat lngLat, float f) {
        return m(lngLat, f, CommandConfig.VIDEO_DUMP);
    }

    public LngLat o() {
        MapController mapController = this.y;
        if (mapController == null) {
            return new LngLat(116.397827d, 39.90374d);
        }
        return new LngLat(mapController.getCameraPosition().longitude, this.y.getCameraPosition().latitude);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        MapView mapView = this.z;
        if (mapView != null) {
            mapView.onDestroy();
            this.z = null;
        }
        super.onDestroy();
        this.y = null;
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        MapView mapView = this.z;
        if (mapView != null) {
            mapView.onLowMemory();
        }
        super.onLowMemory();
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        MapView mapView = this.z;
        if (mapView != null) {
            mapView.onPause();
        }
        super.onPause();
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        MapView mapView = this.z;
        if (mapView != null) {
            mapView.onResume();
        }
        super.onResume();
    }

    public float p() {
        MapController mapController = this.y;
        if (mapController == null) {
            return 16.0f;
        }
        return mapController.getCameraPosition().zoom;
    }

    public void q(String str, MapView.MapReadyCallback mapReadyCallback) {
        if (this.A) {
            mapReadyCallback.onMapReady(this.y);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(this.g, str, mapReadyCallback);
        }
    }

    public void r(String str, b bVar) {
        if (this.B) {
            bVar.a(this.y);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(this.h, str, bVar);
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c0753, viewGroup, false);
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.i = (ChatMapViewModel) ViewModelProviders.of(requireActivity()).get(ChatMapViewModel.class);
        this.c = view;
        MapView mapView = (MapView) view.findViewById(R.id.pdd_res_0x7f09105f);
        this.z = mapView;
        if (mapView != null) {
            mapView.onCreate(bundle);
        }
        MapViewUtils.showMap(this.z, this.f17998a, "CHAT_DETAIL");
    }
}
