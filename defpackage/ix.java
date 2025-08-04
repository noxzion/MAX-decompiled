package defpackage;

import android.media.MediaCodec;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ix {
    public static final ArrayDeque g = new ArrayDeque();
    public static final Object h = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public fx c;
    public final AtomicReference d;
    public final ga3 e;
    public boolean f;

    public ix(MediaCodec mediaCodec, HandlerThread handlerThread) {
        ga3 ga3Var = new ga3(0, false);
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = ga3Var;
        this.d = new AtomicReference();
    }

    public static gx b() {
        ArrayDeque arrayDeque = g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new gx();
                }
                return (gx) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        if (this.f) {
            try {
                fx fxVar = this.c;
                fxVar.getClass();
                fxVar.removeCallbacksAndMessages(null);
                ga3 ga3Var = this.e;
                synchronized (ga3Var) {
                    ga3Var.b = false;
                }
                fx fxVar2 = this.c;
                fxVar2.getClass();
                fxVar2.obtainMessage(2).sendToTarget();
                ga3Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }
}
