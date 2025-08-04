package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class r74 implements g75 {
    public int Y;
    public int Z;
    public final jz3 b;
    public final long c;
    public long o;
    public byte[] X = new byte[65536];
    public final byte[] a = new byte[4096];

    static {
        g78.a("media3.extractor");
    }

    public r74(jz3 jz3Var, long j, long j2) {
        this.b = jz3Var;
        this.o = j;
        this.c = j2;
    }

    public final boolean b(int i, boolean z) throws EOFException, InterruptedIOException {
        c(i);
        int iE = this.Z - this.Y;
        while (iE < i) {
            iE = e(this.X, this.Y, i, iE, z);
            if (iE == -1) {
                return false;
            }
            this.Z = this.Y + iE;
        }
        this.Y += i;
        return true;
    }

    public final void c(int i) {
        int i2 = this.Y + i;
        byte[] bArr = this.X;
        if (i2 > bArr.length) {
            this.X = Arrays.copyOf(this.X, oze.j(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final int d(int i, byte[] bArr, int i2) throws EOFException, InterruptedIOException {
        int iMin;
        c(i2);
        int i3 = this.Z;
        int i4 = this.Y;
        int i5 = i3 - i4;
        if (i5 == 0) {
            iMin = e(this.X, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.Z += iMin;
        } else {
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(this.X, this.Y, bArr, i, iMin);
        this.Y += iMin;
        return iMin;
    }

    public final int e(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.b.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    public final int f(int i) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.Z, i);
        h(iMin);
        if (iMin == 0) {
            byte[] bArr = this.a;
            iMin = e(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        if (iMin != -1) {
            this.o += iMin;
        }
        return iMin;
    }

    @Override // defpackage.g75
    public final long g() {
        return this.o;
    }

    public final void h(int i) {
        int i2 = this.Z - i;
        this.Z = i2;
        this.Y = 0;
        byte[] bArr = this.X;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.X = bArr2;
    }

    @Override // defpackage.g75
    public final boolean i(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.Z;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.X, 0, bArr, i, iMin);
            h(iMin);
        }
        int iE = iMin;
        while (iE < i2 && iE != -1) {
            iE = e(bArr, i, i2, iE, z);
        }
        if (iE != -1) {
            this.o += iE;
        }
        return iE != -1;
    }

    @Override // defpackage.g75
    public final void m(int i, byte[] bArr, int i2) {
        r(bArr, i, i2, false);
    }

    @Override // defpackage.g75
    public final boolean r(byte[] bArr, int i, int i2, boolean z) {
        if (!b(i2, z)) {
            return false;
        }
        System.arraycopy(this.X, this.Y - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int i3 = this.Z;
        int iE = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.X, 0, bArr, i, iMin);
            h(iMin);
            iE = iMin;
        }
        if (iE == 0) {
            iE = e(bArr, i, i2, 0, true);
        }
        if (iE != -1) {
            this.o += iE;
        }
        return iE;
    }

    @Override // defpackage.g75
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        i(bArr, i, i2, false);
    }

    @Override // defpackage.g75
    public final long s() {
        return this.o + this.Y;
    }

    @Override // defpackage.g75
    public final void t(int i) throws EOFException, InterruptedIOException {
        b(i, false);
    }

    @Override // defpackage.g75
    public final long x() {
        return this.c;
    }

    @Override // defpackage.g75
    public final void y() {
        this.Y = 0;
    }

    @Override // defpackage.g75
    public final void z(int i) {
        int iMin = Math.min(this.Z, i);
        h(iMin);
        int iE = iMin;
        while (iE < i && iE != -1) {
            iE = e(this.a, -iE, Math.min(i, this.a.length + iE), iE, false);
        }
        if (iE != -1) {
            this.o += iE;
        }
    }
}
