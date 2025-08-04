package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class vw4 implements zjb {
    public static final vw4 a;
    public static final /* synthetic */ vw4[] b;

    static {
        vw4 vw4Var = new vw4("INSTANCE", 0);
        a = vw4Var;
        b = new vw4[]{vw4Var};
    }

    public static void a(b1e b1eVar) {
        b1eVar.e(a);
        b1eVar.b();
    }

    public static void b(Throwable th, b1e b1eVar) {
        b1eVar.e(a);
        b1eVar.onError(th);
    }

    public static vw4 valueOf(String str) {
        return (vw4) Enum.valueOf(vw4.class, str);
    }

    public static vw4[] values() {
        return (vw4[]) b.clone();
    }

    @Override // defpackage.d1e
    public final void cancel() {
    }

    @Override // defpackage.xgd
    public final void clear() {
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        f1e.d(j);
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

    @Override // java.lang.Enum
    public final String toString() {
        return "EmptySubscription";
    }
}
