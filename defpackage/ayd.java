package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ayd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kyd Y;
    public final /* synthetic */ Set Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayd(kyd kydVar, Set set, Continuation continuation) {
        super(2, continuation);
        this.Y = kydVar;
        this.Z = set;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ayd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ayd(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        Set set = this.Z;
        kyd kydVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            if (kydVar.b == mvd.c) {
                v2c v2cVar = (v2c) kydVar.Y.getValue();
                List listS0 = o23.s0(set);
                this.X = 1;
                if (v2cVar.c(listS0, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                j73 j73VarD = ((fa5) kydVar.Z.getValue()).d(o23.s0(set));
                this.X = 2;
                if (e07.c(j73VarD, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        int i2 = sca.F;
        int size = set.size();
        k77[] k77VarArr = kyd.G0;
        String strS = kydVar.s(size);
        taf.o(kydVar.E0, new p6d(phc.x, new lge(kydVar.o.getString(i2, strS))));
        return jue.a;
    }
}
