package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class s7e implements k50 {
    public final Object b;
    public final qld c = new qld();

    public s7e(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.k50
    public final ByteBuffer a() {
        ByteBuffer byteBufferA;
        synchronized (this.b) {
            byteBufferA = this.c.a();
        }
        return byteBufferA;
    }

    @Override // defpackage.k50
    public final void b(ByteBuffer byteBuffer) {
        synchronized (this.b) {
            this.c.b(byteBuffer);
        }
    }

    @Override // defpackage.k50
    public final void c() {
        synchronized (this.b) {
            this.c.c();
        }
    }

    @Override // defpackage.k50
    public final boolean d() {
        boolean zD;
        synchronized (this.b) {
            zD = this.c.d();
        }
        return zD;
    }

    @Override // defpackage.k50
    public final h50 e(h50 h50Var) {
        h50 h50VarE;
        synchronized (this.b) {
            h50VarE = this.c.e(h50Var);
        }
        return h50VarE;
    }

    @Override // defpackage.k50
    public final long f(long j) {
        long jG;
        synchronized (this.b) {
            jG = this.c.g(j);
        }
        return jG;
    }

    @Override // defpackage.k50
    public final void flush() {
        synchronized (this.b) {
            this.c.flush();
        }
    }

    @Override // defpackage.k50
    public final boolean isActive() {
        boolean zIsActive;
        synchronized (this.b) {
            zIsActive = this.c.isActive();
        }
        return zIsActive;
    }

    @Override // defpackage.k50
    public final void reset() {
        synchronized (this.b) {
            this.c.reset();
        }
    }
}
