package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class u0c implements zs0 {
    public final wr0 a = new wr0();
    public boolean b;
    public final fjd c;

    public u0c(fjd fjdVar) {
        this.c = fjdVar;
    }

    @Override // defpackage.zs0
    public final zs0 A(int i) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.x0(i);
        E();
        return this;
    }

    @Override // defpackage.zs0
    public final zs0 C(int i) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.u0(i);
        E();
        return this;
    }

    @Override // defpackage.zs0
    public final zs0 E() {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        wr0 wr0Var = this.a;
        long jN = wr0Var.n();
        if (jN > 0) {
            this.c.N(wr0Var, jN);
        }
        return this;
    }

    @Override // defpackage.zs0
    public final zs0 L(String str) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.A0(str);
        E();
        return this;
    }

    @Override // defpackage.zs0
    public final zs0 M(uu0 uu0Var) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.s0(uu0Var);
        E();
        return this;
    }

    @Override // defpackage.fjd
    public final void N(wr0 wr0Var, long j) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.N(wr0Var, j);
        E();
    }

    @Override // defpackage.zs0
    public final zs0 P(long j) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.w0(j);
        E();
        return this;
    }

    @Override // defpackage.zs0
    public final zs0 b0(int i, byte[] bArr, int i2) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.write(bArr, i, i2);
        E();
        return this;
    }

    @Override // defpackage.fjd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        fjd fjdVar = this.c;
        if (this.b) {
            return;
        }
        try {
            wr0 wr0Var = this.a;
            long j = wr0Var.b;
            if (j > 0) {
                fjdVar.N(wr0Var, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            fjdVar.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.zs0, defpackage.fjd, java.io.Flushable
    public final void flush() {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        wr0 wr0Var = this.a;
        long j = wr0Var.b;
        fjd fjdVar = this.c;
        if (j > 0) {
            fjdVar.N(wr0Var, j);
        }
        fjdVar.flush();
    }

    @Override // defpackage.zs0
    public final wr0 getBuffer() {
        return this.a;
    }

    @Override // defpackage.zs0
    public final zs0 i0(long j) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.v0(j);
        E();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.b;
    }

    @Override // defpackage.fjd
    public final xje p() {
        return this.c.p();
    }

    public final String toString() {
        return "buffer(" + this.c + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.a.write(byteBuffer);
        E();
        return iWrite;
    }

    @Override // defpackage.zs0
    public final zs0 x() {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        wr0 wr0Var = this.a;
        long j = wr0Var.b;
        if (j > 0) {
            this.c.N(wr0Var, j);
        }
        return this;
    }

    @Override // defpackage.zs0
    public final zs0 y(int i) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.a.y0(i);
        E();
        return this;
    }

    @Override // defpackage.zs0
    public final zs0 write(byte[] bArr) {
        if (!this.b) {
            wr0 wr0Var = this.a;
            wr0Var.getClass();
            wr0Var.write(bArr, 0, bArr.length);
            E();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }
}
