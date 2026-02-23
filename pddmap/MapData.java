package com.xunmeng.pinduoduo.pddmap;

import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MapData {

    /* renamed from: a  reason: collision with root package name */
    final String f18987a;
    long b;
    private MapController c;

    private boolean checkPointer(long j) {
        if (j == 0) {
            Log.e("MapData", "Tried to perform an operation on an invalid pointer! This means you may have used a MapData that has already been removed.");
            return false;
        }
        return true;
    }

    public void clear() {
        MapController mapController;
        if (!checkPointer(this.b) || (mapController = this.c) == null) {
            return;
        }
        mapController.clearFeatures(this.b);
        this.c.generateTiles(this.b);
    }

    public void remove() {
        MapController mapController = this.c;
        if (mapController == null) {
            return;
        }
        mapController.removeDataLayer(this);
        this.c = null;
        this.b = 0L;
    }

    public void setFeatures(List<com.xunmeng.pinduoduo.pddmap.b.a> list) {
        MapController mapController;
        if (!checkPointer(this.b) || (mapController = this.c) == null) {
            return;
        }
        mapController.clearFeatures(this.b);
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.pddmap.b.a aVar = (com.xunmeng.pinduoduo.pddmap.b.a) V.next();
            this.c.addFeature(this.b, aVar.d(), aVar.e(), aVar.f());
        }
        this.c.generateTiles(this.b);
    }

    public void setFeatures(double[] dArr, String[] strArr) {
        MapController mapController;
        if (!checkPointer(this.b) || (mapController = this.c) == null) {
            return;
        }
        mapController.addFeature(this.b, dArr, null, strArr);
        this.c.generateTiles(this.b);
    }

    public void setGeoJson(String str) {
        MapController mapController;
        if (!checkPointer(this.b) || (mapController = this.c) == null) {
            return;
        }
        mapController.clearFeatures(this.b);
        this.c.addGeoJson(this.b, str);
        this.c.generateTiles(this.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MapData(String str, long j, MapController mapController) {
        this.f18987a = str;
        this.b = j;
        this.c = mapController;
    }

    public String name() {
        return this.f18987a;
    }
}
