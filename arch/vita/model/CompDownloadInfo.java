package com.xunmeng.pinduoduo.arch.vita.model;

import android.support.v4.util.Pair;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CompDownloadInfo implements Serializable {
    private static final long serialVersionUID = -740420783211091287L;
    public String downloadUrl;
    public boolean isFrag;
    public String localVersion;
    public RemoteComponentInfo remoteInfo;
    public long startTime;
    public boolean verifySignResult;
    public long verifySignSize;
    public long verifySignTime;
    public Pair<String, String> downloadingMeta = Pair.create(com.pushsdk.a.d, com.pushsdk.a.d);
    public boolean isDegrade = false;
    public boolean downloadImmediately = false;
    public int downloadPriority = 2;
    public float downloadSize = 0.0f;
    public long downloadTime = 0;
    public long decryptTime = 0;
    public long decompressTime = 0;
    public long patchTime = 0;
    public long patchUpgradeTime = 0;
    public boolean isSupportZipDiff = false;
    public boolean isZipDiffPackage = false;
    public String zipDiffFiles = com.pushsdk.a.d;
    public long downloadNetTime = 0;
    public boolean downloadIsJumpSuspend = false;
    public boolean downloadIsBgSuspend = false;

    public CompDownloadInfo(RemoteComponentInfo remoteComponentInfo, String str) {
        this.remoteInfo = remoteComponentInfo;
        this.localVersion = str;
    }
}
