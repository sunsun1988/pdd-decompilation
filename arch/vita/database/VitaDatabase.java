package com.xunmeng.pinduoduo.arch.vita.database;

import android.arch.persistence.room.RoomDatabase;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.database.access.VitaAccessDao;
import com.xunmeng.pinduoduo.arch.vita.database.uri.UriDao;
import com.xunmeng.pinduoduo.arch.vita.database.version.VitaVersionDao;
import java.io.File;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class VitaDatabase extends RoomDatabase implements c {
    public static final String DATABASE_NAME = "vita-database";
    public static final android.arch.persistence.room.a.a MIGRATION_2_3 = new android.arch.persistence.room.a.a(2, 3) { // from class: com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase.1
        @Override // android.arch.persistence.room.a.a
        public void c(android.arch.persistence.a.b bVar) {
            bVar.j("ALTER TABLE UriInfo ADD COLUMN length INTEGER NOT NULL DEFAULT -1");
            bVar.j("ALTER TABLE UriInfo ADD COLUMN md5 TEXT");
        }
    };
    public static final android.arch.persistence.room.a.a MIGRATION_3_4 = new android.arch.persistence.room.a.a(3, 4) { // from class: com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase.2
        @Override // android.arch.persistence.room.a.a
        public void c(android.arch.persistence.a.b bVar) {
            bVar.j("CREATE TABLE IF NOT EXISTS `VitaAccessInfo` (`comp_id` TEXT NOT NULL, `version` TEXT NOT NULL, `access_count` INTEGER NOT NULL, `access_history` TEXT NOT NULL, PRIMARY KEY(`comp_id`, `version`))");
            bVar.j("CREATE TABLE IF NOT EXISTS `VitaVersionInfo` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `comp_id` TEXT NOT NULL, `version` TEXT NOT NULL, `time` INTEGER NOT NULL, `operator` TEXT NOT NULL)");
        }
    };
    public static final long VITA_DATA_BASE_LOCK_TIMEOUT = 10000;
    private final com.xunmeng.pinduoduo.arch.vita.fs.c.e lock = com.xunmeng.pinduoduo.arch.vita.fs.c.e.a(new File(com.xunmeng.pinduoduo.arch.vita.b.a.A(), "vita_database.vlock"));
    private volatile UriDao safelyUriDao;
    private volatile VitaAccessDao safelyVitaAccessDao;
    private volatile VitaVersionDao safelyVitaVersionDao;

    protected abstract VitaAccessDao accessDao();

    public synchronized void ensureOpen() {
        com.xunmeng.pinduoduo.arch.vita.fs.c.e eVar;
        if (!isOpen()) {
            if (this.lock.e("VitaDatabase#ensureOpen", VITA_DATA_BASE_LOCK_TIMEOUT)) {
                try {
                    getOpenHelper().c();
                    eVar = this.lock;
                } catch (Exception e) {
                    d.a(e);
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "exception", e.getClass().getName());
                    l.I(hashMap, "message", l.s(e));
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().c("vitaDatabaseOpenException", hashMap);
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().a(e);
                    eVar = this.lock;
                }
                eVar.g("VitaDatabase#ensureOpen");
            } else {
                com.xunmeng.pinduoduo.arch.vita.b.a.e().e("vitaDatabaseOpenTryLockFailed");
            }
        }
    }

    protected abstract UriDao uriDao();

    protected abstract VitaVersionDao versionDao();

    @Override // com.xunmeng.pinduoduo.arch.vita.database.c
    public VitaAccessDao safelyAccessDao() {
        if (this.safelyVitaAccessDao == null) {
            synchronized (VitaAccessDao.class) {
                if (this.safelyVitaAccessDao == null) {
                    ensureOpen();
                    this.safelyVitaAccessDao = new com.xunmeng.pinduoduo.arch.vita.database.access.b(accessDao(), this.lock);
                }
            }
        }
        return this.safelyVitaAccessDao;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.c
    public UriDao safelyUriDao() {
        if (this.safelyUriDao == null) {
            synchronized (com.xunmeng.pinduoduo.arch.vita.database.uri.a.class) {
                if (this.safelyUriDao == null) {
                    this.safelyUriDao = new com.xunmeng.pinduoduo.arch.vita.database.uri.a(uriDao(), this.lock);
                }
            }
        }
        return this.safelyUriDao;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.c
    public VitaVersionDao safelyVersionDao() {
        if (this.safelyVitaVersionDao == null) {
            synchronized (VitaVersionDao.class) {
                if (this.safelyVitaVersionDao == null) {
                    ensureOpen();
                    this.safelyVitaVersionDao = new com.xunmeng.pinduoduo.arch.vita.database.version.a(versionDao(), this.lock);
                }
            }
        }
        return this.safelyVitaVersionDao;
    }

    public com.xunmeng.pinduoduo.arch.vita.fs.c.e getLock() {
        return this.lock;
    }
}
