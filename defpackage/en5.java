package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class en5 extends dhd implements e36 {
    public final an5 a;
    public final q3e b;
    public final lk0 c;

    public en5(an5 an5Var, b36 b36Var, lk0 lk0Var) {
        this.a = an5Var;
        this.b = b36Var;
        this.c = lk0Var;
    }

    @Override // defpackage.e36
    public final an5 b() {
        return new cn5(this.a, this.b, this.c, 0);
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        try {
            Object obj = this.b.get();
            Objects.requireNonNull(obj, "The initialSupplier returned a null value");
            this.a.d(new dn5(zhdVar, obj, this.c));
        } catch (Throwable th) {
            ek8.a0(th);
            cw4.c(th, zhdVar);
        }
    }
}
