package com.xunmeng.pinduoduo.sensitive_api.storage;

import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface g {
    void a(StorageApi.Params params, h hVar);

    boolean b(StorageApi.Params params);

    boolean c(StorageApi.Params params);

    void d();

    boolean e();

    String f(SceneType sceneType);

    boolean g(File file, String str);

    boolean h(File file, String str);

    boolean i(File file, String str);

    String j(File file, File file2, boolean z);

    i[] k(String str);

    j l(StorageApi.Params params);

    boolean m(File file, String str) throws IOException;

    FileWriter n(File file, boolean z, String str) throws IOException;

    boolean o(File file, File file2, String str);
}
