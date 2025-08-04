package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class li3 {
    public static final li3 a;
    public static final li3 b;
    public static final /* synthetic */ li3[] c;

    static {
        li3 li3Var = new li3("BLOCKED", 0);
        a = li3Var;
        li3 li3Var2 = new li3("REMOVED", 1);
        b = li3Var2;
        c = new li3[]{li3Var, li3Var2};
    }

    public static li3 valueOf(String str) {
        return (li3) Enum.valueOf(li3.class, str);
    }

    public static li3[] values() {
        return (li3[]) c.clone();
    }
}
