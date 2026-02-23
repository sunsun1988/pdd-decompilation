package com.xunmeng.pinduoduo.arch.vita.database.access;

import android.arch.persistence.a.f;
import android.arch.persistence.room.RoomDatabase;
import android.arch.persistence.room.h;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements VitaAccessDao {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.arch.vita.database.a f8457a = new com.xunmeng.pinduoduo.arch.vita.database.a();
    private final RoomDatabase b;
    private final android.arch.persistence.room.c c;

    @Override // com.xunmeng.pinduoduo.arch.vita.database.access.VitaAccessDao
    public List<VitaAccessInfo> getByCompId(String str) {
        h o = h.o("SELECT * From VitaAccessInfo where comp_id LIKE ?", 1);
        if (str == null) {
            o.c(1);
        } else {
            o.f(1, str);
        }
        Cursor query = this.b.query(o);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("comp_id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("version");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("access_count");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("access_history");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(new VitaAccessInfo(query.getString(columnIndexOrThrow), query.getString(columnIndexOrThrow2), query.getLong(columnIndexOrThrow3), this.f8457a.b(query.getString(columnIndexOrThrow4))));
            }
            return arrayList;
        } finally {
            query.close();
            o.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.access.VitaAccessDao
    public VitaAccessInfo getByCompIdVersion(String str, String str2) {
        VitaAccessInfo vitaAccessInfo;
        h o = h.o("SELECT * From VitaAccessInfo where comp_id LIKE ? AND version LIKE ?", 2);
        if (str == null) {
            o.c(1);
        } else {
            o.f(1, str);
        }
        if (str2 == null) {
            o.c(2);
        } else {
            o.f(2, str2);
        }
        Cursor query = this.b.query(o);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("comp_id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("version");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("access_count");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("access_history");
            if (query.moveToFirst()) {
                vitaAccessInfo = new VitaAccessInfo(query.getString(columnIndexOrThrow), query.getString(columnIndexOrThrow2), query.getLong(columnIndexOrThrow3), this.f8457a.b(query.getString(columnIndexOrThrow4)));
            } else {
                vitaAccessInfo = null;
            }
            return vitaAccessInfo;
        } finally {
            query.close();
            o.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.access.VitaAccessDao
    public void insert(VitaAccessInfo vitaAccessInfo) {
        this.b.beginTransaction();
        try {
            this.c.insert((android.arch.persistence.room.c) vitaAccessInfo);
            this.b.setTransactionSuccessful();
        } finally {
            this.b.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.access.VitaAccessDao
    public void insertAll(List<VitaAccessInfo> list) {
        this.b.beginTransaction();
        try {
            this.c.insert((Iterable) list);
            this.b.setTransactionSuccessful();
        } finally {
            this.b.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.access.VitaAccessDao
    public List<VitaAccessInfo> loadAll() {
        h o = h.o("SELECT * FROM VitaAccessInfo", 0);
        this.b.beginTransaction();
        try {
            Cursor query = this.b.query(o);
            int columnIndexOrThrow = query.getColumnIndexOrThrow("comp_id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("version");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("access_count");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("access_history");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(new VitaAccessInfo(query.getString(columnIndexOrThrow), query.getString(columnIndexOrThrow2), query.getLong(columnIndexOrThrow3), this.f8457a.b(query.getString(columnIndexOrThrow4))));
            }
            this.b.setTransactionSuccessful();
            query.close();
            o.q();
            return arrayList;
        } finally {
            this.b.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.access.VitaAccessDao
    public void updateAll(Set<com.xunmeng.pinduoduo.arch.vita.a.a> set) {
        this.b.beginTransaction();
        try {
            a.a(this, set);
            this.b.setTransactionSuccessful();
        } finally {
            this.b.endTransaction();
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.b = roomDatabase;
        this.c = new android.arch.persistence.room.c<VitaAccessInfo>(roomDatabase) { // from class: com.xunmeng.pinduoduo.arch.vita.database.access.c.1
            @Override // android.arch.persistence.room.c
            /* renamed from: b */
            public void bind(f fVar, VitaAccessInfo vitaAccessInfo) {
                if (vitaAccessInfo.compId == null) {
                    fVar.c(1);
                } else {
                    fVar.f(1, vitaAccessInfo.compId);
                }
                if (vitaAccessInfo.version == null) {
                    fVar.c(2);
                } else {
                    fVar.f(2, vitaAccessInfo.version);
                }
                fVar.d(3, vitaAccessInfo.accessCount);
                String a2 = c.this.f8457a.a(vitaAccessInfo.accessHistory);
                if (a2 == null) {
                    fVar.c(4);
                } else {
                    fVar.f(4, a2);
                }
            }

            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "INSERT OR REPLACE INTO `VitaAccessInfo`(`comp_id`,`version`,`access_count`,`access_history`) VALUES (?,?,?,?)";
            }
        };
    }
}
