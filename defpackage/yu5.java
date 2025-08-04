package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yu5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zu5 Y;
    public final /* synthetic */ jv5 Z;
    public final /* synthetic */ List w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu5(zu5 zu5Var, jv5 jv5Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Y = zu5Var;
        this.Z = jv5Var;
        this.w0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yu5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yu5(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jv5 jv5Var = this.Z;
        zu5 zu5Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            g86 g86Var = (g86) zu5Var.b.getValue();
            this.X = 1;
            obj = g86Var.b(jv5Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        List listI0 = (List) obj;
        boolean zIsEmpty = listI0.isEmpty();
        jue jueVar = jue.a;
        if (zIsEmpty) {
            return jueVar;
        }
        CharSequence charSequence = jv5Var.d;
        if (charSequence != null && !h0e.c0(charSequence)) {
            listI0 = o23.i0(Collections.singletonList(new j1d(new h1d(0L, charSequence.toString(), true, ((m86) zu5Var.c.getValue()).a(null, charSequence)))), listI0);
        }
        Iterator it = this.w0.iterator();
        while (it.hasNext()) {
            g0d g0dVar = new g0d(((Number) it.next()).longValue(), new LinkedList(listI0), 2);
            g0dVar.e = true;
            ((luf) zu5Var.a.getValue()).a(new g1d(g0dVar));
        }
        return jueVar;
    }
}
