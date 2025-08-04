package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xr4 extends l5e implements i26 {
    public final /* synthetic */ List A0;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ yr4 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;
    public final /* synthetic */ CharSequence y0;
    public final /* synthetic */ boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr4(yr4 yr4Var, long j, long j2, CharSequence charSequence, boolean z, List list, Continuation continuation) {
        super(2, continuation);
        this.Z = yr4Var;
        this.w0 = j;
        this.x0 = j2;
        this.y0 = charSequence;
        this.z0 = z;
        this.A0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xr4) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xr4 xr4Var = new xr4(this.Z, this.w0, this.x0, this.y0, this.z0, this.A0, continuation);
        xr4Var.Y = obj;
        return xr4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.CharSequence] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objA;
        ou3 ou3Var;
        f10 f10VarI;
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        boolean z = true;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            udd.H(ou3Var2.getClass().getName(), "Edit message.", null);
            b29 b29Var = (b29) this.Z.b.getValue();
            long j = this.w0;
            this.Y = ou3Var2;
            this.X = 1;
            objA = b29Var.a(j, this);
            if (objA == pu3Var) {
                return pu3Var;
            }
            ou3Var = ou3Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
            objA = obj;
        }
        vo8 vo8Var = (vo8) objA;
        jue jueVar = jue.a;
        if (vo8Var == null) {
            return jueVar;
        }
        List listB = ((m86) this.Z.a.getValue()).b(this.y0, this.x0);
        CharSequence charSequence = this.y0;
        if (charSequence == null) {
            charSequence = "";
        }
        String string = charSequence.toString();
        this.Z.getClass();
        boolean z2 = false;
        if (vo8Var.A()) {
            f10 f10VarI2 = vo8Var.i();
            String str2 = f10VarI2 != null ? f10VarI2.b : null;
            if (str2 != null && str2.length() != 0 && (f10VarI = vo8Var.i()) != null && (str = f10VarI.b) != null) {
                String strK0 = h0e.k0(h0e.k0(str, "http://"), "https://");
                sg5 sg5VarQ = myc.Q(myc.L(new es(2, listB), new t13(14)), new t13(15));
                boolean z3 = h0e.R(string, strK0, true) || h0e.R(string, str, false);
                rg5 rg5Var = new rg5(sg5VarQ);
                while (true) {
                    if (!rg5Var.hasNext()) {
                        if (z3) {
                            break;
                        }
                    } else {
                        String str3 = (String) rg5Var.next();
                        if (p0e.M(str3, str, true) || p0e.M(str3, strK0, true) || h0e.k0(h0e.k0(str3, "http://"), "https://").equalsIgnoreCase(strK0)) {
                            break;
                        }
                    }
                }
                z = false;
                z2 = z;
            }
        }
        if (this.z0 || z2) {
            String name = ou3Var.getClass().getName();
            List list = this.A0;
            boolean z4 = this.z0;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, name, "Edit message. Attachments scenario, media size:" + (list != null ? new Integer(list.size()) : null) + ", media changed:" + z4, null);
            }
            List list2 = this.A0;
            if (list2 == null) {
                list2 = hw4.a;
            }
            k0d k0dVar = new k0d(vo8Var.b, this.x0, list2);
            k0dVar.m = string;
            k0dVar.n = listB;
            ((luf) this.Z.d.getValue()).a(new l0d(k0dVar));
        } else {
            CharSequence charSequence2 = this.y0;
            if ((charSequence2 != null && charSequence2.length() != 0) || vo8Var.l(j10.c) || vo8Var.l(j10.o)) {
                udd.q(ou3Var.getClass().getName(), "Edit message. Text scenario");
                yr4 yr4Var = this.Z;
                long j2 = this.x0;
                long j3 = this.w0;
                ?? r0 = this.y0;
                String str4 = r0 != 0 ? r0 : "";
                yr4Var.getClass();
                ((luf) yr4Var.d.getValue()).a(new n0d(new m0d(j3, h0e.B0(str4).toString(), listB, j2)));
            }
        }
        return jueVar;
    }
}
