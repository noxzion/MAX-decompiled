package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class qr3 {
    public static final qr3 a;
    public static final qr3 b;
    public static final /* synthetic */ qr3[] c;

    static {
        qr3 qr3Var = new qr3("RELEASE_DETACH", 0);
        a = qr3Var;
        qr3 qr3Var2 = new qr3("RETAIN_DETACH", 1);
        b = qr3Var2;
        c = new qr3[]{qr3Var, qr3Var2};
    }

    public static qr3 valueOf(String str) {
        return (qr3) Enum.valueOf(qr3.class, str);
    }

    public static qr3[] values() {
        return (qr3[]) c.clone();
    }
}
