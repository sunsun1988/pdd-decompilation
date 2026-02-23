package com.xunmeng.pinduoduo.command_center.internal;

import com.xunmeng.pinduoduo.command_center.internal.command.BaseCommand;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface IFileUploader {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
    }

    void cancel(Object obj);

    void upload(String str, String str2, a aVar, BaseCommand baseCommand, File file);
}
