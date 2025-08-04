package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class dx implements i28 {
    public final boolean X;
    public boolean Y;
    public int Z = 0;
    public final MediaCodec a;
    public final kx b;
    public final ix c;
    public final boolean o;

    public dx(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z, boolean z2) {
        this.a = mediaCodec;
        this.b = new kx(handlerThread);
        this.c = new ix(mediaCodec, handlerThread2);
        this.o = z;
        this.X = z2;
    }

    public static void a(dx dxVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        kx kxVar = dxVar.b;
        swb.h(kxVar.c == null);
        HandlerThread handlerThread = kxVar.b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = dxVar.a;
        mediaCodec.setCallback(kxVar, handler);
        kxVar.c = handler;
        xs7.e("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, 0);
        xs7.l();
        ix ixVar = dxVar.c;
        if (!ixVar.f) {
            HandlerThread handlerThread2 = ixVar.b;
            handlerThread2.start();
            ixVar.c = new fx(ixVar, handlerThread2.getLooper(), 0);
            ixVar.f = true;
        }
        xs7.e("startCodec");
        mediaCodec.start();
        xs7.l();
        dxVar.Z = 1;
    }

    public static String c(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.i28
    public final void b(long j, int i, int i2, int i3) {
        ix ixVar = this.c;
        RuntimeException runtimeException = (RuntimeException) ixVar.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        gx gxVarB = ix.b();
        gxVarB.a = i;
        gxVarB.b = 0;
        gxVarB.c = i2;
        gxVarB.e = j;
        gxVarB.f = i3;
        fx fxVar = ixVar.c;
        int i4 = mze.a;
        fxVar.obtainMessage(0, gxVarB).sendToTarget();
    }

    @Override // defpackage.i28
    public final void d(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    public final void e() {
        if (this.o) {
            try {
                ix ixVar = this.c;
                ga3 ga3Var = ixVar.e;
                synchronized (ga3Var) {
                    ga3Var.b = false;
                }
                fx fxVar = ixVar.c;
                fxVar.getClass();
                fxVar.obtainMessage(2).sendToTarget();
                ga3Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // defpackage.i28
    public final int f() {
        int iG;
        kx kxVar = this.b;
        synchronized (kxVar.a) {
            try {
                boolean z = true;
                iG = -1;
                if (!(kxVar.k > 0 || kxVar.l)) {
                    IllegalStateException illegalStateException = kxVar.m;
                    if (illegalStateException != null) {
                        kxVar.m = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = kxVar.j;
                    if (codecException != null) {
                        kxVar.j = null;
                        throw codecException;
                    }
                    xx xxVar = kxVar.d;
                    if (xxVar.o != 0) {
                        z = false;
                    }
                    if (!z) {
                        iG = xxVar.g();
                    }
                }
            } finally {
            }
        }
        return iG;
    }

    @Override // defpackage.i28
    public final void flush() {
        this.c.a();
        MediaCodec mediaCodec = this.a;
        mediaCodec.flush();
        boolean z = this.X;
        kx kxVar = this.b;
        if (!z) {
            kxVar.a(mediaCodec);
        } else {
            kxVar.a(null);
            mediaCodec.start();
        }
    }

    @Override // defpackage.i28
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int iG;
        kx kxVar = this.b;
        synchronized (kxVar.a) {
            try {
                boolean z = true;
                iG = -1;
                if (!(kxVar.k > 0 || kxVar.l)) {
                    IllegalStateException illegalStateException = kxVar.m;
                    if (illegalStateException != null) {
                        kxVar.m = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = kxVar.j;
                    if (codecException != null) {
                        kxVar.j = null;
                        throw codecException;
                    }
                    xx xxVar = kxVar.e;
                    if (xxVar.o != 0) {
                        z = false;
                    }
                    if (!z) {
                        iG = xxVar.g();
                        if (iG >= 0) {
                            swb.i(kxVar.h);
                            MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) kxVar.f.remove();
                            bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                        } else if (iG == -2) {
                            kxVar.h = (MediaFormat) kxVar.g.remove();
                        }
                    }
                }
            } finally {
            }
        }
        return iG;
    }

    @Override // defpackage.i28
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // defpackage.i28
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // defpackage.i28
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        kx kxVar = this.b;
        synchronized (kxVar.a) {
            try {
                mediaFormat = kxVar.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.i28
    public final void h(int i) {
        e();
        this.a.setVideoScalingMode(i);
    }

    @Override // defpackage.i28
    public final void j(Surface surface) {
        e();
        this.a.setOutputSurface(surface);
    }

    @Override // defpackage.i28
    public final void l(int i, nw3 nw3Var, long j) {
        ix ixVar = this.c;
        RuntimeException runtimeException = (RuntimeException) ixVar.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        gx gxVarB = ix.b();
        gxVarB.a = i;
        gxVarB.b = 0;
        gxVarB.c = 0;
        gxVarB.e = j;
        gxVarB.f = 0;
        int i2 = nw3Var.f;
        MediaCodec.CryptoInfo cryptoInfo = gxVarB.d;
        cryptoInfo.numSubSamples = i2;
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
        if (mze.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(nw3Var.g, nw3Var.h));
        }
        ixVar.c.obtainMessage(1, gxVarB).sendToTarget();
    }

    @Override // defpackage.i28
    public final void n(i38 i38Var, Handler handler) {
        e();
        this.a.setOnFrameRenderedListener(new bx(this, i38Var, 0), handler);
    }

    @Override // defpackage.i28
    public final void release() {
        try {
            if (this.Z == 1) {
                ix ixVar = this.c;
                if (ixVar.f) {
                    ixVar.a();
                    ixVar.b.quit();
                }
                ixVar.f = false;
                kx kxVar = this.b;
                synchronized (kxVar.a) {
                    kxVar.l = true;
                    kxVar.b.quit();
                    kxVar.b();
                }
            }
            this.Z = 2;
            if (this.Y) {
                return;
            }
            this.a.release();
            this.Y = true;
        } catch (Throwable th) {
            if (!this.Y) {
                this.a.release();
                this.Y = true;
            }
            throw th;
        }
    }

    @Override // defpackage.i28
    public final void releaseOutputBuffer(int i, boolean z) {
        this.a.releaseOutputBuffer(i, z);
    }

    @Override // defpackage.i28
    public final void setParameters(Bundle bundle) {
        e();
        this.a.setParameters(bundle);
    }
}
