package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.exception.ChatNotFoundException;

/* loaded from: classes.dex */
public final class uq2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ kr2 Z;
    public final /* synthetic */ i7c w0;
    public final /* synthetic */ kj3 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq2(Object obj, Continuation continuation, kr2 kr2Var, i7c i7cVar, kj3 kj3Var) {
        super(2, continuation);
        this.Y = obj;
        this.Z = kr2Var;
        this.w0 = i7cVar;
        this.x0 = kj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((uq2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uq2(this.Y, continuation, this.Z, this.w0, this.x0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        boolean z = true;
        if (i == 0) {
            wx3.H(obj);
            pi2 pi2Var = (pi2) this.Y;
            kr2 kr2Var = this.Z;
            i22 i22Var = (i22) ((aw2) ((bv2) kr2Var.x0.getValue())).m(pi2Var.a).a.getValue();
            if (i22Var == null) {
                return null;
            }
            ArrayList arrayListI = i22Var.i();
            if (arrayListI.isEmpty()) {
                return jueVar;
            }
            Iterator it = arrayListI.iterator();
            while (it.hasNext()) {
                if (this.x0.a.d(((tf3) it.next()).n())) {
                    bv2 bv2Var = (bv2) kr2Var.x0.getValue();
                    this.X = 1;
                    t52 t52VarL = ((aw2) bv2Var).l();
                    ConcurrentHashMap concurrentHashMap = t52VarL.f;
                    long j = i22Var.a;
                    i22 i22VarB = (i22) concurrentHashMap.get(Long.valueOf(j));
                    if (i22VarB == null) {
                        i22VarB = t52VarL.B(j);
                    }
                    if (i22VarB != null) {
                        if (t52VarL.z(j) == null) {
                            ((r4a) ((g15) t52VarL.o.get())).c(new ChatNotFoundException(us8.i(j, "chat is null for #")), true);
                        } else {
                            p72 p72Var = (p72) t52VarL.x.get();
                            i22 i22VarA = p72Var.a(i22VarB.a, ((j2b) ((g2b) p72Var.c.getValue())).a.s(), i22VarB.b, i22VarB.c, i22VarB.o, i22VarB.X);
                            i22VarA.l0((di3) t52VarL.r.get());
                            t52VarL.f0(null, new a52(t52VarL, j, i22VarA, z));
                        }
                    }
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                }
            }
            return jueVar;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wx3.H(obj);
        this.w0.a = true;
        return jueVar;
    }
}
