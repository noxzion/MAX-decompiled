package defpackage;

import android.text.SpannableStringBuilder;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ib1 extends l5e implements i26 {
    public jb1 X;
    public int Y;
    public final /* synthetic */ jb1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib1(jb1 jb1Var, Continuation continuation) {
        super(2, continuation);
        this.Z = jb1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ib1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ib1(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        jb1 jb1Var;
        Object value;
        SpannableStringBuilder spannableStringBuilder;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            jb1 jb1Var2 = this.Z;
            nxc nxcVar = jb1Var2.o;
            this.X = jb1Var2;
            this.Y = 1;
            Object objU = xs7.U(((n3a) ((pae) ((t97) nxcVar.o).getValue())).b(), new tp1(nxcVar, null), this);
            if (objU == pu3Var) {
                return pu3Var;
            }
            jb1Var = jb1Var2;
            obj = objU;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jb1Var = this.X;
            wx3.H(obj);
        }
        jb1Var.Y = (Long) obj;
        jb1 jb1Var3 = this.Z;
        grd grdVar = jb1Var3.Z;
        do {
            value = grdVar.getValue();
            nu7 nu7Var = jb1Var3.c;
            nu7Var.getClass();
            spannableStringBuilder = new SpannableStringBuilder(" ");
            spannableStringBuilder.setSpan(new bi5((oj7) ((t97) nu7Var.b).getValue(), (vh5) null, 6), 0, 1, 17);
        } while (!grdVar.b(value, za1.a((za1) value, null, null, new wa1(new lge(spannableStringBuilder)), null, false, 499)));
        return jue.a;
    }
}
