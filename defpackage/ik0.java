package defpackage;

/* loaded from: classes.dex */
public final class ik0 implements xi4, er {
    public jn X;
    public boolean Y;
    public volatile boolean Z;
    public final bw9 a;
    public final jk0 b;
    public boolean c;
    public boolean o;
    public long w0;

    public ik0(bw9 bw9Var, jk0 jk0Var) {
        this.a = bw9Var;
        this.b = jk0Var;
    }

    public final void a(long j, Object obj) {
        if (this.Z) {
            return;
        }
        if (!this.Y) {
            synchronized (this) {
                try {
                    if (this.Z) {
                        return;
                    }
                    if (this.w0 == j) {
                        return;
                    }
                    if (this.o) {
                        jn jnVar = this.X;
                        if (jnVar == null) {
                            jnVar = new jn(1, (byte) 0);
                            this.X = jnVar;
                        }
                        jnVar.d(obj);
                        return;
                    }
                    this.c = true;
                    this.Y = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        test(obj);
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        this.b.B(this);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.Z;
    }

    @Override // defpackage.v1b
    public final boolean test(Object obj) {
        return this.Z || ap9.a(this.a, obj);
    }
}
