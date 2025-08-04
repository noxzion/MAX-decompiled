package defpackage;

import java.util.Collection;

/* loaded from: classes.dex */
public final class ov9 extends w2 {
    public final /* synthetic */ int b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov9(nv9 nv9Var, Object obj, int i) {
        super(nv9Var);
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        nv9 nv9Var = this.a;
        Object obj = this.c;
        switch (this.b) {
            case 0:
                pn1 pn1Var = new pn1(bw9Var);
                bw9Var.d(pn1Var);
                qmc qmcVar = (qmc) obj;
                bj4.e(pn1Var, qmcVar.b(new q36((Object) this, (Object) pn1Var, false, 11)));
                return;
            case 1:
                nv9Var.a(new aw9(bw9Var, (y15) ((qmc) obj)));
                return;
            default:
                try {
                    Object obj2 = ((q3e) obj).get();
                    if (obj2 == null) {
                        throw i15.b("The collectionSupplier returned a null Collection.");
                    }
                    h15 h15Var = i15.a;
                    nv9Var.a(new i73(bw9Var, 4, (Collection) obj2));
                    return;
                } catch (Throwable th) {
                    ek8.a0(th);
                    cw4.b(th, bw9Var);
                    return;
                }
        }
    }
}
