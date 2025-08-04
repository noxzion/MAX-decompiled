package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ii1 extends l5e implements o26 {
    public /* synthetic */ Long X;
    public /* synthetic */ u81 Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ CharSequence w0;
    public final /* synthetic */ aj1 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii1(aj1 aj1Var, Continuation continuation) {
        super(5, continuation);
        this.x0 = aj1Var;
    }

    @Override // defpackage.o26
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ii1 ii1Var = new ii1(this.x0, (Continuation) obj5);
        ii1Var.X = (Long) obj;
        ii1Var.Y = (u81) obj2;
        ii1Var.Z = zBooleanValue;
        ii1Var.w0 = (CharSequence) obj4;
        jue jueVar = jue.a;
        ii1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        CharSequence charSequenceE;
        yk1 yk1Var;
        e07 mmeVar;
        wx3.H(obj);
        Long l = this.X;
        u81 u81Var = this.Y;
        boolean z = this.Z;
        CharSequence charSequence = this.w0;
        aj1 aj1Var = this.x0;
        grd grdVar = aj1Var.N0;
        do {
            value = grdVar.getValue();
            yk1 yk1Var2 = (yk1) value;
            y11 y11Var = u81Var.f;
            CharSequence string = null;
            CharSequence charSequence2 = y11Var != null ? y11Var.b : null;
            boolean zU = aj1Var.u();
            boolean z2 = u81Var.d;
            b65 b65Var = u81Var.e;
            boolean z3 = u81Var.m;
            boolean z4 = u81Var.g;
            xk1 xk1Var = aj1Var.Y;
            if (zU) {
                xk1Var.getClass();
                String strD = xk1.d(l);
                String strE = xk1Var.e(z4, z2, z3, b65Var);
                if (strE != null) {
                    mmeVar = new nme(strE);
                } else {
                    if (z4 && (b65Var instanceof a65)) {
                        string = xk1Var.a.getString(r1a.f0);
                    } else if (z4) {
                        if (strD == null || strD.length() == 0) {
                            string = charSequence;
                        } else {
                            string = ((Object) strD) + " · " + ((Object) charSequence);
                        }
                    } else if (strD != null && strD.length() != 0) {
                        string = strD;
                    }
                    mmeVar = new mme(string);
                }
                charSequenceE = mmeVar.w();
            } else {
                charSequenceE = xk1Var.e(z4, z2, z3, b65Var);
            }
            if (charSequenceE == null) {
                xk1Var.getClass();
                charSequenceE = xk1.d(l);
            }
            if (b65Var instanceof x55) {
                i = z4 ? 1 : yk1Var2.a;
                yk1Var2.getClass();
                yk1Var = new yk1(i, charSequence2, charSequenceE);
            } else {
                if (!z4 && (!z || !z3)) {
                    i = 2;
                }
                yk1Var2.getClass();
                yk1Var = new yk1(i, charSequence2, charSequenceE);
            }
            al1 al1Var = (al1) aj1Var.T0.getValue();
            al1Var.b = yk1Var;
            Iterator it = al1Var.a.iterator();
            while (it.hasNext()) {
                ((zk1) it.next()).x(yk1Var);
            }
        } while (!grdVar.b(value, yk1Var));
        return jue.a;
    }
}
