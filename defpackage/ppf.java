package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;

/* loaded from: classes.dex */
public final class ppf implements Closeable {
    public final zs0 Z;
    public final wr0 b;
    public boolean c;
    public xo8 o;
    public final Random w0;
    public final boolean x0;
    public final boolean y0;
    public final long z0;
    public final wr0 a = new wr0();
    public final byte[] X = new byte[4];
    public final nr0 Y = new nr0();

    public ppf(u0c u0cVar, Random random, boolean z, boolean z2, long j) {
        this.Z = u0cVar;
        this.w0 = random;
        this.x0 = z;
        this.y0 = z2;
        this.z0 = j;
        this.b = u0cVar.a;
    }

    public final void a(int i, uu0 uu0Var) {
        if (this.c) {
            throw new IOException("closed");
        }
        int iC = uu0Var.c();
        if (iC > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        wr0 wr0Var = this.b;
        wr0Var.u0(i | 128);
        wr0Var.u0(iC | 128);
        Random random = this.w0;
        byte[] bArr = this.X;
        random.nextBytes(bArr);
        wr0Var.write(bArr, 0, bArr.length);
        if (iC > 0) {
            long j = wr0Var.b;
            uu0Var.k(wr0Var, uu0Var.c());
            nr0 nr0Var = this.Y;
            wr0Var.m0(nr0Var);
            nr0Var.d(j);
            gp0.I(nr0Var, bArr);
            nr0Var.close();
        }
        this.Z.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        xo8 xo8Var = this.o;
        if (xo8Var != null) {
            xo8Var.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(defpackage.uu0 r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppf.d(uu0):void");
    }
}
