package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class je5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ le5 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je5(le5 le5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = le5Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((je5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new je5(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            le5 le5Var = this.Y;
            djc djcVar = new djc(new fk5(le5Var.c, new ck5(le5Var.m, new ge5(this.Z, null)), new gw2(11, le5Var), null));
            bw bwVar = new bw(7, le5Var);
            this.X = 1;
            if (djcVar.c(bwVar, this) == pu3Var) {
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
