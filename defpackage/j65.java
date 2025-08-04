package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j65 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ m65 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j65(m65 m65Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Z = str;
        this.w0 = m65Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j65) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j65 j65Var = new j65(this.w0, this.Z, continuation);
        j65Var.Y = obj;
        return j65Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        rj5 rj5Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5Var = (rj5) this.Y;
            pn2 pn2Var = new pn2(dfa.z1, 13);
            pn2Var.s("url", this.Z);
            sce sceVar = (sce) this.w0.b.getValue();
            this.Y = rj5Var;
            this.X = 1;
            obj = sceVar.e(pn2Var, this);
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
            rj5Var = (rj5) this.Y;
            wx3.H(obj);
        }
        this.Y = null;
        this.X = 2;
        if (rj5Var.a(obj, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
