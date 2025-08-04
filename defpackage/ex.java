package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Parcel;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ex implements j28, yx4, i1e {
    public final Object X;
    public final Object Y;
    public final /* synthetic */ int a;
    public boolean b;
    public int c;
    public final Object o;

    public ex(String str, xe6 xe6Var) throws NumberFormatException {
        boolean z;
        int i;
        this.a = 2;
        this.X = new HashMap();
        this.o = str;
        try {
            i = Integer.parseInt(str);
            z = true;
        } catch (NumberFormatException unused) {
            z = false;
            i = -1;
        }
        this.b = z;
        this.c = i;
        this.Y = xe6Var;
    }

    public static void m(ex exVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        lx lxVar = (lx) exVar.X;
        oyb.k(lxVar.c == null);
        HandlerThread handlerThread = lxVar.b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = (MediaCodec) exVar.o;
        mediaCodec.setCallback(lxVar, handler);
        lxVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        ((n28) exVar.Y).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        exVar.c = 1;
    }

    public static String n(int i, String str) {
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

    @Override // defpackage.i1e
    public void a(long j) {
    }

    @Override // defpackage.j28
    public void b(long j, int i, int i2, int i3) {
        ((n28) this.Y).b(j, i, i2, i3);
    }

    @Override // defpackage.j24
    public p1e c() {
        swb.h(!this.b);
        if (this.c == 2) {
            ArrayDeque arrayDeque = (ArrayDeque) this.Y;
            if (!arrayDeque.isEmpty()) {
                p1e p1eVar = (p1e) arrayDeque.removeFirst();
                n1e n1eVar = (n1e) this.X;
                if (n1eVar.f(4)) {
                    p1eVar.a(4);
                } else {
                    long j = n1eVar.Y;
                    ByteBuffer byteBuffer = n1eVar.o;
                    byteBuffer.getClass();
                    byte[] bArrArray = byteBuffer.array();
                    ((zl3) this.o).getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArrArray, 0, bArrArray.length);
                    parcelObtain.setDataPosition(0);
                    Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                    parcelObtain.recycle();
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                    parcelableArrayList.getClass();
                    p1eVar.w(n1eVar.Y, new xw2(j, mt0.m(tw3.H0, parcelableArrayList), 5), 0L);
                }
                n1eVar.v();
                this.c = 0;
                return p1eVar;
            }
        }
        return null;
    }

    @Override // defpackage.j28
    public void d(int i, long j) {
        ((MediaCodec) this.o).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.j24
    public Object e() {
        swb.h(!this.b);
        if (this.c != 0) {
            return null;
        }
        this.c = 1;
        return (n1e) this.X;
    }

    @Override // defpackage.j28
    public int f() {
        int i;
        ((n28) this.Y).c();
        lx lxVar = (lx) this.X;
        synchronized (lxVar.a) {
            try {
                IllegalStateException illegalStateException = lxVar.n;
                if (illegalStateException != null) {
                    lxVar.n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = lxVar.j;
                if (codecException != null) {
                    lxVar.j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = lxVar.k;
                if (cryptoException != null) {
                    lxVar.k = null;
                    throw cryptoException;
                }
                i = -1;
                if (!(lxVar.l > 0 || lxVar.m)) {
                    ry2 ry2Var = lxVar.d;
                    int i2 = ry2Var.a;
                    int i3 = ry2Var.b;
                    if (!(i2 == i3)) {
                        if (i2 == i3) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        i = ry2Var.c[i2];
                        ry2Var.a = (i2 + 1) & ry2Var.d;
                    }
                }
            } finally {
            }
        }
        return i;
    }

    @Override // defpackage.j28, defpackage.j24
    public void flush() {
        switch (this.a) {
            case 0:
                ((n28) this.Y).flush();
                ((MediaCodec) this.o).flush();
                lx lxVar = (lx) this.X;
                synchronized (lxVar.a) {
                    lxVar.l++;
                    Handler handler = lxVar.c;
                    int i = oze.a;
                    handler.post(new b(9, lxVar));
                }
                ((MediaCodec) this.o).start();
                return;
            default:
                swb.h(!this.b);
                ((n1e) this.X).v();
                this.c = 0;
                return;
        }
    }

    @Override // defpackage.j28
    public int g(MediaCodec.BufferInfo bufferInfo) {
        int i;
        ((n28) this.Y).c();
        lx lxVar = (lx) this.X;
        synchronized (lxVar.a) {
            try {
                IllegalStateException illegalStateException = lxVar.n;
                if (illegalStateException != null) {
                    lxVar.n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = lxVar.j;
                if (codecException != null) {
                    lxVar.j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = lxVar.k;
                if (cryptoException != null) {
                    lxVar.k = null;
                    throw cryptoException;
                }
                i = -1;
                if (!(lxVar.l > 0 || lxVar.m)) {
                    ry2 ry2Var = lxVar.e;
                    int i2 = ry2Var.a;
                    int i3 = ry2Var.b;
                    if (!(i2 == i3)) {
                        if (i2 == i3) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        i = ry2Var.c[i2];
                        ry2Var.a = ry2Var.d & (i2 + 1);
                        if (i >= 0) {
                            oyb.l(lxVar.h);
                            MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) lxVar.f.remove();
                            bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                        } else if (i == -2) {
                            lxVar.h = (MediaFormat) lxVar.g.remove();
                        }
                    }
                }
            } finally {
            }
        }
        return i;
    }

    @Override // defpackage.j28
    public ByteBuffer getInputBuffer(int i) {
        return ((MediaCodec) this.o).getInputBuffer(i);
    }

    @Override // defpackage.j28
    public ByteBuffer getOutputBuffer(int i) {
        return ((MediaCodec) this.o).getOutputBuffer(i);
    }

    @Override // defpackage.j28
    public MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        lx lxVar = (lx) this.X;
        synchronized (lxVar.a) {
            try {
                mediaFormat = lxVar.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.j28
    public void h(int i) {
        ((MediaCodec) this.o).setVideoScalingMode(i);
    }

    @Override // defpackage.j28
    public void i(int i, nw3 nw3Var, long j, int i2) {
        ((n28) this.Y).i(i, nw3Var, j, i2);
    }

    @Override // defpackage.j28
    public void j(Surface surface) {
        ((MediaCodec) this.o).setOutputSurface(surface);
    }

    @Override // defpackage.j28
    public boolean k(u28 u28Var) {
        lx lxVar = (lx) this.X;
        synchronized (lxVar.a) {
            lxVar.o = u28Var;
        }
        return true;
    }

    @Override // defpackage.j24
    public void l(n1e n1eVar) {
        swb.h(!this.b);
        swb.h(this.c == 1);
        swb.e(((n1e) this.X) == n1eVar);
        this.c = 2;
    }

    @Override // defpackage.yx4
    public boolean o(int i) {
        return this.b && r(i) != null;
    }

    @Override // defpackage.j28
    public void p(i38 i38Var, Handler handler) {
        ((MediaCodec) this.o).setOnFrameRenderedListener(new bx(this, i38Var, 1), handler);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.yx4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.zx4 r(int r20) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex.r(int):zx4");
    }

    @Override // defpackage.j28, defpackage.j24
    public void release() {
        switch (this.a) {
            case 0:
                try {
                    if (this.c == 1) {
                        ((n28) this.Y).shutdown();
                        lx lxVar = (lx) this.X;
                        synchronized (lxVar.a) {
                            lxVar.m = true;
                            lxVar.b.quit();
                            lxVar.a();
                        }
                    }
                    this.c = 2;
                    if (this.b) {
                        return;
                    }
                    try {
                        int i = oze.a;
                        if (i >= 30 && i < 33) {
                            ((MediaCodec) this.o).stop();
                        }
                        return;
                    } finally {
                    }
                } catch (Throwable th) {
                    if (!this.b) {
                        try {
                            int i2 = oze.a;
                            if (i2 >= 30 && i2 < 33) {
                                ((MediaCodec) this.o).stop();
                            }
                        } finally {
                        }
                    }
                    throw th;
                }
            default:
                this.b = true;
                return;
        }
    }

    @Override // defpackage.j28
    public void releaseOutputBuffer(int i, boolean z) {
        ((MediaCodec) this.o).releaseOutputBuffer(i, z);
    }

    @Override // defpackage.j28
    public void setParameters(Bundle bundle) {
        ((n28) this.Y).setParameters(bundle);
    }

    public ex() {
        this.a = 5;
        this.o = new zl3();
        this.X = new n1e(1);
        this.Y = new ArrayDeque();
        for (int i = 0; i < 2; i++) {
            ((ArrayDeque) this.Y).addFirst(new cy1(this, 1));
        }
        this.c = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ex(android.content.Context r19, int r20) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex.<init>(android.content.Context, int):void");
    }

    public ex(MediaCodec mediaCodec, HandlerThread handlerThread, n28 n28Var) {
        this.a = 0;
        this.o = mediaCodec;
        this.X = new lx(handlerThread);
        this.Y = n28Var;
        this.c = 0;
    }

    public ex(CharSequence charSequence, String str, String str2) {
        this.a = 1;
        this.o = charSequence;
        this.X = str;
        this.Y = str2;
        this.b = true;
        this.c = 15;
    }
}
