package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ft2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fu2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft2(fu2 fu2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = fu2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ft2 ft2Var = (ft2) n((ne7) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ft2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ft2 ft2Var = new ft2(this.Y, continuation);
        ft2Var.X = obj;
        return ft2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ne7 ne7Var = (ne7) this.X;
        String name = this.Y.getClass().getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "get result for link " + ne7Var, null);
        }
        if (ne7Var instanceof yd7) {
            taf.o(this.Y.Q0, new vz6(new k34(((yd7) ne7Var).a)));
        } else if (ne7Var instanceof be7) {
            taf.o(this.Y.Q0, new efa(((be7) ne7Var).a));
        } else if (ne7Var instanceof fe7) {
            taf.o(this.Y.Q0, zu2.c.a2(((fe7) ne7Var).a));
        } else if (ne7Var instanceof wd7) {
            l05 l05Var = this.Y.Q0;
            zu2 zu2Var = zu2.c;
            wd7 wd7Var = (wd7) ne7Var;
            long j = wd7Var.a;
            String str = wd7Var.o;
            String str2 = wd7Var.b;
            boolean z = wd7Var.c;
            zu2Var.getClass();
            String str3 = ":join?id=" + j + "&link=" + str + "&channel=" + z;
            if (str2 != null) {
                str3 = ((Object) str3) + "&title=" + str2;
            }
            rf0.j(str3, l05Var);
        } else if (!(ne7Var instanceof ge7)) {
            if (ne7Var instanceof he7) {
                taf.o(this.Y.Q0, zu2.c.a2(((he7) ne7Var).a));
            } else if (ne7Var instanceof je7) {
                fu2 fu2Var = this.Y;
                fu2Var.o.j(((je7) ne7Var).a, true, false, false, new x2(fu2Var, 24, ne7Var));
            } else if (hhd.f(ne7Var, zd7.a)) {
                taf.o(this.Y.R0, new med(new hge(cic.w2)));
            } else if (ne7Var instanceof ke7) {
                l05 l05Var2 = this.Y.Q0;
                zu2 zu2Var2 = zu2.c;
                long j2 = ((ke7) ne7Var).a;
                zu2Var2.getClass();
                rf0.j(":stickers/set?set_id=" + j2, l05Var2);
            }
        }
        return jue.a;
    }
}
