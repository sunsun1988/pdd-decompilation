package com.xunmeng.pinduoduo.arch.vita.database.uri;

import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.arch.vita.database.d;
import com.xunmeng.pinduoduo.arch.vita.fs.c.e;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements UriDao {

    /* renamed from: a  reason: collision with root package name */
    private final UriDao f8459a;
    private final e b;

    @Override // com.xunmeng.pinduoduo.arch.vita.database.uri.UriDao
    public void deleteAll(List<UriInfo> list) throws UriTableAccessException {
        if (this.b.e("Uri#deleteAll", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) {
            try {
                try {
                    this.f8459a.deleteAll(list);
                    return;
                } catch (Exception e) {
                    d.a(e);
                    throw new UriTableAccessException();
                }
            } finally {
                this.b.g("Uri#deleteAll");
            }
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(41, "Uri#deleteAll");
        throw new UriTableAccessException();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.uri.UriDao
    public void deleteByCompId(String str) throws UriTableAccessException {
        if (this.b.e("Uri#delete", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) {
            try {
                try {
                    this.f8459a.deleteByCompId(str);
                    return;
                } catch (Exception e) {
                    d.a(e);
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().a(e);
                    throw new UriTableAccessException();
                }
            } finally {
                this.b.g("Uri#delete");
            }
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(41, "Uri#delete");
        throw new UriTableAccessException();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.uri.UriDao
    public void insertAll(List<UriInfo> list) throws UriTableAccessException {
        if (this.b.e("Uri#insert", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) {
            try {
                try {
                    this.f8459a.insertAll(list);
                    return;
                } catch (Exception e) {
                    d.a(e);
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().a(e);
                    throw new UriTableAccessException();
                }
            } finally {
                this.b.g("Uri#insert");
            }
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(41, "Uri#insert");
        throw new UriTableAccessException();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.uri.UriDao
    public List<UriInfo> load(String str) throws UriTableAccessException {
        if (this.b.c("Uri#load", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) {
            try {
                try {
                    return this.f8459a.load(str);
                } catch (Exception e) {
                    d.a(e);
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().a(e);
                    throw new UriTableAccessException();
                }
            } finally {
                this.b.d("Uri#load");
            }
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(41, "Uri#load");
        throw new UriTableAccessException();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.uri.UriDao
    public List<UriInfo> loadAll() throws UriTableAccessException {
        if (this.b.c("Uri#loadAll", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) {
            try {
                try {
                    return this.f8459a.loadAll();
                } catch (Exception e) {
                    d.a(e);
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().a(e);
                    throw new UriTableAccessException();
                }
            } finally {
                this.b.d("Uri#loadAll");
            }
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(41, "Uri#loadAll");
        throw new UriTableAccessException();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.database.uri.UriDao
    public List<UriInfo> loadByCompIds(List<String> list) throws UriTableAccessException {
        if (this.b.c("Uri#loadByCompIds", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) {
            try {
                try {
                    return this.f8459a.loadByCompIds(list);
                } catch (Exception e) {
                    d.a(e);
                    com.xunmeng.pinduoduo.arch.vita.b.a.e().a(e);
                    throw new UriTableAccessException();
                }
            } finally {
                this.b.d("Uri#loadByCompIds");
            }
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(41, "Uri#loadByCompIds");
        throw new UriTableAccessException();
    }

    public a(UriDao uriDao, e eVar) {
        this.f8459a = uriDao;
        this.b = eVar;
    }
}
