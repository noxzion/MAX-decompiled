package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ob7 {
    public static final ob7 X;
    public static final /* synthetic */ ob7[] Y;
    public static final ob7 a;
    public static final ob7 b;
    public static final ob7 c;
    public static final ob7 o;

    static {
        ob7 ob7Var = new ob7("DESTROYED", 0);
        a = ob7Var;
        ob7 ob7Var2 = new ob7("INITIALIZED", 1);
        b = ob7Var2;
        ob7 ob7Var3 = new ob7("CREATED", 2);
        c = ob7Var3;
        ob7 ob7Var4 = new ob7("STARTED", 3);
        o = ob7Var4;
        ob7 ob7Var5 = new ob7("RESUMED", 4);
        X = ob7Var5;
        Y = new ob7[]{ob7Var, ob7Var2, ob7Var3, ob7Var4, ob7Var5};
    }

    public static ob7 valueOf(String str) {
        return (ob7) Enum.valueOf(ob7.class, str);
    }

    public static ob7[] values() {
        return (ob7[]) Y.clone();
    }

    public final boolean a(ob7 ob7Var) {
        return compareTo(ob7Var) >= 0;
    }
}
