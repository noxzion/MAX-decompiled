package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yfb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ l7c Y;
    public final /* synthetic */ k7c Z;
    public final /* synthetic */ fgb w0;
    public final /* synthetic */ boolean x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yfb(l7c l7cVar, k7c k7cVar, fgb fgbVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = l7cVar;
        this.Z = k7cVar;
        this.w0 = fgbVar;
        this.x0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yfb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yfb(this.Y, this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        String str = null;
        k7c k7cVar = this.Z;
        fgb fgbVar = this.w0;
        l7c l7cVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            if (l7cVar.a == r6b.c) {
                Long lJ = fgbVar.T0.j();
                if (lJ == null) {
                    return jueVar;
                }
                k7cVar.a = lJ.longValue();
                l7cVar.a = r6b.o;
            }
            if (l7cVar.a == r6b.o) {
                h5b h5bVar = fgbVar.T0;
                this.X = 1;
                obj = h5bVar.n(this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
            }
            taf.o(fgbVar.F0, new udb(k7cVar.a, (r6b) l7cVar.a, this.x0, str));
            return jueVar;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wx3.H(obj);
        i22 i22Var = (i22) obj;
        if (i22Var != null) {
            o62 o62Var = i22Var.b;
            n00 n00Var = o62Var == null ? null : o62Var.T;
            if (n00Var != null) {
                str = n00Var.c;
            }
        }
        taf.o(fgbVar.F0, new udb(k7cVar.a, (r6b) l7cVar.a, this.x0, str));
        return jueVar;
    }
}
