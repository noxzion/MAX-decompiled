package defpackage;

/* loaded from: classes2.dex */
public final class d14 {
    public static final d14 f = new d14(false, false, tq7.a, false, null);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final cb5 d;
    public final zb9 e;

    public d14(boolean z, boolean z2, zb9 zb9Var, boolean z3, cb5 cb5Var) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = cb5Var;
        zb9 zb9Var2 = new zb9(zb9Var.d);
        zb9Var2.b(zb9Var);
        this.e = zb9Var2;
    }

    public final String toString() {
        return "DispatchParams(retry=" + this.a + ", skipDebounce=" + this.b + ", allChats=" + this.c + ", serverChats=" + this.e + ", notification=" + this.d + ")";
    }
}
