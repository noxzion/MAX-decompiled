package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class q72 {
    public static final q72 a;
    public static final q72 b;
    public static final /* synthetic */ q72[] c;

    static {
        q72 q72Var = new q72("ACCEPT_ALL", 0);
        a = q72Var;
        q72 q72Var2 = new q72("FORWARDABLE", 1);
        b = q72Var2;
        c = new q72[]{q72Var, q72Var2};
    }

    public static q72 valueOf(String str) {
        return (q72) Enum.valueOf(q72.class, str);
    }

    public static q72[] values() {
        return (q72[]) c.clone();
    }
}
