package defpackage;

import android.os.Build;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class mna {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final pna d;
    public final pna e;
    public final pna f;
    public final pna g;
    public final pna h;
    public final pna i;
    public final pna j;

    public mna(t97 t97Var, t97 t97Var2, t97 t97Var3, pae paeVar) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).b());
        pna pnaVar = new pna(qna.k);
        this.d = pnaVar;
        pna pnaVar2 = new pna(qna.f);
        this.e = pnaVar2;
        pna pnaVar3 = new pna(qna.m);
        this.f = pnaVar3;
        pna pnaVar4 = new pna(new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"});
        this.g = pnaVar4;
        pna pnaVar5 = new pna(qna.l);
        this.h = pnaVar5;
        pna pnaVar6 = new pna(qna.h);
        this.i = pnaVar6;
        pna pnaVar7 = new pna(qna.j);
        this.j = pnaVar7;
        int i = Build.VERSION.SDK_INT;
        Continuation continuation = null;
        if (i >= 33) {
            ez3.N(new ck5(pnaVar, new gna(this, null), 5), contextScopeA);
        }
        ez3.N(new ck5(pnaVar2, new hna(this, null), 5), contextScopeA);
        if (i >= 34) {
            ez3.N(new v11(pnaVar3, pnaVar4, new c3(this, continuation, 20), 4), contextScopeA);
        } else {
            ez3.N(new ck5(pnaVar3, new ina(this, null), 5), contextScopeA);
        }
        ez3.N(new ck5(pnaVar5, new jna(this, null), 5), contextScopeA);
        ez3.N(new ck5(pnaVar6, new kna(this, null), 5), contextScopeA);
        ez3.N(new ck5(pnaVar7, new lna(this, null), 5), contextScopeA);
    }

    public static final void a(mna mnaVar, String str, String str2) {
        Integer numD = ((xg9) mnaVar.c.getValue()).d();
        if (numD != null) {
            ht7 ht7Var = new ht7();
            ht7Var.put("pType", str);
            ht7Var.put("screen", numD);
            ht7Var.put("pStatus", str2);
            mnaVar.d("permission_changed_state", ht7Var.b());
        }
    }

    public static final String b(mna mnaVar, nna nnaVar) {
        mnaVar.getClass();
        return nnaVar == nna.a ? "allowed" : "denied";
    }

    public static String c(pna pnaVar) {
        return pnaVar.h() ? "allowed" : "denied";
    }

    public final void d(String str, ht7 ht7Var) {
        a07 a07Var = new a07();
        a07Var.c = "PERMISSION";
        t97 t97Var = this.b;
        a07Var.b = ((lqc) ((f03) t97Var.getValue())).s();
        a07Var.o = str;
        a07Var.a = System.currentTimeMillis();
        a07Var.c(ht7Var);
        a07Var.X = ((i03) ((f03) t97Var.getValue())).D();
        ((bd) this.a.getValue()).j(a07Var.d());
    }
}
