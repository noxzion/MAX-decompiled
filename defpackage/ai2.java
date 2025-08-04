package defpackage;

import java.io.IOException;
import java.util.Collection;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ai2 extends l5e implements i26 {
    public final /* synthetic */ Collection X;
    public final /* synthetic */ di2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai2(Set set, di2 di2Var, Continuation continuation) {
        super(2, continuation);
        this.X = set;
        this.Y = di2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws IOException {
        ai2 ai2Var = (ai2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ai2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ai2((Set) this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws IOException {
        wx3.H(obj);
        di2 di2Var = this.Y;
        String strC0 = o23.c0(this.X, ", ", null, null, new l(23, di2Var), 30);
        int iT = hr1.t(di2Var.A0);
        l05 l05Var = di2Var.B0;
        Collection collection = this.X;
        if (iT == 0) {
            taf.o(l05Var, pfa.k(collection, new hge(l8a.g2), new lge(strC0)));
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            taf.o(l05Var, pfa.l(collection, new hge(l8a.h2), new lge(strC0)));
        }
        return jue.a;
    }
}
