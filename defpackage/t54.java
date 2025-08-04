package defpackage;

/* loaded from: classes.dex */
public final class t54 extends e13 {
    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.a) {
                    super.finalize();
                    return;
                }
                Object objB = this.b.b();
                m75.m("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.b)), objB == null ? null : objB.getClass().getName());
                d13 d13Var = this.c;
                if (d13Var != null) {
                    d13Var.l(this.b, this.o);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // defpackage.e13
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final e13 clone() {
        ez3.o(m0());
        return new t54(this.b, this.c, this.o != null ? new Throwable() : null);
    }
}
