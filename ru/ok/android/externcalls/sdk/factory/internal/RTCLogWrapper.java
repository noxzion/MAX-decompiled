package ru.ok.android.externcalls.sdk.factory.internal;

import defpackage.s16;
import defpackage.xwb;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lru/ok/android/externcalls/sdk/factory/internal/RTCLogWrapper;", "Lxwb;", "Lkotlin/Function0;", "logger", "<init>", "(Ls16;)V", "", "tag", "msg", "Ljue;", "log", "(Ljava/lang/String;Ljava/lang/String;)V", "", "throwable", "logException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "reportException", "Ls16;", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class RTCLogWrapper implements xwb {
    private final s16 logger;

    public RTCLogWrapper(s16 s16Var) {
        this.logger = s16Var;
    }

    @Override // defpackage.xwb
    public void log(String tag, String msg) {
        xwb xwbVar = (xwb) this.logger.invoke();
        if (xwbVar != null) {
            xwbVar.log(tag, msg);
        }
    }

    @Override // defpackage.xwb
    public void logException(String tag, String msg, Throwable throwable) {
        xwb xwbVar = (xwb) this.logger.invoke();
        if (xwbVar != null) {
            xwbVar.logException(tag, msg, throwable);
        }
    }

    @Override // defpackage.xwb
    public void reportException(String tag, String msg, Throwable throwable) {
        xwb xwbVar = (xwb) this.logger.invoke();
        if (xwbVar != null) {
            xwbVar.reportException(tag, msg, throwable);
        }
    }
}
