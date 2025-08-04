package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p7a {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public p7a(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public final void a(long j) {
        m14 m14VarB = b();
        m14VarB.getClass();
        String str = m14.k;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.i(j, "cancelServerChatId "), null);
        }
        m14VarB.c(new f14(j, m14VarB, (Continuation) null));
    }

    public final m14 b() {
        return (m14) this.d.getValue();
    }

    public final void c() {
        m14 m14VarB = b();
        m14VarB.getClass();
        String str = m14.k;
        fn6 fn6Var = udd.e;
        Continuation continuation = null;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "notifyAllChats", null);
        }
        m14VarB.c(new e14(m14VarB, continuation, 3));
        h();
    }

    public final void d(long j) {
        m14 m14VarB = b();
        m14VarB.getClass();
        String str = m14.k;
        fn6 fn6Var = udd.e;
        Continuation continuation = null;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.i(j, "notify #"), null);
        }
        m14VarB.c(new e14(m14VarB, continuation, 1));
        h();
    }

    public final void e(zb9 zb9Var) {
        m14 m14VarB = b();
        m14VarB.getClass();
        if (!zb9Var.i()) {
            String str = m14.k;
            fn6 fn6Var = udd.e;
            Continuation continuation = null;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, "notifyLocalChats", null);
            }
            m14VarB.c(new e14(m14VarB, continuation, 2));
        }
        h();
    }

    public final void f(long j) {
        m14 m14VarB = b();
        m14VarB.getClass();
        String str = m14.k;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.i(j, "notifyServerChatIds #"), null);
        }
        m14VarB.c(new f14(m14VarB, j, (Continuation) null));
        h();
    }

    public final void g(zb9 zb9Var) {
        m14 m14VarB = b();
        m14VarB.getClass();
        String str = m14.k;
        fn6 fn6Var = udd.e;
        Continuation continuation = null;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "notifyServerChatIds ".concat(zb9.k(zb9Var, null, null, 31)), null);
        }
        if (!zb9Var.i()) {
            m14VarB.c(new k14(m14VarB, zb9Var, continuation, 0));
        }
        h();
    }

    public final void h() {
        ((ydd) this.c.getValue()).d();
    }
}
