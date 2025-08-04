package defpackage;

import android.database.Cursor;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kb7 extends l5e implements i26 {
    public final /* synthetic */ ga0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb7(ga0 ga0Var, Continuation continuation) {
        super(2, continuation);
        this.X = ga0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kb7 kb7Var = (kb7) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kb7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kb7(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        di3 di3Var = (di3) ((t97) this.X.g).getValue();
        do3 do3VarX = ((hz3) ((a04) di3Var.f.get())).d.x();
        do3VarX.getClass();
        pec pecVarA = pec.a(0, "SELECT COUNT(*) FROM contact_title");
        aec aecVar = do3VarX.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int i = cursorO.moveToFirst() ? cursorO.getInt(0) : 0;
            cursorO.close();
            pecVarA.m();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "ContactController", "ContactController contacts.size=" + di3Var.a.size() + " titlesCount=" + i, null);
            }
            if (i < di3Var.a.size()) {
                try {
                    ((hz3) ((a04) di3Var.f.get())).a();
                    di3Var.a.forEach(new h03(1, di3Var));
                    ((hz3) ((a04) di3Var.f.get())).c();
                } finally {
                    ((hz3) ((a04) di3Var.f.get())).b();
                }
            }
            return jue.a;
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }
}
