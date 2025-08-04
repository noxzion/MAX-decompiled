package defpackage;

import java.util.Collection;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ts9 extends w2 {
    public final /* synthetic */ int b;
    public final Object c;
    public final Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts9(nv9 nv9Var, Object obj, Object obj2, int i) {
        super(nv9Var);
        this.b = i;
        this.c = obj;
        this.o = obj2;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        nv9 nv9Var = this.a;
        Object obj = this.o;
        Object obj2 = this.c;
        switch (this.b) {
            case 0:
                try {
                    Object obj3 = ((q3e) obj2).get();
                    Objects.requireNonNull(obj3, "The initialSupplier returned a null value");
                    nv9Var.a(new ss9(bw9Var, obj3, (lk0) obj, 0));
                    return;
                } catch (Throwable th) {
                    ek8.a0(th);
                    cw4.b(th, bw9Var);
                    return;
                }
            case 1:
                try {
                    Object obj4 = ((q3e) obj2).get();
                    if (obj4 == null) {
                        throw i15.b("The collectionSupplier returned a null Collection.");
                    }
                    h15 h15Var = i15.a;
                    nv9Var.a(new gt9(bw9Var, (j26) obj, (Collection) obj4));
                    return;
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    cw4.b(th2, bw9Var);
                    return;
                }
            default:
                nv9Var.a(new cj4(bw9Var, (of3) obj2, (j6) obj));
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts9(nv9 nv9Var, j26 j26Var) {
        super(nv9Var);
        this.b = 1;
        a36 a36Var = a36.a;
        this.o = j26Var;
        this.c = a36Var;
    }
}
