package defpackage;

import java.io.IOException;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class he5 extends l5e implements i26 {
    public final /* synthetic */ le5 X;
    public final /* synthetic */ List Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he5(le5 le5Var, List list, Continuation continuation) {
        super(2, continuation);
        this.X = le5Var;
        this.Y = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws IOException {
        he5 he5Var = (he5) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        he5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new he5(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws IOException {
        wx3.H(obj);
        le5.a(this.X, this.Y);
        return jue.a;
    }
}
