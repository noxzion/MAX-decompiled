package ru.ok.android.externcalls.sdk.api.retry;

import androidx.work.WorkRequest;
import defpackage.au9;
import defpackage.b97;
import defpackage.cnc;
import defpackage.dhd;
import defpackage.ge0;
import defpackage.i26;
import defpackage.jue;
import defpackage.l55;
import defpackage.mv9;
import defpackage.scc;
import defpackage.u16;
import defpackage.x26;
import defpackage.xwb;
import java.io.IOException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import kotlin.Metadata;
import ru.ok.android.api.http.HttpStatusApiException;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

@Metadata(d1 = {"\u00000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a9\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\b\u001a9\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\b\u001a9\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\b\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\b\u001a9\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\b\u001a9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\b\u001aA\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"", "T", "Ldhd;", "", "isEnabled", "Lxwb;", "logger", "retryApiCallForOutgoing", "(Ldhd;ZLxwb;)Ldhd;", "retryApiCallForJoining", "retryApiCallForIncoming", "retryApiCallForBackgroundWork", "retryApiCallForFastWorkRequired", "retryWithFastBackoff", "retryWithSlowBackoff", "Lge0;", "backoff", "retryApiWithBackoff", "(Ldhd;ZLxwb;Lge0;)Ldhd;", "createFastBackoff", "()Lge0;", "createSlowBackoff", "", "throwable", "retryApiExceptionFilter", "(Ljava/lang/Throwable;)Z", "", "LOG_TAG", "Ljava/lang/String;", "calls-sdk_release"}, k = 2, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class RetryKt {
    private static final String LOG_TAG = "CallsApiRetry";

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: ru.ok.android.externcalls.sdk.api.retry.RetryKt$retryApiWithBackoff$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends x26 implements u16 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, RetryKt.class, "retryApiExceptionFilter", "retryApiExceptionFilter(Ljava/lang/Throwable;)Z", 1);
        }

        @Override // defpackage.u16
        public final Boolean invoke(Throwable th) {
            return Boolean.valueOf(RetryKt.retryApiExceptionFilter(th));
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "T", "", "throwable", "", "attempt", "Ljue;", "invoke", "(Ljava/lang/Throwable;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: ru.ok.android.externcalls.sdk.api.retry.RetryKt$retryApiWithBackoff$2, reason: invalid class name */
    public static final class AnonymousClass2 extends b97 implements i26 {
        final /* synthetic */ xwb $logger;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(xwb xwbVar) {
            super(2);
            this.$logger = xwbVar;
        }

        @Override // defpackage.i26
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Throwable) obj, ((Number) obj2).intValue());
            return jue.a;
        }

        public final void invoke(Throwable th, int i) {
            this.$logger.log(RetryKt.LOG_TAG, "retry attempt " + i + " after " + th);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "", "it", "Ljue;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: ru.ok.android.externcalls.sdk.api.retry.RetryKt$retryApiWithBackoff$3, reason: invalid class name */
    public static final class AnonymousClass3 extends b97 implements u16 {
        final /* synthetic */ xwb $logger;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(xwb xwbVar) {
            super(1);
            this.$logger = xwbVar;
        }

        @Override // defpackage.u16
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return jue.a;
        }

        public final void invoke(Throwable th) {
            this.$logger.log(RetryKt.LOG_TAG, "retry failed with last exception " + th);
        }
    }

    private static final ge0 createFastBackoff() {
        return new ge0(new l55(15, 0L, 0.0f), MultiFileUploader.UPLOAD_NEXT_INTERVAL);
    }

    private static final ge0 createSlowBackoff() {
        return new ge0(new l55(10, 1000L, 2.0f), WorkRequest.MIN_BACKOFF_MILLIS);
    }

    public static final <T> dhd retryApiCallForBackgroundWork(dhd dhdVar, boolean z, xwb xwbVar) {
        return retryWithSlowBackoff(dhdVar, z, xwbVar);
    }

    public static final <T> dhd retryApiCallForFastWorkRequired(dhd dhdVar, boolean z, xwb xwbVar) {
        return retryWithFastBackoff(dhdVar, z, xwbVar);
    }

    public static final <T> dhd retryApiCallForIncoming(dhd dhdVar, boolean z, xwb xwbVar) {
        return retryWithSlowBackoff(dhdVar, z, xwbVar);
    }

    public static final <T> dhd retryApiCallForJoining(dhd dhdVar, boolean z, xwb xwbVar) {
        return retryWithFastBackoff(dhdVar, z, xwbVar);
    }

    public static final <T> dhd retryApiCallForOutgoing(dhd dhdVar, boolean z, xwb xwbVar) {
        return retryWithFastBackoff(dhdVar, z, xwbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean retryApiExceptionFilter(Throwable th) {
        if ((th instanceof UnknownHostException) || (th instanceof ConnectException) || (th instanceof NoRouteToHostException) || (th instanceof SocketException) || (th instanceof SSLProtocolException) || (th instanceof SSLPeerUnverifiedException) || (th instanceof SSLHandshakeException) || (th instanceof SSLException) || (th instanceof HttpRetryException)) {
            return true;
        }
        if (th instanceof HttpStatusApiException) {
            int i = ((HttpStatusApiException) th).a;
            if (i == 502 || i == 504) {
                return true;
            }
        } else if ((th instanceof ProtocolException) || (th instanceof IOException)) {
            return true;
        }
        return false;
    }

    private static final <T> dhd retryApiWithBackoff(dhd dhdVar, boolean z, xwb xwbVar, ge0 ge0Var) {
        if (!z) {
            xwbVar.log(LOG_TAG, "retry disabled");
            return dhdVar;
        }
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(xwbVar);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(xwbVar);
        return new mv9(0, new au9(dhdVar.n(), new scc(anonymousClass1, ge0Var, anonymousClass2, cnc.a(), anonymousClass3), 6));
    }

    private static final <T> dhd retryWithFastBackoff(dhd dhdVar, boolean z, xwb xwbVar) {
        return retryApiWithBackoff(dhdVar, z, xwbVar, createFastBackoff());
    }

    private static final <T> dhd retryWithSlowBackoff(dhd dhdVar, boolean z, xwb xwbVar) {
        return retryApiWithBackoff(dhdVar, z, xwbVar, createSlowBackoff());
    }
}
