package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.LongSparseArray;
import java.util.LinkedList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.ok.android.webrtc.protocol.exceptions.RtcRetryLimitExceedException;

/* loaded from: classes2.dex */
public final class dhc {
    public final ghc a;
    public final HandlerThread e;
    public final Handler f;
    public final jj7 n;
    public final xwb o;
    public final AtomicReference b = new AtomicReference(null);
    public final hxf c = new hxf(this);
    public final owf d = new owf(2, this);
    public final Handler g = new Handler(Looper.getMainLooper());
    public final Handler h = new Handler(Looper.getMainLooper());
    public final rcc i = new rcc();
    public final AtomicBoolean j = new AtomicBoolean(false);
    public long k = 0;
    public final LongSparseArray l = new LongSparseArray();
    public final LinkedList m = new LinkedList();

    public dhc(v4b v4bVar) {
        ghc ghcVar = (ghc) v4bVar.c;
        if (ghcVar == null) {
            throw new IllegalArgumentException("Illegal 'serializer' value: null");
        }
        this.a = ghcVar;
        xwb xwbVar = (xwb) v4bVar.b;
        this.o = xwbVar;
        this.n = new jj7(xwbVar);
        HandlerThread handlerThread = new HandlerThread("RtcCommExec");
        this.e = handlerThread;
        handlerThread.start();
        this.f = new Handler(handlerThread.getLooper());
    }

    public final void a() {
        this.g.removeCallbacksAndMessages(null);
        LinkedList linkedList = this.m;
        linkedList.clear();
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.l;
            if (i >= longSparseArray.size()) {
                return;
            }
            long jKeyAt = longSparseArray.keyAt(i);
            nwf nwfVar = (nwf) longSparseArray.valueAt(i);
            nwfVar.e = 0L;
            nwfVar.f = 0L;
            linkedList.offer(Long.valueOf(jKeyAt));
            i++;
        }
    }

    public final void b() {
        Handler handler = this.h;
        jj7 jj7Var = this.n;
        az3 az3Var = (az3) this.b.get();
        if (az3Var == null || !az3Var.b()) {
            return;
        }
        LinkedList linkedList = this.m;
        for (Long l = (Long) linkedList.poll(); l != null; l = (Long) linkedList.poll()) {
            LongSparseArray longSparseArray = this.l;
            nwf nwfVar = (nwf) longSparseArray.get(l.longValue());
            if (nwfVar != null) {
                try {
                    og0 og0VarT = this.a.t(nwfVar.b, nwfVar.c);
                    byte[] bArr = (byte[]) og0VarT.c;
                    int i = og0VarT.b;
                    boolean zE = az3Var.e(i, bArr);
                    if (zE) {
                        ahc ahcVar = nwfVar.c;
                        jj7Var.getClass();
                        zwf zwfVar = new zwf(jj7Var, ahcVar, 2);
                        Handler handler2 = (Handler) jj7Var.c;
                        handler2.post(zwfVar);
                        handler2.post(new axf(jj7Var, bArr, i, 1));
                    }
                    if (zE) {
                        if (nwfVar.c.a()) {
                            jj7Var.a(nwfVar.c);
                            longSparseArray.remove(nwfVar.b);
                        }
                        handler.post(new pfe(18, nwfVar));
                    } else {
                        c(nwfVar.b);
                    }
                } catch (Throwable th) {
                    ahc ahcVar2 = nwfVar.c;
                    jj7Var.getClass();
                    ((Handler) jj7Var.c).post(new ncd(jj7Var, ahcVar2, th, 16));
                    jj7Var.a(nwfVar.c);
                    handler.post(new zbe(nwfVar, 29, th));
                    longSparseArray.remove(nwfVar.b);
                }
            }
        }
    }

    public final void c(long j) {
        LongSparseArray longSparseArray = this.l;
        nwf nwfVar = (nwf) longSparseArray.get(j);
        if (nwfVar == null || this.j.get()) {
            return;
        }
        bhc bhcVar = nwfVar.d;
        long j2 = bhcVar.e;
        rcc rccVar = this.i;
        if (j2 < 0) {
            rccVar.getClass();
            throw new IllegalArgumentException(us8.i(j2, "Illegal 'minRetryTimeoutMs' value: "));
        }
        rccVar.getClass();
        long j3 = bhcVar.f;
        if (j3 < 0) {
            throw new IllegalArgumentException(us8.i(j3, "Illegal 'maxRetryTimeoutMs' value: "));
        }
        float f = bhcVar.g;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Illegal 'retryBackoffFactor' value: " + f);
        }
        float f2 = bhcVar.h;
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Illegal 'retryBackoffJitter' value: " + f2);
        }
        rccVar.a = f2;
        long j4 = nwfVar.f;
        if (j4 < 0) {
            throw new IllegalArgumentException(us8.i(j4, "Illegal 'latestRetryTimeout' value: "));
        }
        nwfVar.e++;
        float fMax = Math.max(j2, Math.min((long) (j4 * f), j3));
        long jNextGaussian = (long) (fMax + ((float) (((Random) rccVar.b).nextGaussian() * fMax * rccVar.a)));
        nwfVar.f = jNextGaussian;
        if (nwfVar.e < 0) {
            this.g.postDelayed(new chc(this, j, 1), jNextGaussian);
            return;
        }
        RtcRetryLimitExceedException rtcRetryLimitExceedException = new RtcRetryLimitExceedException();
        jj7 jj7Var = this.n;
        jj7Var.getClass();
        ahc ahcVar = bhcVar.b;
        ((Handler) jj7Var.c).post(new ncd(jj7Var, ahcVar, rtcRetryLimitExceedException, 16));
        jj7Var.a(ahcVar);
        this.h.post(new zbe(nwfVar, 29, rtcRetryLimitExceedException));
        longSparseArray.remove(j);
    }

    public final void d(bhc bhcVar) {
        if (this.j.get()) {
            this.o.log("RTCCommand", "execute on disposed");
        }
        this.f.post(new sbc(this, 5, bhcVar));
    }
}
