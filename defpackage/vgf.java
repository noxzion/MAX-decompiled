package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vgf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zgf Y;
    public final /* synthetic */ hm0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgf(zgf zgfVar, hm0 hm0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = zgfVar;
        this.Z = hm0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vgf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vgf(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        zgf zgfVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            xff xffVarA = zgf.a(zgfVar);
            this.X = 1;
            obj = xffVarA.a(zgfVar.a, zgfVar.b, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jueVar;
            }
            wx3.H(obj);
        }
        ahf ahfVar = (ahf) obj;
        String str = ahfVar != null ? ahfVar.d : null;
        if (str == null || str.length() == 0) {
            this.Z.b(new ghf());
            return jueVar;
        }
        if (ahfVar != null) {
            ahf ahfVarA = ahf.a(ahfVar, false, false, 55);
            xff xffVarA2 = zgf.a(zgfVar);
            this.X = 2;
            xffVarA2.getClass();
            if (r1g.h(xffVarA2.a, new wff(xffVarA2, ahfVarA, 1), this) == pu3Var) {
                return pu3Var;
            }
        }
        return jueVar;
    }
}
