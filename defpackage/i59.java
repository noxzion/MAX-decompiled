package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class i59 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ bs Z;
    public final /* synthetic */ int w0 = 100;
    public final /* synthetic */ r59 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i59(bs bsVar, r59 r59Var, Continuation continuation) {
        super(2, continuation);
        this.Z = bsVar;
        this.x0 = r59Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((i59) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        i59 i59Var = new i59(this.Z, this.x0, continuation);
        i59Var.Y = obj;
        return i59Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        long[] jArr;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
            if (i != 0) {
                if (i == 1) {
                    jArr = (long[]) this.Y;
                    wx3.H(obj);
                    return Collections.singletonList(new wia(jArr, obj));
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return (List) obj;
            }
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            bs bsVar = this.Z;
            int i2 = bsVar.c;
            r59 r59Var = this.x0;
            int i3 = this.w0;
            if (i2 <= i3) {
                long[] jArrT0 = o23.t0(bsVar);
                this.Y = jArrT0;
                this.X = 1;
                r59Var.getClass();
                Object objF = n1g.f(new q59(r59Var, null, jArrT0), this);
                if (objF == pu3Var) {
                    return pu3Var;
                }
                obj = objF;
                jArr = jArrT0;
                return Collections.singletonList(new wia(jArr, obj));
            }
            ArrayList arrayListX0 = o23.x0(bsVar, i3, i3);
            ContextScope contextScopeA = n1g.a(this.b);
            ArrayList arrayList = new ArrayList(q23.H(arrayListX0, 10));
            Iterator it = arrayListX0.iterator();
            while (it.hasNext()) {
                arrayList.add(xs7.d(contextScopeA, null, new h59(it.next(), null, ou3Var, r59Var), 3));
            }
            this.X = 2;
            obj = lp.c(arrayList, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            return (List) obj;
        } catch (Throwable th) {
            udd.s("MissedContactsController", "fail", th);
            return null;
        }
    }
}
