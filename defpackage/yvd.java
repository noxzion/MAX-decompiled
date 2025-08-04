package defpackage;

import java.util.function.UnaryOperator;

/* loaded from: classes2.dex */
public final /* synthetic */ class yvd implements UnaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ fvd b;

    public /* synthetic */ yvd(fvd fvdVar, int i) {
        this.a = i;
        this.b = fvdVar;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        xvd xvdVar = (xvd) obj;
        switch (this.a) {
            case 0:
                return new xvd(xvdVar.a, this.b.b);
            default:
                return new xvd(xvdVar.a, this.b.b);
        }
    }
}
