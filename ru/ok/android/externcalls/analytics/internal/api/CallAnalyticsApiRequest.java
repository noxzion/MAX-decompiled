package ru.ok.android.externcalls.analytics.internal.api;

import android.net.Uri;
import defpackage.h67;
import defpackage.kl;
import defpackage.ll;
import defpackage.m67;
import defpackage.oa2;
import defpackage.oq0;
import defpackage.rgc;
import defpackage.sl;
import defpackage.t1;
import defpackage.t67;
import defpackage.xk;
import defpackage.yk;
import java.io.IOException;
import org.apache.http.cookie.ClientCookie;
import ru.ok.android.api.json.JsonParseException;
import ru.ok.android.api.json.JsonSerializeException;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;

/* loaded from: classes2.dex */
public final class CallAnalyticsApiRequest implements yk {
    private static final String LOG_TAG = "CallAnalyticsApiRequest";
    private final String apiMethod;
    private final String appVersion;
    private final oq0 items;
    private final CallAnalyticsLogger logger;
    private final String platform;
    private final String sdkType;
    private final String sdkVersion;
    private final int version;

    public CallAnalyticsApiRequest(String str, String str2, String str3, String str4, String str5, int i, oq0 oq0Var, CallAnalyticsLogger callAnalyticsLogger) {
        this.apiMethod = str;
        this.platform = str2;
        this.appVersion = str3;
        this.sdkType = str4;
        this.sdkVersion = str5;
        this.version = i;
        this.items = oq0Var;
        this.logger = callAnalyticsLogger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$getOkParser$0(m67 m67Var) throws JsonParseException, IOException {
        this.logger.d(LOG_TAG, "Send response: " + m67Var.H());
        return null;
    }

    private void writeString(t67 t67Var, String str, String str2) throws IOException {
        writeString(t67Var, str, str2, false);
    }

    public boolean canRepeat() {
        return this.items.canRepeat();
    }

    public /* bridge */ /* synthetic */ xk getConfigExtractor() {
        return xk.e;
    }

    @Override // defpackage.yk
    public /* bridge */ /* synthetic */ h67 getFailParser() {
        return oa2.a;
    }

    @Override // defpackage.yk
    public h67 getOkParser() {
        return new rgc(14, this);
    }

    @Override // defpackage.fl
    public int getPriority() {
        return 2;
    }

    @Override // defpackage.fl
    public kl getScope() {
        return kl.c;
    }

    @Override // defpackage.yk
    public /* bridge */ /* synthetic */ ll getScopeAfter() {
        return ll.a;
    }

    @Override // defpackage.fl
    public Uri getUri() {
        return sl.a(this.apiMethod);
    }

    @Override // defpackage.fl
    public boolean shouldGzip() {
        return true;
    }

    @Override // defpackage.fl
    public boolean shouldPost() {
        return true;
    }

    public boolean shouldReport() {
        return false;
    }

    @Override // defpackage.fl
    public /* bridge */ /* synthetic */ boolean willWriteParams() {
        return true;
    }

    @Override // defpackage.fl
    public /* bridge */ /* synthetic */ boolean willWriteSupplyParams() {
        return false;
    }

    @Override // defpackage.fl
    public void writeParams(t67 t67Var) throws JsonSerializeException, IOException {
        t67Var.g0("data");
        t67Var.s();
        writeString(t67Var, "platform", this.platform, true);
        writeString(t67Var, "app_version", this.appVersion);
        writeString(t67Var, "sdk_type", this.sdkType);
        writeString(t67Var, "sdk_version", this.sdkVersion);
        t67Var.g0(ClientCookie.VERSION_ATTR);
        ((t1) t67Var).a(Integer.toString(this.version));
        t67Var.g0("items");
        this.items.write(t67Var);
        t67Var.q();
    }

    @Override // defpackage.fl
    public /* bridge */ /* synthetic */ void writeSupplyParams(t67 t67Var) throws JsonSerializeException, IOException {
    }

    private void writeString(t67 t67Var, String str, String str2, boolean z) throws IOException {
        if (str2 != null) {
            if (z && str2.isEmpty()) {
                return;
            }
            t67Var.g0(str);
            t67Var.i(str2);
        }
    }
}
