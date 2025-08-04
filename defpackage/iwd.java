package defpackage;

import java.util.function.UnaryOperator;

/* loaded from: classes2.dex */
public final /* synthetic */ class iwd implements UnaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ gvd b;

    public /* synthetic */ iwd(gvd gvdVar, int i) {
        this.a = i;
        this.b = gvdVar;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                break;
        }
        return new mwd(this.b.b, ((mwd) obj).b);
    }
}
