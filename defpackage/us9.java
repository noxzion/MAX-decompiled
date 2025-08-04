package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class us9 extends dhd implements f36 {
    public final nv9 a;
    public final q3e b;
    public final lk0 c;

    public us9(lx7 lx7Var, b36 b36Var, xsd xsdVar) {
        this.a = lx7Var;
        this.b = b36Var;
        this.c = xsdVar;
    }

    @Override // defpackage.f36
    public final ms9 c() {
        return new ts9(this.a, this.b, this.c, 0);
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        try {
            Object obj = this.b.get();
            Objects.requireNonNull(obj, "The initialSupplier returned a null value");
            this.a.a(new ss9(zhdVar, obj, this.c, 1));
        } catch (Throwable th) {
            ek8.a0(th);
            cw4.c(th, zhdVar);
        }
    }
}
