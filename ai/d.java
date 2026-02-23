package com.xunmeng.pinduoduo.ai;

import android.graphics.Bitmap;
import android.os.Bundle;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    final int f6174a;
    Bundle b;
    Bitmap c;
    final b d;
    int e = -1;
    int f = -1;

    public String toString() {
        return "RunningMultiTaskRecord{recordId=" + this.f6174a + ", bundle=" + this.b + ", bitmap=" + this.c + ", multiTaskInfo=" + this.d + ", mainStackActivityHashcode=" + this.e + ", subStackActivityHashcode=" + this.f + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(b bVar, int i) {
        this.d = bVar;
        this.f6174a = i;
    }
}
