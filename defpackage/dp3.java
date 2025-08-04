package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dp3 extends l5e implements i26 {
    public final /* synthetic */ fp3 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp3(fp3 fp3Var, String str, Continuation continuation) {
        super(2, continuation);
        this.X = fp3Var;
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dp3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dp3(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        fp3 fp3Var = this.X;
        List list = ((bk3) fp3Var.b.getValue()).c;
        if (list != null) {
            return fp3.a(fp3Var, list, this.Y);
        }
        return null;
    }
}
