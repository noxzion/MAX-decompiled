package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zlf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kmf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlf(kmf kmfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = kmfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zlf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zlf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Long l;
        u12 hffVar;
        Long lValueOf;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            kmf kmfVar = this.Y;
            p86 p86Var = kmfVar.x0;
            long j = kmfVar.b;
            Long l2 = kmfVar.o;
            if (l2 != null) {
                i22 i22Var = (i22) ((aw2) ((bv2) kmfVar.z0.getValue())).m(l2.longValue()).a.getValue();
                Long lValueOf2 = i22Var != null ? Long.valueOf(i22Var.b.a) : null;
                if (lValueOf2 != null && lValueOf2.longValue() == 0) {
                    lValueOf2 = null;
                }
                l = lValueOf2;
            } else {
                l = null;
            }
            String str = this.Y.X;
            this.X = 1;
            obj = p86Var.a(j, l, str, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        f49 f49Var = (f49) obj;
        jue jueVar = jue.a;
        if (f49Var == null) {
            this.Y.w0.a(null, new nk9(us8.j(this.Y.b, "Root url for ", " not found")));
            this.Y.H0.m(null, oia.o);
            return jueVar;
        }
        this.Y.M0 = f49Var.c;
        kmf kmfVar2 = this.Y;
        String str2 = f49Var.b;
        kmfVar2.getClass();
        taf.o(kmfVar2.O0, new mlf(str2));
        this.Y.K0.setValue(f49Var.a);
        kmf kmfVar3 = this.Y;
        long j2 = kmfVar3.b;
        String str3 = f49Var.a;
        bff bffVar = kmfVar3.c;
        if (bffVar == bff.X) {
            hffVar = new hff(5, 2L);
        } else {
            u12 cffVar = gff.c;
            Long l3 = kmfVar3.o;
            if (l3 != null) {
                i22 i22Var2 = (i22) ((aw2) ((bv2) kmfVar3.z0.getValue())).m(l3.longValue()).a.getValue();
                if (i22Var2 != null) {
                    if (i22Var2.F()) {
                        tf3 tf3VarK = i22Var2.k();
                        lValueOf = tf3VarK != null ? Long.valueOf(tf3VarK.n()) : null;
                        if (lValueOf == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        cffVar = new eff(lValueOf.longValue());
                    } else if (i22Var2.J()) {
                        tf3 tf3VarK2 = i22Var2.k();
                        lValueOf = tf3VarK2 != null ? Long.valueOf(tf3VarK2.n()) : null;
                        if (lValueOf == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        cffVar = new fff(lValueOf.longValue());
                    } else {
                        boolean zG = i22Var2.G();
                        o62 o62Var = i22Var2.b;
                        cffVar = zG ? new cff(o62Var.a) : new dff(o62Var.a);
                    }
                }
            }
            hffVar = cffVar;
        }
        jff jffVar = new jff(j2, str3, bffVar, hffVar);
        ((iff) kmfVar3.B0.getValue()).a(1, j2, str3, bffVar, hffVar, null);
        Iterator it = ((List) kmfVar3.G0.o).iterator();
        while (it.hasNext()) {
            ((q57) it.next()).d(jffVar);
        }
        kmfVar3.E0 = jffVar;
        return jueVar;
    }
}
