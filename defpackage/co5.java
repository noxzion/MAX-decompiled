package defpackage;

import java.util.Collection;
import java.util.Objects;

/* loaded from: classes.dex */
public final class co5 extends p0 {
    public final /* synthetic */ int c;
    public final Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ co5(an5 an5Var, Object obj, int i) {
        super(an5Var);
        this.c = i;
        this.o = obj;
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        an5 an5Var = this.b;
        Object obj = this.o;
        switch (this.c) {
            case 0:
                dzc dzcVar = new dzc(b1eVar);
                fja.D(8, "capacityHint");
                azc azcVar = new azc(new hue());
                try {
                    Object objMo45apply = ((j26) obj).mo45apply(azcVar);
                    Objects.requireNonNull(objMo45apply, "handler returned a null Publisher");
                    bjb bjbVar = (bjb) objMo45apply;
                    ao5 ao5Var = new ao5(an5Var);
                    bo5 bo5Var = new bo5(dzcVar, azcVar, ao5Var);
                    ao5Var.o = bo5Var;
                    b1eVar.e(bo5Var);
                    ((an5) bjbVar).f(ao5Var);
                    ao5Var.c(0);
                    return;
                } catch (Throwable th) {
                    ek8.a0(th);
                    vw4.b(th, b1eVar);
                    return;
                }
            default:
                try {
                    Object obj2 = ((q3e) obj).get();
                    if (obj2 == null) {
                        throw i15.b("The collectionSupplier returned a null Collection.");
                    }
                    h15 h15Var = i15.a;
                    Collection collection = (Collection) obj2;
                    no5 no5Var = new no5(b1eVar);
                    no5Var.b = collection;
                    an5Var.d(no5Var);
                    return;
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    vw4.b(th2, b1eVar);
                    return;
                }
        }
    }
}
