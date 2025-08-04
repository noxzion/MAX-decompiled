package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pwd extends l5e implements i26 {
    public gvd X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ String w0;
    public final /* synthetic */ qwd x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pwd(String str, qwd qwdVar, Continuation continuation) {
        super(2, continuation);
        this.w0 = str;
        this.x0 = qwdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pwd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pwd pwdVar = new pwd(this.w0, this.x0, continuation);
        pwdVar.Z = obj;
        return pwdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        ou3 ou3Var2;
        gvd gvdVar;
        String name;
        fn6 fn6Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var3 = (ou3) this.Z;
            String str = this.w0;
            if (str == null || str.length() == 0) {
                qwd qwdVar = this.x0;
                k77[] k77VarArr = qwd.j;
                qwdVar.d.setValue(qwd.k);
                qwdVar.g.set(new mwd((String) null, 3));
                return jueVar;
            }
            this.x0.g.updateAndGet(new awd(this.w0, 1));
            kvd kvdVar = (kvd) this.x0.b.getValue();
            String str2 = this.w0;
            this.Z = ou3Var3;
            this.Y = 1;
            Object objD = kvd.d(kvdVar, str2, 0L, this, 6);
            if (objD == pu3Var) {
                return pu3Var;
            }
            ou3Var = ou3Var3;
            obj = objD;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gvdVar = this.X;
                ou3Var2 = (ou3) this.Z;
                wx3.H(obj);
                List list = (List) obj;
                this.x0.g.updateAndGet(new iwd(gvdVar, 2));
                name = ou3Var2.getClass().getName();
                fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, name, "Stickers sets search. finish, size:" + gvdVar.a.size() + "|marker:" + gvdVar.b, null);
                }
                this.x0.d.m(null, new nwd(2, false, list));
                return jueVar;
            }
            ou3Var = (ou3) this.Z;
            wx3.H(obj);
        }
        gvd gvdVar2 = (gvd) obj;
        phd phdVarC = ((lud) this.x0.a.getValue()).c(gvdVar2.a);
        this.Z = ou3Var;
        this.X = gvdVar2;
        this.Y = 2;
        Object objD2 = e07.d(phdVarC, this);
        if (objD2 == pu3Var) {
            return pu3Var;
        }
        ou3Var2 = ou3Var;
        gvdVar = gvdVar2;
        obj = objD2;
        List list2 = (List) obj;
        this.x0.g.updateAndGet(new iwd(gvdVar, 2));
        name = ou3Var2.getClass().getName();
        fn6Var = udd.e;
        if (fn6Var != null) {
            fn6Var.d(tn7.X, name, "Stickers sets search. finish, size:" + gvdVar.a.size() + "|marker:" + gvdVar.b, null);
        }
        this.x0.d.m(null, new nwd(2, false, list2));
        return jueVar;
    }
}
