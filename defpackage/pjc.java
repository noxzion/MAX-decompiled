package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class pjc {
    public final /* synthetic */ int a = 2;
    public int b;
    public long c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public /* synthetic */ pjc() {
    }

    public static tx e(tx txVar, long j, ByteBuffer byteBuffer, int i) {
        while (j >= txVar.c) {
            txVar = (tx) txVar.X;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (txVar.c - j));
            wc wcVar = (wc) txVar.o;
            byteBuffer.put(wcVar.a, ((int) (j - txVar.b)) + wcVar.b, iMin);
            i -= iMin;
            j += iMin;
            if (j == txVar.c) {
                txVar = (tx) txVar.X;
            }
        }
        return txVar;
    }

    public static tx f(tx txVar, long j, byte[] bArr, int i) {
        while (j >= txVar.c) {
            txVar = (tx) txVar.X;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (txVar.c - j));
            wc wcVar = (wc) txVar.o;
            System.arraycopy(wcVar.a, ((int) (j - txVar.b)) + wcVar.b, bArr, i - i2, iMin);
            i2 -= iMin;
            j += iMin;
            if (j == txVar.c) {
                txVar = (tx) txVar.X;
            }
        }
        return txVar;
    }

    public static tx g(tx txVar, long j, ByteBuffer byteBuffer, int i) {
        while (j >= txVar.c) {
            txVar = (tx) txVar.X;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (txVar.c - j));
            xc xcVar = (xc) txVar.o;
            byteBuffer.put(xcVar.a, ((int) (j - txVar.b)) + xcVar.b, iMin);
            i -= iMin;
            j += iMin;
            if (j == txVar.c) {
                txVar = (tx) txVar.X;
            }
        }
        return txVar;
    }

    public static tx h(tx txVar, long j, byte[] bArr, int i) {
        while (j >= txVar.c) {
            txVar = (tx) txVar.X;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (txVar.c - j));
            xc xcVar = (xc) txVar.o;
            System.arraycopy(xcVar.a, ((int) (j - txVar.b)) + xcVar.b, bArr, i - i2, iMin);
            i2 -= iMin;
            j += iMin;
            if (j == txVar.c) {
                txVar = (tx) txVar.X;
            }
        }
        return txVar;
    }

    public static tx i(tx txVar, m24 m24Var, tu1 tu1Var, yze yzeVar) {
        int iA;
        if (m24Var.f(1073741824)) {
            long j = tu1Var.b;
            yzeVar.E(1);
            tx txVarF = f(txVar, j, yzeVar.a, 1);
            long j2 = j + 1;
            byte b = yzeVar.a[0];
            boolean z = (b & 128) != 0;
            int i = b & Byte.MAX_VALUE;
            nw3 nw3Var = m24Var.c;
            byte[] bArr = (byte[]) nw3Var.a;
            if (bArr == null) {
                nw3Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            txVar = f(txVarF, j2, (byte[]) nw3Var.a, i);
            long j3 = j2 + i;
            if (z) {
                yzeVar.E(2);
                txVar = f(txVar, j3, yzeVar.a, 2);
                j3 += 2;
                iA = yzeVar.A();
            } else {
                iA = 1;
            }
            int[] iArr = (int[]) nw3Var.d;
            if (iArr == null || iArr.length < iA) {
                iArr = new int[iA];
            }
            int[] iArr2 = (int[]) nw3Var.e;
            if (iArr2 == null || iArr2.length < iA) {
                iArr2 = new int[iA];
            }
            if (z) {
                int i2 = iA * 6;
                yzeVar.E(i2);
                txVar = f(txVar, j3, yzeVar.a, i2);
                j3 += i2;
                yzeVar.H(0);
                for (int i3 = 0; i3 < iA; i3++) {
                    iArr[i3] = yzeVar.A();
                    iArr2[i3] = yzeVar.y();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = tu1Var.a - ((int) (j3 - tu1Var.b));
            }
            yoe yoeVar = (yoe) tu1Var.c;
            int i4 = mze.a;
            byte[] bArr2 = yoeVar.b;
            byte[] bArr3 = (byte[]) nw3Var.a;
            nw3Var.f = iA;
            nw3Var.d = iArr;
            nw3Var.e = iArr2;
            nw3Var.b = bArr2;
            nw3Var.a = bArr3;
            int i5 = yoeVar.a;
            nw3Var.c = i5;
            int i6 = yoeVar.c;
            nw3Var.g = i6;
            int i7 = yoeVar.d;
            nw3Var.h = i7;
            MediaCodec.CryptoInfo cryptoInfo = (MediaCodec.CryptoInfo) nw3Var.i;
            cryptoInfo.numSubSamples = iA;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i5;
            if (mze.a >= 24) {
                otf otfVar = (otf) nw3Var.j;
                otfVar.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) otfVar.b;
                pattern.set(i6, i7);
                ((MediaCodec.CryptoInfo) otfVar.a).setPattern(pattern);
            }
            long j4 = tu1Var.b;
            int i8 = (int) (j3 - j4);
            tu1Var.b = j4 + i8;
            tu1Var.a -= i8;
        }
        if (!m24Var.f(268435456)) {
            m24Var.x(tu1Var.a);
            return e(txVar, tu1Var.b, m24Var.o, tu1Var.a);
        }
        yzeVar.E(4);
        tx txVarF2 = f(txVar, tu1Var.b, yzeVar.a, 4);
        int iY = yzeVar.y();
        tu1Var.b += 4;
        tu1Var.a -= 4;
        m24Var.x(iY);
        tx txVarE = e(txVarF2, tu1Var.b, m24Var.o, iY);
        tu1Var.b += iY;
        int i9 = tu1Var.a - iY;
        tu1Var.a = i9;
        ByteBuffer byteBuffer = m24Var.Z;
        if (byteBuffer == null || byteBuffer.capacity() < i9) {
            m24Var.Z = ByteBuffer.allocate(i9);
        } else {
            m24Var.Z.clear();
        }
        return e(txVarE, tu1Var.b, m24Var.Z, tu1Var.a);
    }

    public static tx j(tx txVar, n24 n24Var, tu1 tu1Var, ija ijaVar) {
        int iA;
        if (n24Var.f(1073741824)) {
            long j = tu1Var.b;
            ijaVar.D(1);
            tx txVarH = h(txVar, j, ijaVar.a, 1);
            long j2 = j + 1;
            byte b = ijaVar.a[0];
            boolean z = (b & 128) != 0;
            int i = b & Byte.MAX_VALUE;
            nw3 nw3Var = n24Var.o;
            byte[] bArr = (byte[]) nw3Var.a;
            if (bArr == null) {
                nw3Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            txVar = h(txVarH, j2, (byte[]) nw3Var.a, i);
            long j3 = j2 + i;
            if (z) {
                ijaVar.D(2);
                txVar = h(txVar, j3, ijaVar.a, 2);
                j3 += 2;
                iA = ijaVar.A();
            } else {
                iA = 1;
            }
            int[] iArr = (int[]) nw3Var.d;
            if (iArr == null || iArr.length < iA) {
                iArr = new int[iA];
            }
            int[] iArr2 = (int[]) nw3Var.e;
            if (iArr2 == null || iArr2.length < iA) {
                iArr2 = new int[iA];
            }
            if (z) {
                int i2 = iA * 6;
                ijaVar.D(i2);
                txVar = h(txVar, j3, ijaVar.a, i2);
                j3 += i2;
                ijaVar.G(0);
                for (int i3 = 0; i3 < iA; i3++) {
                    iArr[i3] = ijaVar.A();
                    iArr2[i3] = ijaVar.y();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = tu1Var.a - ((int) (j3 - tu1Var.b));
            }
            zoe zoeVar = (zoe) tu1Var.c;
            int i4 = oze.a;
            byte[] bArr2 = zoeVar.b;
            byte[] bArr3 = (byte[]) nw3Var.a;
            nw3Var.f = iA;
            nw3Var.d = iArr;
            nw3Var.e = iArr2;
            nw3Var.b = bArr2;
            nw3Var.a = bArr3;
            int i5 = zoeVar.a;
            nw3Var.c = i5;
            int i6 = zoeVar.c;
            nw3Var.g = i6;
            int i7 = zoeVar.d;
            nw3Var.h = i7;
            MediaCodec.CryptoInfo cryptoInfo = (MediaCodec.CryptoInfo) nw3Var.i;
            cryptoInfo.numSubSamples = iA;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i5;
            if (oze.a >= 24) {
                qe4 qe4Var = (qe4) nw3Var.j;
                qe4Var.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) qe4Var.c;
                pattern.set(i6, i7);
                ((MediaCodec.CryptoInfo) qe4Var.b).setPattern(pattern);
            }
            long j4 = tu1Var.b;
            int i8 = (int) (j3 - j4);
            tu1Var.b = j4 + i8;
            tu1Var.a -= i8;
        }
        if (!n24Var.f(268435456)) {
            n24Var.x(tu1Var.a);
            return g(txVar, tu1Var.b, n24Var.X, tu1Var.a);
        }
        ijaVar.D(4);
        tx txVarH2 = h(txVar, tu1Var.b, ijaVar.a, 4);
        int iY = ijaVar.y();
        tu1Var.b += 4;
        tu1Var.a -= 4;
        n24Var.x(iY);
        tx txVarG = g(txVarH2, tu1Var.b, n24Var.X, iY);
        tu1Var.b += iY;
        int i9 = tu1Var.a - iY;
        tu1Var.a = i9;
        ByteBuffer byteBuffer = n24Var.w0;
        if (byteBuffer == null || byteBuffer.capacity() < i9) {
            n24Var.w0 = ByteBuffer.allocate(i9);
        } else {
            n24Var.w0.clear();
        }
        return g(txVarG, tu1Var.b, n24Var.w0, tu1Var.a);
    }

    public void a(tx txVar) {
        if (((wc) txVar.o) == null) {
            return;
        }
        l34 l34Var = (l34) this.d;
        synchronized (l34Var) {
            tx txVar2 = txVar;
            while (txVar2 != null) {
                try {
                    wc[] wcVarArr = (wc[]) l34Var.g;
                    int i = l34Var.f;
                    l34Var.f = i + 1;
                    wc wcVar = (wc) txVar2.o;
                    wcVar.getClass();
                    wcVarArr[i] = wcVar;
                    l34Var.e--;
                    txVar2 = (tx) txVar2.X;
                    if (txVar2 == null || ((wc) txVar2.o) == null) {
                        txVar2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            l34Var.notifyAll();
        }
        txVar.o = null;
        txVar.X = null;
    }

    public void b(tx txVar) {
        if (((xc) txVar.o) == null) {
            return;
        }
        l34 l34Var = (l34) this.d;
        synchronized (l34Var) {
            tx txVar2 = txVar;
            while (txVar2 != null) {
                try {
                    xc[] xcVarArr = (xc[]) l34Var.g;
                    int i = l34Var.f;
                    l34Var.f = i + 1;
                    xc xcVar = (xc) txVar2.o;
                    xcVar.getClass();
                    xcVarArr[i] = xcVar;
                    l34Var.e--;
                    txVar2 = (tx) txVar2.X;
                    if (txVar2 == null || ((xc) txVar2.o) == null) {
                        txVar2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            l34Var.notifyAll();
        }
        txVar.o = null;
        txVar.X = null;
    }

    public void c(long j) {
        switch (this.a) {
            case 0:
                if (j == -1) {
                    return;
                }
                while (true) {
                    tx txVar = (tx) this.f;
                    if (j < txVar.c) {
                        if (((tx) this.g).b < txVar.b) {
                            this.g = txVar;
                            return;
                        }
                        return;
                    }
                    l34 l34Var = (l34) this.d;
                    wc wcVar = (wc) txVar.o;
                    synchronized (l34Var) {
                        wc[] wcVarArr = (wc[]) l34Var.g;
                        int i = l34Var.f;
                        l34Var.f = i + 1;
                        wcVarArr[i] = wcVar;
                        l34Var.e--;
                        l34Var.notifyAll();
                    }
                    tx txVar2 = (tx) this.f;
                    txVar2.o = null;
                    tx txVar3 = (tx) txVar2.X;
                    txVar2.X = null;
                    this.f = txVar3;
                }
            default:
                if (j == -1) {
                    return;
                }
                while (true) {
                    tx txVar4 = (tx) this.f;
                    if (j < txVar4.c) {
                        if (((tx) this.g).b < txVar4.b) {
                            this.g = txVar4;
                            return;
                        }
                        return;
                    }
                    l34 l34Var2 = (l34) this.d;
                    xc xcVar = (xc) txVar4.o;
                    synchronized (l34Var2) {
                        xc[] xcVarArr = (xc[]) l34Var2.g;
                        int i2 = l34Var2.f;
                        l34Var2.f = i2 + 1;
                        xcVarArr[i2] = xcVar;
                        l34Var2.e--;
                        l34Var2.notifyAll();
                    }
                    tx txVar5 = (tx) this.f;
                    txVar5.o = null;
                    tx txVar6 = (tx) txVar5.X;
                    txVar5.X = null;
                    this.f = txVar6;
                }
        }
    }

    public int d(int i) {
        wc wcVar;
        xc xcVar;
        switch (this.a) {
            case 0:
                tx txVar = (tx) this.h;
                if (((wc) txVar.o) == null) {
                    l34 l34Var = (l34) this.d;
                    synchronized (l34Var) {
                        try {
                            int i2 = l34Var.e + 1;
                            l34Var.e = i2;
                            int i3 = l34Var.f;
                            if (i3 > 0) {
                                wc[] wcVarArr = (wc[]) l34Var.g;
                                int i4 = i3 - 1;
                                l34Var.f = i4;
                                wcVar = wcVarArr[i4];
                                wcVar.getClass();
                                ((wc[]) l34Var.g)[l34Var.f] = null;
                            } else {
                                wc wcVar2 = new wc(0, new byte[l34Var.c]);
                                wc[] wcVarArr2 = (wc[]) l34Var.g;
                                if (i2 > wcVarArr2.length) {
                                    l34Var.g = (wc[]) Arrays.copyOf(wcVarArr2, wcVarArr2.length * 2);
                                }
                                wcVar = wcVar2;
                            }
                        } finally {
                        }
                    }
                    tx txVar2 = new tx(this.b, 4, ((tx) this.h).c);
                    txVar.o = wcVar;
                    txVar.X = txVar2;
                }
                return Math.min(i, (int) (((tx) this.h).c - this.c));
            default:
                tx txVar3 = (tx) this.h;
                if (((xc) txVar3.o) == null) {
                    l34 l34Var2 = (l34) this.d;
                    synchronized (l34Var2) {
                        try {
                            int i5 = l34Var2.e + 1;
                            l34Var2.e = i5;
                            int i6 = l34Var2.f;
                            if (i6 > 0) {
                                xc[] xcVarArr = (xc[]) l34Var2.g;
                                int i7 = i6 - 1;
                                l34Var2.f = i7;
                                xcVar = xcVarArr[i7];
                                xcVar.getClass();
                                ((xc[]) l34Var2.g)[l34Var2.f] = null;
                            } else {
                                xc xcVar2 = new xc(0, new byte[l34Var2.c]);
                                xc[] xcVarArr2 = (xc[]) l34Var2.g;
                                if (i5 > xcVarArr2.length) {
                                    l34Var2.g = (xc[]) Arrays.copyOf(xcVarArr2, xcVarArr2.length * 2);
                                }
                                xcVar = xcVar2;
                            }
                        } finally {
                        }
                    }
                    tx txVar4 = new tx(this.b, 5, ((tx) this.h).c);
                    txVar3.o = xcVar;
                    txVar3.X = txVar4;
                }
                return Math.min(i, (int) (((tx) this.h).c - this.c));
        }
    }

    public pjc(l34 l34Var) {
        this.d = l34Var;
        int i = l34Var.c;
        this.b = i;
        this.e = new yze(32);
        tx txVar = new tx(i, 4, 0L);
        this.f = txVar;
        this.g = txVar;
        this.h = txVar;
    }

    public pjc(l34 l34Var, byte b) {
        this.d = l34Var;
        int i = l34Var.c;
        this.b = i;
        this.e = new ija(32);
        tx txVar = new tx(i, 5, 0L);
        this.f = txVar;
        this.g = txVar;
        this.h = txVar;
    }
}
