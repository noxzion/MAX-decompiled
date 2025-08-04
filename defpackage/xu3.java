package defpackage;

import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xu3 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ aec w0;
    public final /* synthetic */ rj5 x0;
    public final /* synthetic */ String[] y0;
    public final /* synthetic */ Callable z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu3(boolean z, aec aecVar, rj5 rj5Var, String[] strArr, Callable callable, Continuation continuation) {
        super(2, continuation);
        this.Z = z;
        this.w0 = aecVar;
        this.x0 = rj5Var;
        this.y0 = strArr;
        this.z0 = callable;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xu3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xu3 xu3Var = new xu3(this.Z, this.w0, this.x0, this.y0, this.z0, continuation);
        xu3Var.Y = obj;
        return xu3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        hu3 hu3VarM;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            us0 us0VarA = xs7.a(-1, 0, 6);
            wu3 wu3Var = new wu3(this.y0, us0VarA, 0);
            us0VarA.n(jueVar);
            ype ypeVar = (ype) ou3Var.getCoroutineContext().get(ype.c);
            if (ypeVar == null || (hu3VarM = ypeVar.a) == null) {
                boolean z = this.Z;
                aec aecVar = this.w0;
                hu3VarM = z ? h2g.m(aecVar) : h2g.l(aecVar);
            }
            us0 us0VarA2 = xs7.a(0, 0, 7);
            xs7.E(ou3Var, hu3VarM, null, new vu3(this.w0, wu3Var, us0VarA, this.z0, us0VarA2, null), 2);
            this.X = 1;
            Object objW = a24.w(this.x0, us0VarA2, true, this);
            if (objW != pu3Var) {
                objW = jueVar;
            }
            if (objW == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
