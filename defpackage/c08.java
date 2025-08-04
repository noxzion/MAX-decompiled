package defpackage;

import android.os.Build;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c08 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ nna Y;
    public /* synthetic */ nna Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c08(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        nna nnaVar = (nna) obj;
        nna nnaVar2 = (nna) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                c08 c08Var = new c08(3, continuation, 0);
                c08Var.Y = nnaVar;
                c08Var.Z = nnaVar2;
                return c08Var.o(jue.a);
            case 1:
                c08 c08Var2 = new c08(3, continuation, 1);
                c08Var2.Y = nnaVar;
                c08Var2.Z = nnaVar2;
                return c08Var2.o(jue.a);
            default:
                c08 c08Var3 = new c08(3, continuation, 2);
                c08Var3.Y = nnaVar;
                c08Var3.Z = nnaVar2;
                return c08Var3.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                nna nnaVar = this.Y;
                nna nnaVar2 = this.Z;
                int iOrdinal = nnaVar.ordinal();
                p3b p3bVar = p3b.a;
                if (iOrdinal == 0) {
                    return p3bVar;
                }
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                int iOrdinal2 = nnaVar2.ordinal();
                if (iOrdinal2 == 0) {
                    return p3bVar;
                }
                if (iOrdinal2 == 1) {
                    return p3b.b;
                }
                throw new NoWhenBranchMatchedException();
            case 1:
                wx3.H(obj);
                return Boolean.valueOf(Build.VERSION.SDK_INT >= 34 && this.Y == nna.b && this.Z == nna.a);
            default:
                wx3.H(obj);
                nna nnaVar3 = this.Y;
                nna nnaVar4 = this.Z;
                nna nnaVar5 = nna.a;
                return Boolean.valueOf(nnaVar3 == nnaVar5 || nnaVar4 == nnaVar5);
        }
    }
}
