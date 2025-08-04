package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b81 extends l5e implements m26 {
    public final /* synthetic */ int X;
    public /* synthetic */ boolean Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ Object w0;
    public final /* synthetic */ taf x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b81(taf tafVar, Continuation continuation, int i) {
        super(4, continuation);
        this.X = i;
        this.x0 = tafVar;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.X) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                b81 b81Var = new b81((d81) this.x0, (Continuation) obj4, 0);
                b81Var.Z = (k11) obj;
                b81Var.w0 = (zw3) obj2;
                b81Var.Y = zBooleanValue;
                jue jueVar = jue.a;
                b81Var.o(jueVar);
                return jueVar;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                b81 b81Var2 = new b81((ml1) this.x0, (Continuation) obj4, 1);
                b81Var2.Y = zBooleanValue2;
                b81Var2.Z = (eoc) obj2;
                b81Var2.w0 = (bka) obj3;
                return b81Var2.o(jue.a);
            default:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                b81 b81Var3 = new b81((zz8) this.x0, (Continuation) obj4, 2);
                b81Var3.Y = zBooleanValue3;
                b81Var3.Z = (i22) obj2;
                b81Var3.w0 = (ktd) obj3;
                return b81Var3.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        y71 y71Var;
        SpannableString spannableString;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                k11 k11Var = (k11) this.Z;
                zw3 zw3Var = (zw3) this.w0;
                boolean z = this.Y;
                d81 d81Var = (d81) this.x0;
                grd grdVar = d81Var.X;
                do {
                    value = grdVar.getValue();
                    x71 x71Var = (x71) value;
                    ete eteVar = zw3Var.a;
                    boolean z2 = eteVar != null && eteVar.P();
                    b65 b65Var = zw3Var.j;
                    boolean z3 = zw3Var.f;
                    if (z3 && (b65Var instanceof z55)) {
                        y71Var = y71.c;
                    } else {
                        y71Var = x71Var.b;
                        y71 y71Var2 = y71.b;
                        if (y71Var != y71Var2) {
                            y71Var = !z3 ? y71.a : y71Var2;
                        }
                    }
                    CharSequence charSequenceG = k11Var.b;
                    if (charSequenceG == null) {
                        charSequenceG = "";
                    }
                    boolean z4 = z && (b65Var instanceof y55);
                    boolean z5 = b65Var instanceof z55;
                    xk1 xk1Var = d81Var.o;
                    xk1Var.getClass();
                    boolean z6 = b65Var instanceof a65;
                    Context context = xk1Var.a;
                    if (z6) {
                        charSequenceG = context.getString(r1a.f0);
                    } else if (z5 && z3) {
                        charSequenceG = hr1.g(context.getString(ftb.call_screen_connection_restoring), "...");
                    }
                    spannableString = null;
                    if (!h0e.c0(charSequenceG)) {
                        boolean z7 = zw3Var.g;
                        Drawable drawableC = kjd.C((!z3 && z7 && z2) ? n1a.Q : (z3 || !z7) ? z2 ? n1a.B0 : (z5 || !z4) ? n1a.y : cnb.ic_connection_fill_16 : n1a.P, z4 ? -3259817 : -855638017, context);
                        float f = 16;
                        drawableC.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        SpannableString spannableString2 = new SpannableString("   " + ((Object) charSequenceG) + " ");
                        spannableString2.setSpan(new bi5(drawableC, (vh5) null, 6), 0, 1, 17);
                        spannableString = spannableString2;
                    }
                    x71Var.getClass();
                } while (!grdVar.b(value, new x71(spannableString, y71Var)));
                return jue.a;
            case 1:
                wx3.H(obj);
                boolean z8 = this.Y;
                eoc eocVar = (eoc) this.Z;
                bka bkaVar = (bka) this.w0;
                if (!z8) {
                    return null;
                }
                int iOrdinal = eocVar.a.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (eocVar.c) {
                    return null;
                }
                qja qjaVarD = ((ml1) this.x0).c.d();
                aoc aocVar = eocVar.b;
                if (hhd.f(aocVar != null ? aocVar.c : null, qjaVarD.a.getId())) {
                    return null;
                }
                qja qjaVar = (qja) bkaVar.c.get(aocVar != null ? aocVar.c : null);
                String name = qjaVar != null ? qjaVar.b.getName() : null;
                if (name == null || h0e.c0(name)) {
                    return null;
                }
                return new gme(new jge(r1a.C1, cs.g0(new Object[]{name})), new hge(qjaVarD.a.m() ? r1a.A1 : r1a.B1));
            default:
                wx3.H(obj);
                boolean z9 = this.Y;
                i22 i22Var = (i22) this.Z;
                ktd ktdVar = (ktd) this.w0;
                ej0 ej0Var = ej0.a;
                fj0 fj0Var = fj0.c;
                if (z9) {
                    if (i22Var.b.f(((lqc) ((zz8) this.x0).D0).s())) {
                        return new tw4(i22Var.f(fj0Var, ej0Var), new hge(c7a.r0), new hge(c7a.q0));
                    }
                }
                if (z9 && i22Var.T() && !i22Var.b.J.b(64)) {
                    String strF = i22Var.f(fj0Var, ej0Var);
                    tf3 tf3VarK = i22Var.k();
                    return new rw4(strF, tf3VarK != null ? tf3VarK.m() : null, i22Var.e(), new hge(c7a.d), new hge(c7a.c));
                }
                if (z9 && i22Var.F() && !i22Var.b.J.b(64)) {
                    String strF2 = i22Var.f(fj0Var, ej0Var);
                    tf3 tf3VarK2 = i22Var.k();
                    return new rw4(strF2, tf3VarK2 != null ? tf3VarK2.m() : null, i22Var.e(), new hge(c7a.b), new hge(c7a.a));
                }
                if (!z9 || !i22Var.J() || i22Var.F() || i22Var.E()) {
                    return null;
                }
                return new sw4(ktdVar);
        }
    }
}
