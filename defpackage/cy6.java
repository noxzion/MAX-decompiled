package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cy6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ly6 Y;
    public final /* synthetic */ t97 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy6(ly6 ly6Var, t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ly6Var;
        this.Z = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cy6 cy6Var = (cy6) n((so7) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cy6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cy6 cy6Var = new cy6(this.Y, this.Z, continuation);
        cy6Var.X = obj;
        return cy6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        so7 so7Var = (so7) this.X;
        ly6 ly6Var = this.Y;
        int i = ((v3a) ly6Var.A0.getValue()).b;
        String strO = p0e.O(6, "*");
        String str = (String) ly6Var.C0.getValue();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String str2 = "'+" + i + strO + h0e.z0(4, sb.toString()) + "'";
        boolean z = so7Var instanceof no7;
        t97 t97Var = this.Z;
        if (z) {
            ((pv3) t97Var.getValue()).a(null, new vo7(rf0.h("Phone: ", str2), ((no7) so7Var).b));
        } else if (so7Var instanceof oo7) {
            ((pv3) t97Var.getValue()).a(null, new vo7(str2, 0));
        } else if (so7Var instanceof po7) {
            ((pv3) t97Var.getValue()).a(null, new vo7(str2, 1));
        } else if (so7Var != null && !(so7Var instanceof ro7)) {
            throw new NoWhenBranchMatchedException();
        }
        return jue.a;
    }
}
