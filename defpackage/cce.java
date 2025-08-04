package defpackage;

import java.util.function.UnaryOperator;

/* loaded from: classes2.dex */
public final /* synthetic */ class cce implements UnaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ dce b;

    public /* synthetic */ cce(dce dceVar, int i) {
        this.a = i;
        this.b = dceVar;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                u1d u1dVar = (u1d) obj;
                if (u1dVar != null) {
                    u1dVar.d(false);
                }
                return this.b.g();
            default:
                return dce.d(this.b, (u1d) obj);
        }
    }
}
