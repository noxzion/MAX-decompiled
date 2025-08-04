package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nd1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ td1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd1(td1 td1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = td1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        nd1 nd1Var = (nd1) n((k11) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        nd1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nd1 nd1Var = new nd1(this.Y, continuation);
        nd1Var.X = obj;
        return nd1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        be1 be1Var;
        CharSequence charSequence;
        wx3.H(obj);
        k11 k11Var = (k11) this.X;
        grd grdVar = this.Y.B0;
        do {
            value = grdVar.getValue();
            be1Var = (be1) value;
            charSequence = k11Var.b;
            if (charSequence == null) {
                charSequence = "";
            }
        } while (!grdVar.b(value, be1.a(be1Var, null, null, null, false, charSequence, false, 47)));
        return jue.a;
    }
}
