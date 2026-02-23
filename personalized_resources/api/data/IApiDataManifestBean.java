package com.xunmeng.pinduoduo.personalized_resources.api.data;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface IApiDataManifestBean {
    boolean commit();

    String getRequest();

    int getRequestNo();

    long getRequestTime();

    ResponseBean getResponse();

    int getVersion();

    void setRequest(String str);

    void setRequestNo(int i);

    void setRequestTime(long j);

    void setResponse(ResponseBean responseBean);

    void setVersion(int i);

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ResponseBean {
        private String contentFile;

        public void setContentFile(String str) {
            this.contentFile = str;
        }

        public String getContentFile() {
            return this.contentFile;
        }
    }
}
