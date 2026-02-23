package com.xunmeng.pinduoduo.pddmap;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.support.v4.util.g;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pddmap.MapView;
import com.xunmeng.pinduoduo.pddmap.TouchInput;
import com.xunmeng.pinduoduo.pddmap.networking.HttpHandler;
import com.xunmeng.pinduoduo.pddmap.viewholder.GLViewHolder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MapController {
    protected static EaseType DEFAULT_EASE_TYPE = EaseType.CUBIC;
    private static final String TAG = "MapController";
    private AssetManager assetManager;
    private CameraAnimationCallback cameraAnimationCallback;
    private Map<String, MapData> clientTileSources;
    private DisplayMetrics displayMetrics;
    private FeaturePickListener featurePickListener;
    private FrameCaptureCallback frameCaptureCallback;
    private HttpHandler httpHandler;
    private LabelPickListener labelPickListener;
    private MapChangeListener mapChangeListener;
    long mapPointer;
    protected MapRenderer mapRenderer;
    private MarkerPickListener markerPickListener;
    private g<Marker> markers;
    private CameraAnimationCallback pendingCameraAnimationCallback;
    private SceneLoadListener sceneLoadListener;
    private TouchInput touchInput;
    private GLViewHolder viewHolder;
    private long viewStartTime;
    protected TouchInput.PanResponder panResponder = new TouchInput.PanResponder() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.2
        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onCancelFling() {
            MapController.this.cancelCameraAnimation();
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onFling(float f, float f2, float f3, float f4) {
            MapController mapController = MapController.this;
            mapController.nativeHandleFlingGesture(mapController.mapPointer, f, f2, f3, f4);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onPan(float f, float f2, float f3, float f4) {
            MapController.this.setMapRegionState(MapRegionChangeState.JUMPING);
            MapController mapController = MapController.this;
            mapController.nativeHandlePanGesture(mapController.mapPointer, f, f2, f3, f4);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onPanBegin() {
            MapController.this.setMapRegionState(MapRegionChangeState.JUMPING);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.PanResponder
        public boolean onPanEnd() {
            MapController.this.setMapRegionState(MapRegionChangeState.IDLE);
            return true;
        }
    };
    protected TouchInput.RotateResponder rotateResponder = new TouchInput.RotateResponder() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.3
        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.RotateResponder
        public boolean onRotate(float f, float f2, float f3) {
            MapController.this.setMapRegionState(MapRegionChangeState.JUMPING);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.RotateResponder
        public boolean onRotateBegin() {
            MapController.this.setMapRegionState(MapRegionChangeState.JUMPING);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.RotateResponder
        public boolean onRotateEnd() {
            MapController.this.setMapRegionState(MapRegionChangeState.IDLE);
            return true;
        }
    };
    TouchInput.ScaleResponder scaleResponder = new TouchInput.ScaleResponder() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.4
        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ScaleResponder
        public boolean onScale(float f, float f2, float f3, float f4) {
            MapController.this.setMapRegionState(MapRegionChangeState.JUMPING);
            MapController mapController = MapController.this;
            mapController.nativeHandlePinchGesture(mapController.mapPointer, MapController.this.xCenter, MapController.this.yCenter, f3, f4);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ScaleResponder
        public boolean onScaleBegin() {
            MapController.this.setMapRegionState(MapRegionChangeState.JUMPING);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ScaleResponder
        public boolean onScaleEnd() {
            MapController.this.setMapRegionState(MapRegionChangeState.IDLE);
            return true;
        }
    };
    protected TouchInput.ShoveResponder shoveResponder = new TouchInput.ShoveResponder() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.5
        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ShoveResponder
        public boolean onShove(float f) {
            MapController.this.setMapRegionState(MapRegionChangeState.JUMPING);
            MapController mapController = MapController.this;
            mapController.nativeHandleShoveGesture(mapController.mapPointer, f);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ShoveResponder
        public boolean onShoveBegin() {
            MapController.this.setMapRegionState(MapRegionChangeState.JUMPING);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.pddmap.TouchInput.ShoveResponder
        public boolean onShoveEnd() {
            MapController.this.setMapRegionState(MapRegionChangeState.IDLE);
            return true;
        }
    };
    private MapRegionChangeState currentState = MapRegionChangeState.IDLE;
    private final Map<Long, Object> httpRequestHandles = Collections.synchronizedMap(new HashMap());
    private final Object cameraAnimationCallbackLock = new Object();
    private boolean isGLRendererSet = false;
    private float xCenter = 0.0f;
    private float yCenter = 0.0f;
    private Context context = null;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface CameraAnimationCallback {
        void onCancel();

        void onFinish();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum CameraType {
        PERSPECTIVE,
        ISOMETRIC,
        FLAT
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum DebugFlag {
        FREEZE_TILES,
        PROXY_COLORS,
        TILE_BOUNDS,
        TILE_INFOS,
        LABELS,
        PDDMAP_INFOS,
        DRAW_ALL_LABELS,
        PDDMAP_STATS,
        SELECTION_BUFFER
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum EaseType {
        LINEAR,
        CUBIC,
        QUINT,
        SINE
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum Error {
        NONE,
        SCENE_UPDATE_PATH_NOT_FOUND,
        SCENE_UPDATE_PATH_YAML_SYNTAX_ERROR,
        SCENE_UPDATE_VALUE_YAML_SYNTAX_ERROR,
        NO_VALID_SCENE
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface FrameCaptureCallback {
        void onCaptured(Bitmap bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum MapRegionChangeState {
        IDLE,
        JUMPING,
        ANIMATING
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface SceneLoadListener {
        void onSceneReady(int i, SceneError sceneError);
    }

    private native synchronized long nativeAddClientDataSource(long j, String str, boolean z);

    private native synchronized void nativeAddFeature(long j, double[] dArr, int[] iArr, String[] strArr);

    private native synchronized void nativeAddGeoJson(long j, String str);

    private native synchronized void nativeCancelCameraAnimation(long j);

    private native synchronized void nativeClearFeatures(long j);

    private native synchronized void nativeDispose(long j);

    private native synchronized void nativeFlyTo(long j, double d, double d2, float f, float f2, float f3);

    private native synchronized void nativeGenerateTiles(long j);

    private native synchronized void nativeGetCameraPosition(long j, double[] dArr, float[] fArr);

    private native synchronized int nativeGetCameraType(long j);

    private native synchronized void nativeGetEnclosingCameraPosition(long j, double d, double d2, double d3, double d4, int[] iArr, double[] dArr);

    private native synchronized float nativeGetMaxZoom(long j);

    private native synchronized float nativeGetMinZoom(long j);

    private native synchronized void nativeHandleDoubleTapGesture(long j, float f, float f2);

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void nativeHandleFlingGesture(long j, float f, float f2, float f3, float f4);

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void nativeHandlePanGesture(long j, float f, float f2, float f3, float f4);

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void nativeHandlePinchGesture(long j, float f, float f2, float f3, float f4);

    private native synchronized void nativeHandleRotateGesture(long j, float f, float f2, float f3);

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void nativeHandleShoveGesture(long j, float f);

    private native synchronized void nativeHandleTapGesture(long j, float f, float f2);

    private native synchronized long nativeInit(AssetManager assetManager);

    private native synchronized boolean nativeLngLatToScreenPosition(long j, double[] dArr, boolean z);

    private native synchronized int nativeLoadScene(long j, String str, String[] strArr);

    private native synchronized int nativeLoadSceneAsync(long j, String str, String[] strArr);

    private native synchronized int nativeLoadSceneYaml(long j, String str, String str2, String[] strArr);

    private native synchronized int nativeLoadSceneYamlAsync(long j, String str, String str2, String[] strArr);

    private native synchronized long nativeMarkerAdd(long j);

    private native synchronized boolean nativeMarkerRemove(long j, long j2);

    private native synchronized void nativeMarkerRemoveAll(long j);

    private native synchronized boolean nativeMarkerSetBitmap(long j, long j2, Bitmap bitmap, float f);

    private native synchronized boolean nativeMarkerSetDrawOrder(long j, long j2, int i);

    private native synchronized boolean nativeMarkerSetPoint(long j, long j2, double d, double d2);

    private native synchronized boolean nativeMarkerSetPointEased(long j, long j2, double d, double d2, float f, int i);

    private native synchronized boolean nativeMarkerSetPolygon(long j, long j2, double[] dArr, int[] iArr, int i);

    private native synchronized boolean nativeMarkerSetPolyline(long j, long j2, double[] dArr, int i);

    private native synchronized boolean nativeMarkerSetStylingFromPath(long j, long j2, String str);

    private native synchronized boolean nativeMarkerSetStylingFromString(long j, long j2, String str);

    private native synchronized boolean nativeMarkerSetVisible(long j, long j2, boolean z);

    private native synchronized void nativeOnLowMemory(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native synchronized void nativeOnUrlComplete(long j, long j2, byte[] bArr, String str);

    private native synchronized void nativePickFeature(long j, float f, float f2);

    private native synchronized void nativePickLabel(long j, float f, float f2);

    private native synchronized void nativePickMarker(long j, float f, float f2);

    private native synchronized void nativeRemoveClientDataSource(long j, long j2);

    private native synchronized boolean nativeScreenPositionToLngLat(long j, double[] dArr);

    private native synchronized void nativeSetCameraType(long j, int i);

    private native synchronized void nativeSetDebugFlag(int i, boolean z);

    private native synchronized void nativeSetDefaultBackgroundColor(long j, float f, float f2, float f3);

    private native synchronized void nativeSetMaxZoom(long j, float f);

    private native synchronized void nativeSetMinZoom(long j, float f);

    private native synchronized void nativeSetPickRadius(long j, float f);

    private native synchronized void nativeSetPixelScale(long j, float f);

    private native synchronized void nativeShutdown(long j);

    private native synchronized void nativeUpdateCameraPosition(long j, int i, double d, double d2, float f, float f2, float f3, float f4, float f5, float f6, double d3, double d4, double d5, double d6, int[] iArr, float f7, int i2);

    private native synchronized void nativeUseCachedGlState(long j, boolean z);

    public MapData addDataLayer(String str) {
        return addDataLayer(str, false);
    }

    public synchronized void addFeature(long j, double[] dArr, int[] iArr, String[] strArr) {
        if (checkPointer(this.mapPointer) && checkDataLayer(j)) {
            nativeAddFeature(j, dArr, iArr, strArr);
        }
    }

    public synchronized void addGeoJson(long j, String str) {
        if (checkPointer(this.mapPointer) && checkDataLayer(j)) {
            nativeAddGeoJson(j, str);
        }
    }

    public void centerXY(int i, int i2) {
        this.xCenter = i / 2.0f;
        this.yCenter = i2 / 2.0f;
    }

    public synchronized void clearFeatures(long j) {
        if (checkPointer(this.mapPointer) && checkDataLayer(j)) {
            nativeClearFeatures(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void dispose() {
        if (this.mapPointer == 0) {
            return;
        }
        TouchInput touchInput = this.touchInput;
        if (touchInput != null) {
            touchInput.setTapResponder(null);
            this.touchInput.setDoubleTapResponder(null);
            this.touchInput.setLongPressResponder(null);
        }
        this.touchInput = null;
        this.mapChangeListener = null;
        this.featurePickListener = null;
        this.sceneLoadListener = null;
        this.labelPickListener = null;
        this.markerPickListener = null;
        this.cameraAnimationCallback = null;
        this.frameCaptureCallback = null;
        com.xunmeng.pinduoduo.pddmap.c.b.b(TAG, ">>> dispose");
        nativeShutdown(this.mapPointer);
        com.xunmeng.pinduoduo.pddmap.c.b.b(TAG, "<<< http requests: " + l.M(this.httpRequestHandles));
        removeAllDataLayers();
        removeAllMarkers();
        long j = this.mapPointer;
        this.mapPointer = 0L;
        nativeDispose(j);
        com.xunmeng.pinduoduo.pddmap.c.b.b(TAG, "<<< disposed");
        com.xunmeng.pinduoduo.pddmap.e.a.g();
    }

    public void flyToCameraPosition(CameraPosition cameraPosition, CameraAnimationCallback cameraAnimationCallback) {
        flyToCameraPosition(cameraPosition, 0, cameraAnimationCallback);
    }

    public void flyToCameraPosition(CameraPosition cameraPosition, CameraAnimationCallback cameraAnimationCallback, float f) {
        flyToCameraPosition(cameraPosition, -1, cameraAnimationCallback, f);
    }

    public synchronized void generateTiles(long j) {
        if (checkPointer(this.mapPointer) && checkDataLayer(j)) {
            nativeGenerateTiles(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized boolean init(GLViewHolder gLViewHolder, HttpHandler httpHandler, MapView.MapReadyCallback mapReadyCallback) {
        this.httpHandler = httpHandler;
        Context context = gLViewHolder.h().getContext();
        MapRenderer mapRenderer = new MapRenderer(this, this.mapPointer);
        this.mapRenderer = mapRenderer;
        this.viewHolder = gLViewHolder;
        gLViewHolder.a(mapRenderer);
        this.isGLRendererSet = true;
        gLViewHolder.c(GLViewHolder.RenderMode.RENDER_CONTINUOUSLY);
        TouchInput touchInput = new TouchInput(context);
        this.touchInput = touchInput;
        this.context = context;
        touchInput.setPanResponder(getPanResponder());
        this.touchInput.setScaleResponder(getScaleResponder());
        this.touchInput.setRotateResponder(getRotateResponder());
        this.touchInput.setShoveResponder(getShoveResponder());
        this.touchInput.setSimultaneousDetectionDisabled(TouchInput.Gestures.SHOVE, TouchInput.Gestures.ROTATE);
        this.touchInput.setSimultaneousDetectionDisabled(TouchInput.Gestures.ROTATE, TouchInput.Gestures.SHOVE);
        this.touchInput.setSimultaneousDetectionDisabled(TouchInput.Gestures.SHOVE, TouchInput.Gestures.SCALE);
        this.touchInput.setSimultaneousDetectionDisabled(TouchInput.Gestures.SHOVE, TouchInput.Gestures.PAN);
        this.touchInput.setSimultaneousDetectionDisabled(TouchInput.Gestures.SCALE, TouchInput.Gestures.LONG_PRESS);
        if (mapReadyCallback != null) {
            mapReadyCallback.onMapReady(this);
        }
        return true;
    }

    void labelPickCallback(final Map<String, String> map, final float f, final float f2, final int i, final double d, final double d2) {
        final LabelPickListener labelPickListener = this.labelPickListener;
        if (labelPickListener != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Map).post("MapController#LabelPickCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.12
                @Override // java.lang.Runnable
                public void run() {
                    LabelPickResult labelPickResult;
                    Map map2 = map;
                    if (map2 != null) {
                        labelPickResult = new LabelPickResult(map2, d, d2, f, f2, i);
                    } else {
                        labelPickResult = null;
                    }
                    labelPickListener.onLabelPickComplete(labelPickResult);
                }
            });
        }
    }

    protected int loadSceneFile(String str) {
        return loadSceneFile(str, null);
    }

    protected int loadSceneFileAsync(String str) {
        return loadSceneFileAsync(str, null);
    }

    void markerPickCallback(final long j, final float f, final float f2, final double d, final double d2) {
        final MarkerPickListener markerPickListener = this.markerPickListener;
        if (markerPickListener != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Map).post("MapController#MarkerPickCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.13
                @Override // java.lang.Runnable
                public void run() {
                    MarkerPickResult markerPickResult;
                    Marker marker = (Marker) MapController.this.markers.b(j);
                    if (marker != null) {
                        markerPickResult = new MarkerPickResult(marker, d, d2, f, f2);
                    } else {
                        markerPickResult = null;
                    }
                    markerPickListener.onMarkerPickComplete(markerPickResult);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerBitmap(long j, Bitmap bitmap, float f) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetBitmap(this.mapPointer, j, bitmap, f);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerDrawOrder(long j, int i) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetDrawOrder(this.mapPointer, j, i);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerPoint(long j, double d, double d2) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetPoint(this.mapPointer, j, d, d2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerPointEased(long j, double d, double d2, int i, EaseType easeType) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetPointEased(this.mapPointer, j, d, d2, i / 1000.0f, easeType.ordinal());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerPolygon(long j, double[] dArr, int[] iArr, int i) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetPolygon(this.mapPointer, j, dArr, iArr, i);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerPolyline(long j, double[] dArr, int i) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetPolyline(this.mapPointer, j, dArr, i);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerStylingFromPath(long j, String str) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetStylingFromPath(this.mapPointer, j, str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerStylingFromString(long j, String str) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetStylingFromString(this.mapPointer, j, str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean setMarkerVisible(long j, boolean z) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            return nativeMarkerSetVisible(this.mapPointer, j, z);
        }
        return false;
    }

    public void updateCameraPosition(CameraUpdate cameraUpdate, int i, EaseType easeType) {
        updateCameraPosition(cameraUpdate, i, easeType, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pddmap.MapController$14  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass14 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18976a;

        static {
            int[] iArr = new int[MapRegionChangeState.values().length];
            f18976a = iArr;
            try {
                iArr[MapRegionChangeState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18976a[MapRegionChangeState.JUMPING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18976a[MapRegionChangeState.ANIMATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private String[] bundleSceneUpdates(List<c> list) {
        if (list == null) {
            return null;
        }
        String[] strArr = new String[l.u(list) * 2];
        int i = 0;
        Iterator V = l.V(list);
        while (V.hasNext()) {
            c cVar = (c) V.next();
            int i2 = i + 1;
            strArr[i] = cVar.f19012a;
            i = i2 + 1;
            strArr[i2] = cVar.b;
        }
        return strArr;
    }

    private void setPendingCameraAnimationCallback(final CameraAnimationCallback cameraAnimationCallback) {
        synchronized (this.cameraAnimationCallbackLock) {
            this.pendingCameraAnimationCallback = new CameraAnimationCallback() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.1
                @Override // com.xunmeng.pinduoduo.pddmap.MapController.CameraAnimationCallback
                public void onCancel() {
                    MapController.this.setMapRegionState(MapRegionChangeState.IDLE);
                    CameraAnimationCallback cameraAnimationCallback2 = cameraAnimationCallback;
                    if (cameraAnimationCallback2 != null) {
                        cameraAnimationCallback2.onCancel();
                    }
                }

                @Override // com.xunmeng.pinduoduo.pddmap.MapController.CameraAnimationCallback
                public void onFinish() {
                    MapController.this.setMapRegionState(MapRegionChangeState.IDLE);
                    CameraAnimationCallback cameraAnimationCallback2 = cameraAnimationCallback;
                    if (cameraAnimationCallback2 != null) {
                        cameraAnimationCallback2.onFinish();
                    }
                }
            };
        }
    }

    public MapData addDataLayer(String str, boolean z) {
        MapData mapData = (MapData) l.h(this.clientTileSources, str);
        if (mapData != null) {
            return mapData;
        }
        if (!checkPointer(this.mapPointer)) {
            return null;
        }
        long nativeAddClientDataSource = nativeAddClientDataSource(this.mapPointer, str, z);
        if (nativeAddClientDataSource == 0) {
            com.xunmeng.pinduoduo.pddmap.c.b.b(TAG, "Unable to create new data source");
            return null;
        }
        MapData mapData2 = new MapData(str, nativeAddClientDataSource, this);
        l.I(this.clientTileSources, str, mapData2);
        return mapData2;
    }

    public Marker addMarker() {
        long j;
        if (checkPointer(this.mapPointer)) {
            j = nativeMarkerAdd(this.mapPointer);
        } else {
            j = 1;
        }
        Marker marker = new Marker(this.viewHolder.h().getContext(), j, this);
        this.markers.g(j, marker);
        return marker;
    }

    void cameraAnimationCallback(final boolean z) {
        final CameraAnimationCallback cameraAnimationCallback = this.cameraAnimationCallback;
        synchronized (this.cameraAnimationCallbackLock) {
            this.cameraAnimationCallback = this.pendingCameraAnimationCallback;
            this.pendingCameraAnimationCallback = null;
        }
        if (cameraAnimationCallback != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Map).post("MapController#CameraAnimationCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.10
                @Override // java.lang.Runnable
                public void run() {
                    if (z) {
                        cameraAnimationCallback.onFinish();
                    } else {
                        cameraAnimationCallback.onCancel();
                    }
                }
            });
        }
    }

    public void cancelCameraAnimation() {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeCancelCameraAnimation(this.mapPointer);
    }

    void cancelUrlRequest(long j) {
        Object remove = this.httpRequestHandles.remove(Long.valueOf(j));
        if (remove != null) {
            this.httpHandler.cancelRequest(remove);
        }
    }

    public void captureFrame(FrameCaptureCallback frameCaptureCallback, boolean z) {
        this.mapRenderer.b(frameCaptureCallback, z);
        requestRender();
    }

    boolean checkDataLayer(long j) {
        boolean z;
        Iterator<MapData> it = this.clientTileSources.values().iterator();
        while (true) {
            if (it.hasNext()) {
                MapData next = it.next();
                if (next != null && next.b == j) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (j != 0 && z) {
            return true;
        }
        com.xunmeng.pinduoduo.pddmap.c.b.b(TAG, "Tried to perform an operation on an invalid data layer id! This means you may have used an object that has been disposed and is no longer valid.");
        return false;
    }

    boolean checkMark(long j) {
        if (j > 0 && this.markers.l(j)) {
            return true;
        }
        com.xunmeng.pinduoduo.pddmap.c.b.b(TAG, "Tried to perform an operation on an invalid mark id! This means you may have used an object that has been disposed and is no longer valid.");
        return false;
    }

    boolean checkPointer(long j) {
        if (j == 0) {
            com.xunmeng.pinduoduo.pddmap.c.b.b(TAG, "Tried to perform an operation on an invalid pointer! This means you may have used an object that has been disposed and is no longer valid.");
            return false;
        }
        return true;
    }

    void featurePickCallback(final Map<String, String> map, final float f, final float f2) {
        final FeaturePickListener featurePickListener = this.featurePickListener;
        if (featurePickListener != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Map).post("MapController#FeaturePickCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.11
                @Override // java.lang.Runnable
                public void run() {
                    FeaturePickResult featurePickResult;
                    Map map2 = map;
                    if (map2 != null) {
                        featurePickResult = new FeaturePickResult(map2, f, f2);
                    } else {
                        featurePickResult = null;
                    }
                    featurePickListener.onFeaturePickComplete(featurePickResult);
                }
            });
        }
    }

    public void flyToCameraPosition(CameraPosition cameraPosition, int i, CameraAnimationCallback cameraAnimationCallback) {
        flyToCameraPosition(cameraPosition, i, cameraAnimationCallback, 1.0f);
    }

    protected void flyToCameraPosition(CameraPosition cameraPosition, int i, CameraAnimationCallback cameraAnimationCallback, float f) {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        if (i == 0) {
            setMapRegionState(MapRegionChangeState.JUMPING);
        } else {
            setMapRegionState(MapRegionChangeState.ANIMATING);
        }
        setPendingCameraAnimationCallback(cameraAnimationCallback);
        nativeFlyTo(this.mapPointer, cameraPosition.longitude, cameraPosition.latitude, cameraPosition.zoom, i / 1000.0f, f);
    }

    public CameraPosition getCameraPosition() {
        return getCameraPosition(new CameraPosition());
    }

    public CameraPosition getCameraPosition(CameraPosition cameraPosition) {
        if (!checkPointer(this.mapPointer)) {
            return new CameraPosition();
        }
        double[] dArr = {0.0d, 0.0d};
        float[] fArr = {0.0f, 0.0f, 0.0f};
        nativeGetCameraPosition(this.mapPointer, dArr, fArr);
        cameraPosition.longitude = l.e(dArr, 0);
        cameraPosition.latitude = l.e(dArr, 1);
        cameraPosition.zoom = l.d(fArr, 0);
        cameraPosition.rotation = l.d(fArr, 1);
        cameraPosition.tilt = l.d(fArr, 2);
        return cameraPosition;
    }

    public CameraType getCameraType() {
        if (!checkPointer(this.mapPointer)) {
            return CameraType.FLAT;
        }
        return CameraType.values()[nativeGetCameraType(this.mapPointer)];
    }

    public CameraPosition getEnclosingCameraPosition(LngLat lngLat, LngLat lngLat2, Rect rect) {
        return getEnclosingCameraPosition(lngLat, lngLat2, rect, new CameraPosition());
    }

    public CameraPosition getEnclosingCameraPosition(LngLat lngLat, LngLat lngLat2, Rect rect, CameraPosition cameraPosition) {
        double[] dArr = new double[3];
        nativeGetEnclosingCameraPosition(this.mapPointer, lngLat.longitude, lngLat.latitude, lngLat2.longitude, lngLat2.latitude, new int[]{rect.left, rect.top, rect.right, rect.bottom}, dArr);
        cameraPosition.longitude = l.e(dArr, 0);
        cameraPosition.latitude = l.e(dArr, 1);
        cameraPosition.zoom = (float) l.e(dArr, 2);
        cameraPosition.rotation = 0.0f;
        cameraPosition.tilt = 0.0f;
        return cameraPosition;
    }

    public float getMaximumZoomLevel() {
        if (!checkPointer(this.mapPointer)) {
            return 12.0f;
        }
        return nativeGetMaxZoom(this.mapPointer);
    }

    public float getMinimumZoomLevel() {
        if (!checkPointer(this.mapPointer)) {
            return 3.0f;
        }
        return nativeGetMinZoom(this.mapPointer);
    }

    public boolean handleGesture(View view, MotionEvent motionEvent) {
        return this.touchInput.onTouch(view, motionEvent);
    }

    public PointF lngLatToScreenPosition(LngLat lngLat) {
        PointF pointF = new PointF();
        lngLatToScreenPosition(lngLat, pointF, false);
        return pointF;
    }

    public boolean lngLatToScreenPosition(LngLat lngLat, PointF pointF, boolean z) {
        if (!checkPointer(this.mapPointer)) {
            return false;
        }
        double[] dArr = {lngLat.longitude, lngLat.latitude};
        boolean nativeLngLatToScreenPosition = nativeLngLatToScreenPosition(this.mapPointer, dArr, z);
        pointF.set((float) l.e(dArr, 0), (float) l.e(dArr, 1));
        return nativeLngLatToScreenPosition;
    }

    protected int loadSceneFile(String str, List<c> list) {
        if (!checkPointer(this.mapPointer)) {
            return 0;
        }
        int nativeLoadScene = nativeLoadScene(this.mapPointer, str, bundleSceneUpdates(list));
        removeAllMarkers();
        requestRender();
        return nativeLoadScene;
    }

    protected int loadSceneFileAsync(String str, List<c> list) {
        if (!checkPointer(this.mapPointer)) {
            return 0;
        }
        int nativeLoadSceneAsync = nativeLoadSceneAsync(this.mapPointer, str, bundleSceneUpdates(list));
        removeAllMarkers();
        requestRender();
        return nativeLoadSceneAsync;
    }

    protected int loadSceneYaml(String str, String str2, List<c> list) {
        if (!checkPointer(this.mapPointer)) {
            return 0;
        }
        int nativeLoadSceneYaml = nativeLoadSceneYaml(this.mapPointer, str, str2, bundleSceneUpdates(list));
        removeAllMarkers();
        requestRender();
        return nativeLoadSceneYaml;
    }

    public int loadSceneYamlAsync(String str, String str2, String str3, List<c> list) {
        if (!checkPointer(this.mapPointer)) {
            return 0;
        }
        setAppId(str);
        int nativeLoadSceneYamlAsync = nativeLoadSceneYamlAsync(this.mapPointer, str2, str3, bundleSceneUpdates(list));
        removeAllMarkers();
        removeAllDataLayers();
        requestRender();
        return nativeLoadSceneYamlAsync;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onLowMemory() {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeOnLowMemory(this.mapPointer);
    }

    public void pickFeature(float f, float f2) {
        if (this.featurePickListener == null || !checkPointer(this.mapPointer)) {
            return;
        }
        nativePickFeature(this.mapPointer, f, f2);
    }

    public void pickLabel(float f, float f2) {
        if (this.labelPickListener == null || !checkPointer(this.mapPointer)) {
            return;
        }
        nativePickLabel(this.mapPointer, f, f2);
    }

    public void pickMarker(float f, float f2) {
        if (this.markerPickListener == null || !checkPointer(this.mapPointer)) {
            return;
        }
        nativePickMarker(this.mapPointer, f, f2);
    }

    public void queueEvent(Runnable runnable) {
        this.viewHolder.d(runnable);
    }

    public void removeAllMarkers() {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeMarkerRemoveAll(this.mapPointer);
        for (int i = 0; i < this.markers.h(); i++) {
            Marker j = this.markers.j(i);
            if (j != null) {
                j.invalidate();
            }
        }
        this.markers.m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void removeDataLayer(MapData mapData) {
        this.clientTileSources.remove(mapData.f18987a);
        if (checkPointer(this.mapPointer) && checkPointer(mapData.b)) {
            nativeRemoveClientDataSource(this.mapPointer, mapData.b);
        }
    }

    public boolean removeMarker(long j) {
        if (checkPointer(this.mapPointer) && checkMark(j)) {
            this.markers.e(j);
            return nativeMarkerRemove(this.mapPointer, j);
        }
        return false;
    }

    public void requestRender() {
        this.viewHolder.b();
    }

    public void resizeView(int i, int i2) {
        MapRenderer mapRenderer = this.mapRenderer;
        if (mapRenderer != null) {
            mapRenderer.onSurfaceChanged(null, i, i2);
        }
    }

    void sceneReadyCallback(final int i, final int i2, final String str, final String str2) {
        final SceneLoadListener sceneLoadListener = this.sceneLoadListener;
        if (sceneLoadListener != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Map).post("MapController#SceneReadyCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.9
                @Override // java.lang.Runnable
                public void run() {
                    SceneError sceneError;
                    int i3 = i2;
                    if (i3 >= 0) {
                        sceneError = new SceneError(str, str2, i3);
                    } else {
                        sceneError = null;
                    }
                    sceneLoadListener.onSceneReady(i, sceneError);
                }
            });
        }
    }

    public LngLat screenPositionToLngLat(PointF pointF) {
        if (!checkPointer(this.mapPointer)) {
            return null;
        }
        double[] dArr = {pointF.x, pointF.y};
        if (!nativeScreenPositionToLngLat(this.mapPointer, dArr)) {
            return null;
        }
        return new LngLat(l.e(dArr, 0), l.e(dArr, 1));
    }

    void setAppId(String str) {
        com.xunmeng.pinduoduo.pddmap.e.a.c("map_biz_line", str);
        com.xunmeng.pinduoduo.pddmap.e.a.c("map_sdk_version", "6.86.0");
    }

    public void setCameraType(CameraType cameraType) {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeSetCameraType(this.mapPointer, cameraType.ordinal());
    }

    public void setDefaultBackgroundColor(float f, float f2, float f3) {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeSetDefaultBackgroundColor(this.mapPointer, f, f2, f3);
    }

    public void setDoubleTapResponder(TouchInput.DoubleTapResponder doubleTapResponder) {
        this.touchInput.setDoubleTapResponder(doubleTapResponder);
    }

    public void setLabelPickListener(final LabelPickListener labelPickListener) {
        LabelPickListener labelPickListener2;
        if (labelPickListener == null) {
            labelPickListener2 = null;
        } else {
            labelPickListener2 = new LabelPickListener() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.6
                @Override // com.xunmeng.pinduoduo.pddmap.LabelPickListener
                public void onLabelPickComplete(final LabelPickResult labelPickResult) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Map).post("MapController#LabelPickComplete", new Runnable() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            labelPickListener.onLabelPickComplete(labelPickResult);
                        }
                    });
                }
            };
        }
        this.labelPickListener = labelPickListener2;
    }

    public void setLongPressResponder(TouchInput.LongPressResponder longPressResponder) {
        this.touchInput.setLongPressResponder(longPressResponder);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setMapRegionState(MapRegionChangeState mapRegionChangeState) {
        if (this.mapChangeListener != null) {
            int b = l.b(AnonymousClass14.f18976a, this.currentState.ordinal());
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        if (mapRegionChangeState == MapRegionChangeState.IDLE) {
                            this.mapChangeListener.onRegionDidChange(true);
                        } else if (mapRegionChangeState == MapRegionChangeState.ANIMATING) {
                            this.mapChangeListener.onRegionIsChanging();
                        }
                    }
                } else if (mapRegionChangeState == MapRegionChangeState.IDLE) {
                    this.mapChangeListener.onRegionDidChange(false);
                } else if (mapRegionChangeState == MapRegionChangeState.JUMPING) {
                    this.mapChangeListener.onRegionIsChanging();
                }
            } else if (mapRegionChangeState == MapRegionChangeState.JUMPING) {
                this.mapChangeListener.onRegionWillChange(false);
            } else if (mapRegionChangeState == MapRegionChangeState.ANIMATING) {
                this.mapChangeListener.onRegionWillChange(true);
            }
        }
        this.currentState = mapRegionChangeState;
    }

    public void setMarkerPickListener(final MarkerPickListener markerPickListener) {
        MarkerPickListener markerPickListener2;
        if (markerPickListener == null) {
            markerPickListener2 = null;
        } else {
            markerPickListener2 = new MarkerPickListener() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.7
                @Override // com.xunmeng.pinduoduo.pddmap.MarkerPickListener
                public void onMarkerPickComplete(final MarkerPickResult markerPickResult) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Map).post("MapController#MarkerPickComplete", new Runnable() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            markerPickListener.onMarkerPickComplete(markerPickResult);
                        }
                    });
                }
            };
        }
        this.markerPickListener = markerPickListener2;
    }

    public void setMaximumZoomLevel(float f) {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeSetMaxZoom(this.mapPointer, f);
    }

    public void setMinimumZoomLevel(float f) {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeSetMinZoom(this.mapPointer, f);
    }

    public void setPanResponder(TouchInput.PanResponder panResponder) {
        this.touchInput.setPanResponder(panResponder);
    }

    public void setPickRadius(float f) {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeSetPickRadius(this.mapPointer, f);
    }

    public void setRenderMode(int i) {
        if (i != 0) {
            if (i == 1) {
                this.viewHolder.c(GLViewHolder.RenderMode.RENDER_CONTINUOUSLY);
                return;
            }
            return;
        }
        this.viewHolder.c(GLViewHolder.RenderMode.RENDER_WHEN_DIRTY);
    }

    public void setScaleResponder(TouchInput.ScaleResponder scaleResponder) {
        this.touchInput.setScaleResponder(scaleResponder);
    }

    public void setTapResponder(TouchInput.TapResponder tapResponder) {
        this.touchInput.setTapResponder(tapResponder);
    }

    void startUrlRequest(String str, final long j, boolean z) {
        final String configUrl = this.httpHandler.configUrl(str, z);
        if (configUrl == null || configUrl.isEmpty()) {
            configUrl = com.pushsdk.a.d;
        }
        Object startRequest = this.httpHandler.startRequest(configUrl, new HttpHandler.a() { // from class: com.xunmeng.pinduoduo.pddmap.MapController.8
            @Override // com.xunmeng.pinduoduo.pddmap.networking.HttpHandler.a
            public void onCancel() {
                if (MapController.this.httpRequestHandles.remove(Long.valueOf(j)) == null) {
                    return;
                }
                MapController mapController = MapController.this;
                mapController.nativeOnUrlComplete(mapController.mapPointer, j, null, null);
            }

            @Override // com.xunmeng.pinduoduo.pddmap.networking.HttpHandler.a
            public void onFailure(IOException iOException) {
                String message;
                if (MapController.this.httpRequestHandles.remove(Long.valueOf(j)) == null) {
                    return;
                }
                if (iOException == null) {
                    message = com.pushsdk.a.d;
                } else {
                    message = iOException.getMessage();
                }
                MapController mapController = MapController.this;
                mapController.nativeOnUrlComplete(mapController.mapPointer, j, null, message);
            }

            @Override // com.xunmeng.pinduoduo.pddmap.networking.HttpHandler.a
            public void onResponse(int i, byte[] bArr) {
                if (MapController.this.httpRequestHandles.remove(Long.valueOf(j)) == null) {
                    return;
                }
                if (i >= 200 && i < 300) {
                    MapController mapController = MapController.this;
                    mapController.nativeOnUrlComplete(mapController.mapPointer, j, bArr, null);
                    return;
                }
                MapController mapController2 = MapController.this;
                long j2 = mapController2.mapPointer;
                long j3 = j;
                mapController2.nativeOnUrlComplete(j2, j3, null, "Unexpected response code: " + i + " for URL: " + configUrl);
            }
        }, z);
        if (startRequest != null) {
            l.I(this.httpRequestHandles, Long.valueOf(j), startRequest);
        }
    }

    public void updateCameraPosition(CameraUpdate cameraUpdate) {
        updateCameraPosition(cameraUpdate, 0, DEFAULT_EASE_TYPE, null);
    }

    public void updateCameraPosition(CameraUpdate cameraUpdate, int i) {
        updateCameraPosition(cameraUpdate, i, DEFAULT_EASE_TYPE, null);
    }

    public void updateCameraPosition(CameraUpdate cameraUpdate, int i, CameraAnimationCallback cameraAnimationCallback) {
        updateCameraPosition(cameraUpdate, i, DEFAULT_EASE_TYPE, cameraAnimationCallback);
    }

    public void updateCameraPosition(CameraUpdate cameraUpdate, int i, EaseType easeType, CameraAnimationCallback cameraAnimationCallback) {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        if (i > 0) {
            setMapRegionState(MapRegionChangeState.ANIMATING);
        } else {
            setMapRegionState(MapRegionChangeState.JUMPING);
        }
        setPendingCameraAnimationCallback(cameraAnimationCallback);
        nativeUpdateCameraPosition(this.mapPointer, cameraUpdate.set, cameraUpdate.longitude, cameraUpdate.latitude, cameraUpdate.zoom, cameraUpdate.zoomBy, cameraUpdate.rotation, cameraUpdate.rotationBy, cameraUpdate.tilt, cameraUpdate.tiltBy, cameraUpdate.boundsLon1, cameraUpdate.boundsLat1, cameraUpdate.boundsLon2, cameraUpdate.boundsLat2, cameraUpdate.padding, i / 1000.0f, easeType.ordinal());
    }

    public void useCachedGlState(boolean z) {
        if (!checkPointer(this.mapPointer)) {
            return;
        }
        nativeUseCachedGlState(this.mapPointer, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MapController(Context context) {
        this.viewStartTime = 0L;
        this.displayMetrics = new DisplayMetrics();
        this.viewStartTime = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT > 18) {
            this.clientTileSources = new ArrayMap();
        } else {
            this.clientTileSources = new HashMap();
        }
        this.markers = new g<>();
        this.displayMetrics = context.getResources().getDisplayMetrics();
        AssetManager assets = context.getAssets();
        this.assetManager = assets;
        long nativeInit = nativeInit(assets);
        this.mapPointer = nativeInit;
        if (nativeInit == 0) {
            com.xunmeng.pinduoduo.pddmap.c.b.b(TAG, "Unable to create a native Map object! There may be insufficient memory available.");
        } else {
            nativeSetPixelScale(nativeInit, this.displayMetrics.density);
        }
    }

    String getFontFallbackFilePath(int i, int i2) {
        return a.e(i, i2);
    }

    String getFontFilePath(String str) {
        return a.d(str);
    }

    protected void removeAllDataLayers() {
        MapData mapData;
        if (com.xunmeng.pinduoduo.pddmap.a.b.b()) {
            Map<String, MapData> map = this.clientTileSources;
            if (map != null && l.M(map) > 0) {
                for (String str : new HashSet(this.clientTileSources.keySet())) {
                    if (this.clientTileSources.containsKey(str) && (mapData = (MapData) l.h(this.clientTileSources, str)) != null) {
                        mapData.remove();
                    }
                }
            } else {
                return;
            }
        } else {
            for (MapData mapData2 : this.clientTileSources.values()) {
                mapData2.remove();
            }
        }
        this.clientTileSources.clear();
    }

    public boolean removeMarker(Marker marker) {
        return removeMarker(marker.getMarkerId());
    }

    public void setDebugFlag(DebugFlag debugFlag, boolean z) {
        nativeSetDebugFlag(debugFlag.ordinal(), z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setViewComplete() {
        com.xunmeng.pinduoduo.pddmap.e.a.e("map_complete_view", (float) (System.currentTimeMillis() - this.viewStartTime));
        com.xunmeng.pinduoduo.pddmap.e.a.f();
        MapChangeListener mapChangeListener = this.mapChangeListener;
        if (mapChangeListener != null) {
            mapChangeListener.onViewComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setViewStart() {
        this.viewStartTime = System.currentTimeMillis();
        MapChangeListener mapChangeListener = this.mapChangeListener;
        if (mapChangeListener != null) {
            mapChangeListener.onViewStart();
        }
    }

    public void setFeaturePickListener(FeaturePickListener featurePickListener) {
        this.featurePickListener = featurePickListener;
    }

    public void setMapChangeListener(MapChangeListener mapChangeListener) {
        this.mapChangeListener = mapChangeListener;
    }

    public void setSceneLoadListener(SceneLoadListener sceneLoadListener) {
        this.sceneLoadListener = sceneLoadListener;
    }

    void reportAnalysisData(String str, String str2) {
        com.xunmeng.pinduoduo.pddmap.e.a.d(str, str2);
    }

    void reportAnalysisTime(String str, float f) {
        com.xunmeng.pinduoduo.pddmap.e.a.e(str, f);
    }

    public TouchInput.PanResponder getPanResponder() {
        return this.panResponder;
    }

    public TouchInput.RotateResponder getRotateResponder() {
        return this.rotateResponder;
    }

    public TouchInput.ScaleResponder getScaleResponder() {
        return this.scaleResponder;
    }

    public TouchInput.ShoveResponder getShoveResponder() {
        return this.shoveResponder;
    }

    public TouchInput getTouchInput() {
        return this.touchInput;
    }
}
