package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class aq7 extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((aq7) n((File) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        aq7 aq7Var = new aq7(2, continuation);
        aq7Var.X = obj;
        return aq7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return new djc(new v9e(new s5c(((File) this.X).getAbsolutePath()), null));
    }
}
