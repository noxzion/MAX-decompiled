package defpackage;

import java.util.List;
import java.util.ListIterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ms5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ os5 Y;
    public final /* synthetic */ ep5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms5(os5 os5Var, ep5 ep5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = os5Var;
        this.Z = ep5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ms5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ms5(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        int iNextIndex;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            os5 os5Var = this.Y;
            List list = (List) os5Var.X.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (((xye) listIterator.previous()).b == wye.b) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            ep5 ep5VarA = ep5.a(this.Z, null, iNextIndex + 1, null, 262135);
            this.X = 1;
            b92 b92Var = (b92) os5Var.b;
            b92Var.getClass();
            Object objU = xs7.U(b92Var.Y, new j82(b92Var, ep5VarA, null, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
