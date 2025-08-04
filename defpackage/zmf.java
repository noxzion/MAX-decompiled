package defpackage;

import android.security.keystore.UserNotAuthenticatedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zmf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ anf Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zmf(boolean z, anf anfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = z;
        this.Z = anfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zmf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zmf(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            if (this.Y) {
                String str = ((wmf) this.Z.x0.getValue()).a;
                try {
                    taf.o(this.Z.z0, new umf(str, this.Z.o.i(null)));
                } catch (UserNotAuthenticatedException unused) {
                    udd.T(this.Z.X, "Can't prepare crypto object because need auth by biometry", new Object[0]);
                    taf.o(this.Z.z0, new umf(str, null));
                }
                return jueVar;
            }
            xff xffVar = (xff) this.Z.Y.getValue();
            anf anfVar = this.Z;
            long j = anfVar.b;
            long j2 = anfVar.c;
            this.X = 1;
            obj = xffVar.a(j, j2, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                anf anfVar2 = this.Z;
                k77[] k77VarArr = anf.D0;
                anfVar2.q();
                return jueVar;
            }
            wx3.H(obj);
        }
        ahf ahfVar = (ahf) obj;
        ahf ahfVarA = ahfVar != null ? ahf.a(ahfVar, false, false, 7) : null;
        if (ahfVarA == null) {
            anf anfVar3 = this.Z;
            String str2 = anfVar3.X;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.w0, str2, us8.i(anfVar3.c, "Can't update webApp state in db with unchecked state, botId = "), null);
            }
            return jueVar;
        }
        xff xffVar2 = (xff) this.Z.Y.getValue();
        this.X = 2;
        xffVar2.getClass();
        if (r1g.h(xffVar2.a, new wff(xffVar2, ahfVarA, 1), this) == pu3Var) {
            return pu3Var;
        }
        anf anfVar22 = this.Z;
        k77[] k77VarArr2 = anf.D0;
        anfVar22.q();
        return jueVar;
    }
}
