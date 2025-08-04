package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s32 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ o42 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(o42 o42Var, Continuation continuation) {
        super(2, continuation);
        this.Y = o42Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        s32 s32Var = (s32) n((sz1) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        s32Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        s32 s32Var = new s32(this.Y, continuation);
        s32Var.X = obj;
        return s32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sz1 sz1Var = (sz1) this.X;
        o42 o42Var = this.Y;
        grd grdVar = o42Var.c;
        qz1 qz1Var = (qz1) grdVar.getValue();
        qz1 qz1VarA = null;
        if (qz1Var != null) {
            sz1 sz1Var2 = (sz1) o42Var.h.getValue();
            boolean z = false;
            boolean z2 = sz1Var2 != null && sz1Var2.b(sz1Var);
            rz1 rz1Var = sz1Var != null ? sz1Var.b : null;
            int i = rz1Var == null ? -1 : r32.$EnumSwitchMapping$0[rz1Var.ordinal()];
            if (i != -1) {
                if (i == 1) {
                    String str = sz1Var.c;
                    if (((str == null || str.length() == 0) ^ true) != false && !sz1Var.f) {
                    }
                } else if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                z = true;
            }
            qz1VarA = qz1.a(qz1Var, z2, z, o42Var.w.get(), 1);
        }
        grdVar.setValue(qz1VarA);
        o42Var.d.setValue(((jz1) o42Var.g.getValue()).a(o42Var));
        return jue.a;
    }
}
