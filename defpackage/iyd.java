package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class iyd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ lyd Y;
    public final /* synthetic */ hud Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iyd(lyd lydVar, hud hudVar, Continuation continuation) {
        super(2, continuation);
        this.Y = lydVar;
        this.Z = hudVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((iyd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new iyd(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            lyd lydVar = this.Y;
            AtomicLong atomicLong = lydVar.z0;
            hud hudVar = this.Z;
            atomicLong.compareAndSet(0L, hudVar.a);
            j73 j73VarD = ((l95) lydVar.Y.getValue()).d(hudVar.a, true);
            this.X = 1;
            if (e07.c(j73VarD, this) == pu3Var) {
                return pu3Var;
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
