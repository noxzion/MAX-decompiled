package defpackage;

import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class lce {
    public static final /* synthetic */ int b = 0;
    public final t97 a;

    public lce(t97 t97Var) {
        this.a = t97Var;
    }

    public static boolean a(int i) {
        return i == 2 || i == 3;
    }

    public static boolean c(Throwable th) {
        return (th instanceof TamErrorException) && iu7.F(((TamErrorException) th).a.b);
    }

    public static boolean d(Throwable th) {
        return (th instanceof TamErrorException) && "io.exception".equals(((TamErrorException) th).a.b);
    }

    public final qv9 b() {
        jk0 jk0Var = ((h3d) ((f3d) this.a.getValue())).e;
        kce kceVar = new kce(1);
        jk0Var.getClass();
        return new ps9(jk0Var, kceVar, 1).s(1L);
    }
}
