package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class et9 extends ms9 {
    public final /* synthetic */ int a;
    public final q3e b;

    public /* synthetic */ et9(q3e q3eVar, int i) {
        this.a = i;
        this.b = q3eVar;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        Object obj;
        q3e q3eVar = this.b;
        switch (this.a) {
            case 0:
                try {
                    Object obj2 = q3eVar.get();
                    Objects.requireNonNull(obj2, "The supplier returned a null ObservableSource");
                    ((nv9) obj2).a(bw9Var);
                    return;
                } catch (Throwable th) {
                    ek8.a0(th);
                    cw4.b(th, bw9Var);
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
                cw4.b(th, bw9Var);
                return;
        }
    }
}
