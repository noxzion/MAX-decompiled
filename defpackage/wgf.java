package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wgf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zgf Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wgf(zgf zgfVar, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = zgfVar;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wgf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wgf(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            zgf zgfVar = this.Y;
            xff xffVarA = zgf.a(zgfVar);
            this.X = 1;
            xffVarA.getClass();
            obj = r1g.h(xffVarA.a, new ct8(xffVarA, this.Z, zgfVar.a, zgfVar.b), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
