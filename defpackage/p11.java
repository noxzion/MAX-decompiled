package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.exception.ChatNotFoundException;

/* loaded from: classes.dex */
public final class p11 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ x11 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p11(long j, x11 x11Var, Continuation continuation) {
        super(2, continuation);
        this.Y = j;
        this.Z = x11Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        p11 p11Var = (p11) n((i22) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        p11Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        p11 p11Var = new p11(this.Y, this.Z, continuation);
        p11Var.X = obj;
        return p11Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i22 i22Var = (i22) this.X;
        if (i22Var != null) {
            x11 x11Var = this.Z;
            xs7.E(x11Var.a, ((n3a) ((pae) x11Var.f.getValue())).a(), null, new o11(x11Var, i22Var, null), 2);
            return jue.a;
        }
        throw new ChatNotFoundException("chat not found for id =#" + this.Y);
    }
}
