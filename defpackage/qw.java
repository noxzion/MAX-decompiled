package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class qw extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ tw Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw(tw twVar, Continuation continuation) {
        super(2, continuation);
        this.Y = twVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qw) n((Throwable) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qw qwVar = new qw(this.Y, continuation);
        qwVar.X = obj;
        return qwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z;
        wx3.H(obj);
        Throwable th = (Throwable) this.X;
        boolean z2 = th instanceof TamErrorException;
        tw twVar = this.Y;
        if (z2 && iu7.F(((TamErrorException) th).a.b)) {
            udd.s(twVar.i, "request failed with " + th + ". Retrying", null);
            z = true;
        } else {
            udd.s(twVar.i, "request failed with " + th + ". Couldn't recover", null);
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
