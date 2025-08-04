package defpackage;

import kotlin.coroutines.Continuation;
import one.me.complaintbottomsheet.ComplaintBottomSheet;

/* loaded from: classes.dex */
public final class n63 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ ComplaintBottomSheet w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n63(rn1 rn1Var, Continuation continuation, ComplaintBottomSheet complaintBottomSheet) {
        super(2, continuation);
        this.Z = rn1Var;
        this.w0 = complaintBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n63) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n63 n63Var = new n63((rn1) this.Z, continuation, this.w0);
        n63Var.Y = obj;
        return n63Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            a40 a40Var = new a40(new i7c(), (rj5) this.Y, this.w0);
            this.X = 1;
            if (this.Z.c(a40Var, this) == pu3Var) {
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
