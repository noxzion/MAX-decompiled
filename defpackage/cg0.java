package defpackage;

import android.database.Cursor;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cg0 extends l5e implements i26 {
    public final /* synthetic */ fg0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg0(fg0 fg0Var, Continuation continuation) {
        super(2, continuation);
        this.X = fg0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cg0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cg0(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dpa dpaVarC = ((oec) ((w94) this.X.c.getValue()).a.getValue()).c();
        dpaVarC.getClass();
        pec pecVarA = pec.a(0, "SELECT COUNT(*) FROM phones");
        aec aecVar = dpaVarC.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            long j = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
            cursorO.close();
            pecVarA.m();
            return Boolean.valueOf(j == 0);
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }
}
