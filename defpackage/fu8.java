package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fu8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nu8 Y;
    public final /* synthetic */ Long Z;
    public final /* synthetic */ jv5 w0;
    public final /* synthetic */ CharSequence x0;
    public final /* synthetic */ boolean y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu8(nu8 nu8Var, Long l, jv5 jv5Var, CharSequence charSequence, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = nu8Var;
        this.Z = l;
        this.w0 = jv5Var;
        this.x0 = charSequence;
        this.y0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fu8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fu8(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jv5 jv5Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        nu8 nu8Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            i22 i22Var = (i22) nu8Var.b.getValue();
            if (i22Var != null) {
                Long l = this.Z;
                long j = i22Var.a;
                if (l != null || (jv5Var = this.w0) == null) {
                    CharSequence charSequence = this.x0;
                    if (charSequence != null && !h0e.c0(charSequence)) {
                        h29 h29Var = (h29) nu8Var.Y.getValue();
                        this.X = 3;
                        if (h29Var.a(j, this.x0, this.Z, this.w0, this.y0, this) == pu3Var) {
                            return pu3Var;
                        }
                    }
                } else {
                    List listO = hr1.o(j);
                    if (jv5Var.b == null || !jv5Var.c) {
                        iv5 iv5Var = (iv5) nu8Var.w0.getValue();
                        this.X = 2;
                        iv5Var.getClass();
                        Object objF = n1g.f(new hv5(iv5Var, jv5Var, listO, null), this);
                        if (objF != pu3Var) {
                            objF = jueVar;
                        }
                        if (objF == pu3Var) {
                            return pu3Var;
                        }
                    } else {
                        zu5 zu5Var = (zu5) nu8Var.Z.getValue();
                        this.X = 1;
                        zu5Var.getClass();
                        Object objF2 = n1g.f(new yu5(zu5Var, jv5Var, listO, null), this);
                        if (objF2 != pu3Var) {
                            objF2 = jueVar;
                        }
                        if (objF2 == pu3Var) {
                            return pu3Var;
                        }
                    }
                }
            }
            return jueVar;
        }
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wx3.H(obj);
        nu8Var.M0.setValue(null);
        nu8Var.s();
        return jueVar;
    }
}
