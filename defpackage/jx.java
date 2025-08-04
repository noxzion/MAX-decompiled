package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class jx implements n28 {
    public static final ArrayDeque Z = new ArrayDeque();
    public static final Object w0 = new Object();
    public final ga3 X;
    public boolean Y;
    public final MediaCodec a;
    public final HandlerThread b;
    public fx c;
    public final AtomicReference o;

    public jx(MediaCodec mediaCodec, HandlerThread handlerThread) {
        ga3 ga3Var = new ga3(1, false);
        this.a = mediaCodec;
        this.b = handlerThread;
        this.X = ga3Var;
        this.o = new AtomicReference();
    }

    public static hx a() {
        ArrayDeque arrayDeque = Z;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new hx();
                }
                return (hx) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.n28
    public final void b(long j, int i, int i2, int i3) {
        c();
        hx hxVarA = a();
        hxVarA.a = i;
        hxVarA.b = 0;
        hxVarA.c = i2;
        hxVarA.e = j;
        hxVarA.f = i3;
        fx fxVar = this.c;
        int i4 = oze.a;
        fxVar.obtainMessage(1, hxVarA).sendToTarget();
    }

    @Override // defpackage.n28
    public final void c() {
        RuntimeException runtimeException = (RuntimeException) this.o.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // defpackage.n28
    public final void flush() {
        if (this.Y) {
            try {
                fx fxVar = this.c;
                fxVar.getClass();
                fxVar.removeCallbacksAndMessages(null);
                ga3 ga3Var = this.X;
                ga3Var.c();
                fx fxVar2 = this.c;
                fxVar2.getClass();
                fxVar2.obtainMessage(3).sendToTarget();
                ga3Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // defpackage.n28
    public final void i(int i, nw3 nw3Var, long j, int i2) {
        c();
        hx hxVarA = a();
        hxVarA.a = i;
        hxVarA.b = 0;
        hxVarA.c = 0;
        hxVarA.e = j;
        hxVarA.f = i2;
        int i3 = nw3Var.f;
        MediaCodec.CryptoInfo cryptoInfo = hxVarA.d;
        cryptoInfo.numSubSamples = i3;
        int[] iArr = (int[]) nw3Var.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = (int[]) nw3Var.e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = (byte[]) nw3Var.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = (byte[]) nw3Var.a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = nw3Var.c;
        if (oze.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(nw3Var.g, nw3Var.h));
        }
        this.c.obtainMessage(2, hxVarA).sendToTarget();
    }

    @Override // defpackage.n28
    public final void setParameters(Bundle bundle) {
        c();
        fx fxVar = this.c;
        int i = oze.a;
        fxVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.n28
    public final void shutdown() {
        if (this.Y) {
            flush();
            this.b.quit();
        }
        this.Y = false;
    }

    @Override // defpackage.n28
    public final void start() {
        if (this.Y) {
            return;
        }
        HandlerThread handlerThread = this.b;
        handlerThread.start();
        this.c = new fx(this, handlerThread.getLooper(), 1);
        this.Y = true;
    }
}
