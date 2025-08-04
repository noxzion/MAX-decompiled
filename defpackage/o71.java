package defpackage;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o71 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ p71 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o71(p71 p71Var, Continuation continuation) {
        super(2, continuation);
        this.Y = p71Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o71) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new o71(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        grd grdVar;
        Object value;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            throw new KotlinNothingValueException();
        }
        wx3.H(obj);
        p71 p71Var = this.Y;
        b65 b65Var = ((ep1) p71Var.X).k().j;
        if ((b65Var instanceof v55) || (b65Var instanceof u55) || (b65Var instanceof w55)) {
            do {
                grdVar = p71Var.x0;
                value = grdVar.getValue();
            } while (!grdVar.b(value, new m71(false)));
            return jue.a;
        }
        grd grdVar2 = ((x11) p71Var.o).k;
        bw bwVar = new bw(3, p71Var);
        this.X = 1;
        grdVar2.c(bwVar, this);
        return pu3Var;
    }
}
