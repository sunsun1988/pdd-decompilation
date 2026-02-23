package com.xunmeng.pinduoduo.arch.vita.database.uri;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface UriDao {
    void deleteAll(List<UriInfo> list) throws UriTableAccessException;

    void deleteByCompId(String str) throws UriTableAccessException;

    void insertAll(List<UriInfo> list) throws UriTableAccessException;

    List<UriInfo> load(String str) throws UriTableAccessException;

    List<UriInfo> loadAll() throws UriTableAccessException;

    List<UriInfo> loadByCompIds(List<String> list) throws UriTableAccessException;
}
