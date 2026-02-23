package com.xunmeng.pinduoduo.sp_monitor;

import android.app.Application;
import android.app.PddActivityThread;
import android.os.SystemClock;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class SpData {
    private final String caller;
    private long fileSize;
    private final String spName;
    private final List<KvData> kvData = new ArrayList();
    private final long id = SystemClock.elapsedRealtime();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class KvData {
        private final String key;
        private final String opType;
        private final String pageUrl;
        private final String timestamp = DateUtil.longToString(TimeStamp.getRealLocalTimeV2(), BotDateUtil.FORMAT_DATE_TIME_SECOND);
        private final int valueLength;

        public KvData(String str, int i, String str2, String str3) {
            this.key = str;
            this.valueLength = i;
            this.opType = str2;
            this.pageUrl = str3;
        }

        public String getKey() {
            return this.key;
        }

        public String getOpType() {
            return this.opType;
        }

        public String getPageUrl() {
            return this.pageUrl;
        }

        public String getTimestamp() {
            return this.timestamp;
        }

        public int getValueLength() {
            return this.valueLength;
        }
    }

    public void addKvData(String str, Object obj, String str2, String str3) {
        int length;
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put(str, JSONFormatUtils.toJson(obj));
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        List<KvData> list = this.kvData;
        if (obj == null) {
            length = 0;
        } else {
            length = obj.toString().getBytes().length;
        }
        list.add(new KvData(str, length, str2, str3));
    }

    public SpData(String str, String str2) {
        this.spName = str;
        this.caller = str2;
        Application application = PddActivityThread.getApplication();
        File file = new File(application.getApplicationInfo().dataDir + File.separator + "shared_prefs" + File.separator + str + ".xml");
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            this.fileSize = file.length();
        }
    }

    public String getCaller() {
        return this.caller;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public long getId() {
        return this.id;
    }

    public List<KvData> getKvData() {
        return this.kvData;
    }

    public String getSpName() {
        return this.spName;
    }
}
