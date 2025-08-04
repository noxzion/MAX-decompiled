package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fq7 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CharSequence Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq7(CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.Y = charSequence;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fq7) n((File) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fq7 fq7Var = new fq7(this.Y, continuation);
        fq7Var.X = obj;
        return fq7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        s5c s5cVar = new s5c(((File) this.X).getAbsolutePath());
        return new we7(new djc(new v9e(s5cVar, null)), this.Y.toString(), 2);
    }
}
