package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes.dex */
public final class k65 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ou3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k65(ou3 ou3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ou3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((k65) n((Throwable) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k65 k65Var = new k65(this.Y, continuation);
        k65Var.X = obj;
        return k65Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z;
        wx3.H(obj);
        Throwable th = (Throwable) this.X;
        if ((th instanceof TamErrorException) && iu7.F(((TamErrorException) th).a.b)) {
            String name = this.Y.getClass().getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.w0, name, "ExternalCallback request failed with " + th + ". Retrying", null);
            }
            z = true;
        } else {
            String name2 = this.Y.getClass().getName();
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.w0, name2, "ExternalCallback request failed with " + th + ". Couldn't recover", null);
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
