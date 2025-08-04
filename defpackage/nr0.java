package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class nr0 implements Closeable {
    public byte[] X;
    public wr0 a;
    public boolean b;
    public kuc c;
    public long o = -1;
    public int Y = -1;
    public int Z = -1;

    public final void a(long j) {
        wr0 wr0Var = this.a;
        if (wr0Var == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!this.b) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
        long j2 = wr0Var.b;
        if (j <= j2) {
            if (j < 0) {
                throw new IllegalArgumentException(us8.i(j, "newSize < 0: ").toString());
            }
            long j3 = j2 - j;
            while (true) {
                if (j3 <= 0) {
                    break;
                }
                kuc kucVar = wr0Var.a.g;
                int i = kucVar.c;
                long j4 = i - kucVar.b;
                if (j4 > j3) {
                    kucVar.c = i - ((int) j3);
                    break;
                } else {
                    wr0Var.a = kucVar.a();
                    bvc.a(kucVar);
                    j3 -= j4;
                }
            }
            this.c = null;
            this.o = j;
            this.X = null;
            this.Y = -1;
            this.Z = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                kuc kucVarR0 = wr0Var.r0(i2);
                int iMin = (int) Math.min(j5, 8192 - kucVarR0.c);
                int i3 = kucVarR0.c + iMin;
                kucVarR0.c = i3;
                j5 -= iMin;
                if (z) {
                    this.c = kucVarR0;
                    this.o = j2;
                    this.X = kucVarR0.a;
                    this.Y = i3 - iMin;
                    this.Z = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        wr0Var.b = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!(this.a != null)) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        this.a = null;
        this.c = null;
        this.o = -1L;
        this.X = null;
        this.Y = -1;
        this.Z = -1;
    }

    public final int d(long j) {
        wr0 wr0Var = this.a;
        if (wr0Var == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (j >= -1) {
            long j2 = wr0Var.b;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.c = null;
                    this.o = j;
                    this.X = null;
                    this.Y = -1;
                    this.Z = -1;
                    return -1;
                }
                kuc kucVar = wr0Var.a;
                kuc kucVar2 = this.c;
                long j3 = 0;
                if (kucVar2 != null) {
                    long j4 = this.o - (this.Y - kucVar2.b);
                    if (j4 > j) {
                        j2 = j4;
                        kucVar2 = kucVar;
                        kucVar = kucVar2;
                    } else {
                        j3 = j4;
                    }
                } else {
                    kucVar2 = kucVar;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        long j5 = (kucVar2.c - kucVar2.b) + j3;
                        if (j < j5) {
                            break;
                        }
                        kucVar2 = kucVar2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        kucVar = kucVar.g;
                        j2 -= kucVar.c - kucVar.b;
                    }
                    kucVar2 = kucVar;
                    j3 = j2;
                }
                if (this.b && kucVar2.d) {
                    byte[] bArr = kucVar2.a;
                    kuc kucVar3 = new kuc(Arrays.copyOf(bArr, bArr.length), kucVar2.b, kucVar2.c, false, true);
                    if (wr0Var.a == kucVar2) {
                        wr0Var.a = kucVar3;
                    }
                    kucVar2.b(kucVar3);
                    kucVar3.g.a();
                    kucVar2 = kucVar3;
                }
                this.c = kucVar2;
                this.o = j;
                this.X = kucVar2.a;
                int i = kucVar2.b + ((int) (j - j3));
                this.Y = i;
                int i2 = kucVar2.c;
                this.Z = i2;
                return i2 - i;
            }
        }
        throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(wr0Var.b)}, 2)));
    }
}
