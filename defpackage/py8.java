package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class py8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py8(zz8 zz8Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((py8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new py8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        zz8 zz8Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            e29 e29Var = (e29) zz8Var.M0.getValue();
            long j = zz8Var.b.a;
            this.X = 1;
            obj = e29Var.b(j, this.Z, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            wx3.H(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            zr7 zr7VarC = ((n3a) zz8Var.Y).c();
            oy8 oy8Var = new oy8(zz8Var, null);
            this.X = 2;
            if (xs7.U(zr7VarC, oy8Var, this) == pu3Var) {
                return pu3Var;
            }
        }
        return jue.a;
    }
}
