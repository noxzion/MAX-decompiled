package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l57 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b0d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l57(b0d b0dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = b0dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l57) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l57(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object next;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Iterator it = ((List) this.Y.o).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((q57) next).c().contains("WebAppBackButtonPressed")) {
                    break;
                }
            }
            q57 q57Var = (q57) next;
            if (q57Var != null) {
                this.X = 1;
                if (q57Var.a("WebAppBackButtonPressed", "{}", this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
