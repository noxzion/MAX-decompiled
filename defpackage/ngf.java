package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ngf extends l5e implements i26 {
    public boolean X;
    public int Y;
    public final /* synthetic */ zgf Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngf(zgf zgfVar, Continuation continuation) {
        super(2, continuation);
        this.Z = zgfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ngf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ngf(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            zgf zgfVar = this.Z;
            boolean zF = zgfVar.f();
            xff xffVarA = zgf.a(zgfVar);
            long j = zgfVar.a;
            long j2 = zgfVar.b;
            this.X = zF;
            this.Y = 1;
            obj = xffVarA.a(j, j2, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            z = zF;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.X;
            wx3.H(obj);
        }
        ahf ahfVar = (ahf) obj;
        boolean z2 = ahfVar != null && ahfVar.e;
        boolean z3 = ahfVar != null && ahfVar.f;
        String str = ahfVar != null ? ahfVar.d : null;
        return new jm0(z, z2, z3, !(str == null || str.length() == 0));
    }
}
