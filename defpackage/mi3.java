package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class mi3 {
    public static final mi3 a;
    public static final mi3 b;
    public static final /* synthetic */ mi3[] c;

    static {
        mi3 mi3Var = new mi3("USER_LIST", 0);
        a = mi3Var;
        mi3 mi3Var2 = new mi3("EXTERNAL", 1);
        b = mi3Var2;
        c = new mi3[]{mi3Var, mi3Var2};
    }

    public static mi3 valueOf(String str) {
        return (mi3) Enum.valueOf(mi3.class, str);
    }

    public static mi3[] values() {
        return (mi3[]) c.clone();
    }
}
