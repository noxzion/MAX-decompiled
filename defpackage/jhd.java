package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class jhd extends dhd {
    public final /* synthetic */ int a;
    public final q3e b;

    public /* synthetic */ jhd(q3e q3eVar, int i) {
        this.a = i;
        this.b = q3eVar;
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        Object obj;
        q3e q3eVar = this.b;
        switch (this.a) {
            case 0:
                try {
                    Object obj2 = q3eVar.get();
                    Objects.requireNonNull(obj2, "The singleSupplier returned a null SingleSource");
                    ((dhd) obj2).k(zhdVar);
                    return;
                } catch (Throwable th) {
                    ek8.a0(th);
                    cw4.c(th, zhdVar);
                    return;
                }
            default:
                try {
                    obj = q3eVar.get();
                } catch (Throwable th2) {
                    th = th2;
                    ek8.a0(th);
                }
                if (obj == null) {
                    throw i15.b("Supplier returned a null Throwable.");
                }
                h15 h15Var = i15.a;
                th = (Throwable) obj;
                cw4.c(th, zhdVar);
                return;
        }
    }
}
