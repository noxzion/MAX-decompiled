package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w5e extends l5e implements i26 {
    public tc9 X;
    public h6e Y;
    public fwe Z;
    public int w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ h6e y0;
    public final /* synthetic */ fwe z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5e(h6e h6eVar, fwe fweVar, Continuation continuation) {
        super(2, continuation);
        this.y0 = h6eVar;
        this.z0 = fweVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w5e) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        w5e w5eVar = new w5e(this.y0, this.z0, continuation);
        w5eVar.x0 = obj;
        return w5eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        d5b d5bVar;
        tc9 tc9Var;
        fwe fweVar;
        h6e h6eVar;
        Continuation continuation;
        pu3 pu3Var = pu3.a;
        int i = this.w0;
        try {
            if (i == 0) {
                wx3.H(obj);
                d5bVar = (d5b) this.x0;
                h6e h6eVar2 = this.y0;
                tc9Var = h6eVar2.h;
                this.x0 = d5bVar;
                this.X = tc9Var;
                this.Y = h6eVar2;
                fweVar = this.z0;
                this.Z = fweVar;
                this.w0 = 1;
                if (tc9Var.d(this) == pu3Var) {
                    return pu3Var;
                }
                h6eVar = h6eVar2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                    return jue.a;
                }
                fweVar = this.Z;
                h6eVar = this.Y;
                tc9Var = this.X;
                d5bVar = (d5b) this.x0;
                wx3.H(obj);
            }
            pj5 pj5Var = (pj5) h6eVar.i.f(fweVar);
            if (pj5Var == null) {
                gl5 gl5Var = new gl5(new bc(new bc(ez3.H(new djc(new t5e(h6eVar, fweVar, null)), new u5e(h6eVar, null)), 18, new v5e(h6eVar, null, 0)), 17, new zl5(h6eVar, fweVar, continuation, 9)), new ox2(h6eVar, fweVar, (Continuation) null));
                h6eVar.i.k(fweVar, gl5Var);
                pj5Var = gl5Var;
            }
            tc9Var.e(null);
            hr2 hr2Var = new hr2(1, d5bVar);
            this.x0 = null;
            this.X = null;
            this.Y = null;
            this.Z = null;
            this.w0 = 2;
            if (pj5Var.c(hr2Var, this) == pu3Var) {
                return pu3Var;
            }
            return jue.a;
        } catch (Throwable th) {
            tc9Var.e(null);
            throw th;
        }
        continuation = null;
    }
}
