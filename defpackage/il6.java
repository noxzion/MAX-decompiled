package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class il6 implements tld {
    public int X;
    public final at0 Y;
    public int a;
    public int b;
    public int c;
    public int o;

    public il6(at0 at0Var) {
        this.Y = at0Var;
    }

    @Override // defpackage.tld
    public final long c(wr0 wr0Var, long j) throws IOException {
        int i;
        int i2;
        do {
            int i3 = this.o;
            at0 at0Var = this.Y;
            if (i3 != 0) {
                long jC = at0Var.c(wr0Var, Math.min(j, i3));
                if (jC == -1) {
                    return -1L;
                }
                this.o -= (int) jC;
                return jC;
            }
            at0Var.R(this.X);
            this.X = 0;
            if ((this.b & 4) != 0) {
                return -1L;
            }
            i = this.c;
            int iS = nze.s(at0Var);
            this.o = iS;
            this.a = iS;
            int i4 = at0Var.readByte() & 255;
            this.b = at0Var.readByte() & 255;
            Logger logger = jl6.X;
            if (logger.isLoggable(Level.FINE)) {
                uu0 uu0Var = vk6.a;
                logger.fine(vk6.a(true, this.c, this.a, i4, this.b));
            }
            i2 = at0Var.readInt() & Integer.MAX_VALUE;
            this.c = i2;
            if (i4 != 9) {
                throw new IOException(i4 + " != TYPE_CONTINUATION");
            }
        } while (i2 == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.tld
    public final xje p() {
        return this.Y.p();
    }
}
