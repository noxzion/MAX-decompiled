package defpackage;

import java.util.Collection;
import java.util.Objects;

/* loaded from: classes.dex */
public final class cn5 extends p0 {
    public final Object X;
    public final /* synthetic */ int c;
    public final q3e o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cn5(an5 an5Var, q3e q3eVar, Object obj, int i) {
        super(an5Var);
        this.c = i;
        this.o = q3eVar;
        this.X = obj;
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        an5 an5Var = this.b;
        Object obj = this.X;
        q3e q3eVar = this.o;
        switch (this.c) {
            case 0:
                try {
                    Object obj2 = q3eVar.get();
                    Objects.requireNonNull(obj2, "The initial value supplied is null");
                    an5Var.d(new bn5(b1eVar, obj2, (lk0) obj));
                    return;
                } catch (Throwable th) {
                    ek8.a0(th);
                    vw4.b(th, b1eVar);
                    return;
                }
            case 1:
                try {
                    Object obj3 = q3eVar.get();
                    if (obj3 == null) {
                        throw i15.b("The collectionSupplier returned a null Collection.");
                    }
                    h15 h15Var = i15.a;
                    an5Var.d(new in5(b1eVar, (j26) obj, (Collection) obj3));
                    return;
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    vw4.b(th2, b1eVar);
                    return;
                }
            default:
                try {
                    Object obj4 = q3eVar.get();
                    Objects.requireNonNull(obj4, "The seed supplied is null");
                    an5Var.d(new eo5(b1eVar, (mk0) obj, obj4, an5.a));
                    return;
                } catch (Throwable th3) {
                    ek8.a0(th3);
                    vw4.b(th3, b1eVar);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn5(rn5 rn5Var, dd9 dd9Var) {
        super(rn5Var);
        this.c = 1;
        a36 a36Var = a36.a;
        this.X = dd9Var;
        this.o = a36Var;
    }
}
