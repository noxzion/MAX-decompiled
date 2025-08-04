package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class cw4 implements xjb {
    public static final cw4 a;
    public static final /* synthetic */ cw4[] b;

    static {
        cw4 cw4Var = new cw4("INSTANCE", 0);
        a = cw4Var;
        b = new cw4[]{cw4Var, new cw4("NEVER", 1)};
    }

    public static void a(bw9 bw9Var) {
        bw9Var.d(a);
        bw9Var.b();
    }

    public static void b(Throwable th, bw9 bw9Var) {
        bw9Var.d(a);
        bw9Var.onError(th);
    }

    public static void c(Throwable th, zhd zhdVar) {
        zhdVar.d(a);
        zhdVar.onError(th);
    }

    public static cw4 valueOf(String str) {
        return (cw4) Enum.valueOf(cw4.class, str);
    }

    public static cw4[] values() {
        return (cw4[]) b.clone();
    }

    @Override // defpackage.xgd
    public final void clear() {
    }

    @Override // defpackage.xi4
    public final void f() {
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this == a;
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.xgd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.xgd
    public final Object poll() {
        return null;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        return 2;
    }
}
