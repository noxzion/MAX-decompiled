package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class ol6 implements Closeable {
    public static final Logger Z = Logger.getLogger(vk6.class.getName());
    public final zs0 X;
    public final boolean Y;
    public final wr0 a;
    public int b;
    public boolean c;
    public final nk6 o;

    public ol6(zs0 zs0Var, boolean z) {
        this.X = zs0Var;
        this.Y = z;
        wr0 wr0Var = new wr0();
        this.a = wr0Var;
        this.b = 16384;
        this.o = new nk6(wr0Var);
    }

    public final synchronized void S(int i, long j) {
        if (this.c) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        g(i, 4, 8, 0);
        this.X.A((int) j);
        this.X.flush();
    }

    public final void U(int i, long j) {
        while (j > 0) {
            long jMin = Math.min(this.b, j);
            j -= jMin;
            g(i, (int) jMin, 9, j == 0 ? 4 : 0);
            this.X.N(this.a, jMin);
        }
    }

    public final synchronized void a(y5d y5dVar) {
        try {
            if (this.c) {
                throw new IOException("closed");
            }
            int i = this.b;
            int i2 = y5dVar.a;
            if ((i2 & 32) != 0) {
                i = y5dVar.b[5];
            }
            this.b = i;
            if (((i2 & 2) != 0 ? y5dVar.b[1] : -1) != -1) {
                nk6 nk6Var = this.o;
                int i3 = (i2 & 2) != 0 ? y5dVar.b[1] : -1;
                nk6Var.getClass();
                int iMin = Math.min(i3, 16384);
                int i4 = nk6Var.c;
                if (i4 != iMin) {
                    if (iMin < i4) {
                        nk6Var.a = Math.min(nk6Var.a, iMin);
                    }
                    nk6Var.b = true;
                    nk6Var.c = iMin;
                    int i5 = nk6Var.g;
                    if (iMin < i5) {
                        if (iMin == 0) {
                            cs.W(nk6Var.d, null);
                            nk6Var.e = nk6Var.d.length - 1;
                            nk6Var.f = 0;
                            nk6Var.g = 0;
                        } else {
                            nk6Var.a(i5 - iMin);
                        }
                    }
                }
            }
            g(0, 0, 4, 1);
            this.X.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.c = true;
        this.X.close();
    }

    public final synchronized void d(boolean z, int i, wr0 wr0Var, int i2) {
        if (this.c) {
            throw new IOException("closed");
        }
        g(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            this.X.N(wr0Var, i2);
        }
    }

    public final synchronized void flush() {
        if (this.c) {
            throw new IOException("closed");
        }
        this.X.flush();
    }

    public final void g(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = Z;
        if (logger.isLoggable(level)) {
            logger.fine(vk6.a(false, i, i2, i3, i4));
        }
        if (i2 > this.b) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.b + ": " + i2).toString());
        }
        if ((((int) 2147483648L) & i) != 0) {
            throw new IllegalArgumentException(wn6.h(i, "reserved bit set: ").toString());
        }
        byte[] bArr = nze.a;
        zs0 zs0Var = this.X;
        zs0Var.C((i2 >>> 16) & 255);
        zs0Var.C((i2 >>> 8) & 255);
        zs0Var.C(i2 & 255);
        zs0Var.C(i3 & 255);
        zs0Var.C(i4 & 255);
        zs0Var.A(i & Integer.MAX_VALUE);
    }

    public final synchronized void m(int i, byte[] bArr, int i2) {
        try {
            if (this.c) {
                throw new IOException("closed");
            }
            if (hr1.t(i2) == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
            g(0, bArr.length + 8, 7, 0);
            this.X.A(i);
            this.X.A(hr1.t(i2));
            if (!(bArr.length == 0)) {
                this.X.write(bArr);
            }
            this.X.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void n(int i, int i2, boolean z) {
        if (this.c) {
            throw new IOException("closed");
        }
        g(0, 8, 6, z ? 1 : 0);
        this.X.A(i);
        this.X.A(i2);
        this.X.flush();
    }

    public final synchronized void o(int i, int i2) {
        if (this.c) {
            throw new IOException("closed");
        }
        if (hr1.t(i2) == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        g(i, 4, 3, 0);
        this.X.A(hr1.t(i2));
        this.X.flush();
    }
}
