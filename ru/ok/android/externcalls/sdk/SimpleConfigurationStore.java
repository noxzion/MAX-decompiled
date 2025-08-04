package ru.ok.android.externcalls.sdk;

import defpackage.xa3;
import defpackage.ya3;

/* loaded from: classes2.dex */
public class SimpleConfigurationStore implements ya3 {
    private final String appKey;
    private final String baseEndpoint;
    private xa3 sessionInfo;

    public SimpleConfigurationStore(ya3 ya3Var) {
        this.appKey = ya3Var.getAppKey();
        this.baseEndpoint = ya3Var.getBaseEndpoint();
    }

    @Override // defpackage.ya3
    public String getAppKey() {
        return this.appKey;
    }

    @Override // defpackage.ya3
    public String getBaseEndpoint() {
        return this.baseEndpoint;
    }

    @Override // defpackage.ya3
    public xa3 getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // defpackage.ya3
    public void setSessionInfo(xa3 xa3Var) {
        this.sessionInfo = xa3Var;
    }
}
