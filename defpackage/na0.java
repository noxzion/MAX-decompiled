package defpackage;

import android.content.Context;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class na0 implements AutoCloseable {
    public final boolean A0;
    public final long B0;
    public final AtomicReference X;
    public final AtomicBoolean Y;
    public final k96 Z;
    public final u5g a;
    public final AtomicBoolean b;
    public final AtomicReference c;
    public final AtomicReference o;
    public final re5 w0;
    public final Executor x0;
    public final rf3 y0;
    public final boolean z0;

    public na0(re5 re5Var, Executor executor, rf3 rf3Var, boolean z, boolean z2, long j) {
        u5g u5gVar;
        if (Build.VERSION.SDK_INT >= 30) {
            u5gVar = new u5g(9, new x03());
        } else {
            u5gVar = new u5g(9, new hk9(8));
        }
        this.a = u5gVar;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicReference(null);
        this.o = new AtomicReference(null);
        this.X = new AtomicReference(new xe9(21));
        this.Y = new AtomicBoolean(false);
        this.Z = new k96(Boolean.FALSE);
        if (re5Var == null) {
            throw new NullPointerException("Null getOutputOptions");
        }
        this.w0 = re5Var;
        this.x0 = executor;
        this.y0 = rf3Var;
        this.z0 = z;
        this.A0 = z2;
        this.B0 = j;
    }

    public final void a(Uri uri) {
        if (this.b.get()) {
            d((rf3) this.X.getAndSet(null), uri);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        a(Uri.EMPTY);
    }

    public final void d(rf3 rf3Var, Uri uri) {
        if (rf3Var != null) {
            ((y03) this.a.b).close();
            rf3Var.accept(uri);
        } else {
            throw new AssertionError("Recording " + this + " has already been finalized");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof na0)) {
            return false;
        }
        na0 na0Var = (na0) obj;
        if (this.w0.equals(na0Var.w0)) {
            Executor executor = na0Var.x0;
            Executor executor2 = this.x0;
            if (executor2 != null ? executor2.equals(executor) : executor == null) {
                rf3 rf3Var = na0Var.y0;
                rf3 rf3Var2 = this.y0;
                if (rf3Var2 != null ? rf3Var2.equals(rf3Var) : rf3Var == null) {
                    if (this.z0 == na0Var.z0 && this.A0 == na0Var.A0 && this.B0 == na0Var.B0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void finalize() throws Throwable {
        try {
            ((y03) this.a.b).a();
            rf3 rf3Var = (rf3) this.X.getAndSet(null);
            if (rf3Var != null) {
                d(rf3Var, Uri.EMPTY);
            }
        } finally {
            super.finalize();
        }
    }

    public final void g(Context context) {
        if (this.b.getAndSet(true)) {
            throw new AssertionError("Recording " + this + " has already been initialized");
        }
        ((y03) this.a.b).c("finalizeRecording");
        this.c.set(new t5c(this.w0));
        if (this.z0) {
            int i = Build.VERSION.SDK_INT;
            AtomicReference atomicReference = this.o;
            if (i >= 31) {
                atomicReference.set(new u5c(this, context));
            } else {
                atomicReference.set(new v5c(this));
            }
        }
    }

    public final int hashCode() {
        int iHashCode = (this.w0.b.hashCode() ^ 1000003) * 1000003;
        Executor executor = this.x0;
        int iHashCode2 = (iHashCode ^ (executor == null ? 0 : executor.hashCode())) * 1000003;
        rf3 rf3Var = this.y0;
        int iHashCode3 = (((iHashCode2 ^ (rf3Var != null ? rf3Var.hashCode() : 0)) * 1000003) ^ (this.z0 ? 1231 : 1237)) * 1000003;
        int i = this.A0 ? 1231 : 1237;
        long j = this.B0;
        return ((int) ((j >>> 32) ^ j)) ^ ((iHashCode3 ^ i) * 1000003);
    }

    public final MediaMuxer m(int i, jv1 jv1Var) throws IOException {
        if (!this.b.get()) {
            throw new AssertionError("Recording " + this + " has not been initialized");
        }
        t5c t5cVar = (t5c) this.c.getAndSet(null);
        if (t5cVar == null) {
            throw new AssertionError("One-time media muxer creation has already occurred for recording " + this);
        }
        try {
            return t5cVar.a(i, jv1Var);
        } catch (RuntimeException e) {
            throw new IOException("Failed to create MediaMuxer by " + e, e);
        }
    }

    public final void n(f8f f8fVar) {
        int i;
        re5 re5Var = f8fVar.a;
        re5 re5Var2 = this.w0;
        if (!Objects.equals(re5Var, re5Var2)) {
            throw new AssertionError("Attempted to update event listener with event from incorrect recording [Recording: " + re5Var + ", Expected: " + re5Var2 + "]");
        }
        "Sending VideoRecordEvent ".concat(f8fVar.getClass().getSimpleName());
        boolean z = f8fVar instanceof a8f;
        if (z && (i = ((a8f) f8fVar).c) != 0) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    StringBuilder sb = new StringBuilder("Unknown(");
                    sb.append(i);
                    sb.append(")");
                    break;
            }
        }
        boolean z2 = f8fVar instanceof d8f;
        k96 k96Var = this.Z;
        if (z2 || (f8fVar instanceof c8f)) {
            k96Var.v(Boolean.TRUE);
        } else if ((f8fVar instanceof b8f) || z) {
            k96Var.v(Boolean.FALSE);
        }
        Executor executor = this.x0;
        if (executor == null || this.y0 == null) {
            return;
        }
        try {
            executor.execute(new hg9(this, 29, f8fVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordingRecord{getOutputOptions=");
        sb.append(this.w0);
        sb.append(", getCallbackExecutor=");
        sb.append(this.x0);
        sb.append(", getEventListener=");
        sb.append(this.y0);
        sb.append(", hasAudioEnabled=");
        sb.append(this.z0);
        sb.append(", isPersistent=");
        sb.append(this.A0);
        sb.append(", getRecordingId=");
        return wn6.k(sb, this.B0, "}");
    }
}
