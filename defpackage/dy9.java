package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class dy9 {
    public static final dy9 a;
    public static final dy9 b;
    public static final /* synthetic */ dy9[] c;

    static {
        dy9 dy9Var = new dy9("ACCEPT", 0);
        a = dy9Var;
        dy9 dy9Var2 = new dy9("DECLINE", 1);
        b = dy9Var2;
        c = new dy9[]{dy9Var, dy9Var2};
    }

    public static dy9 valueOf(String str) {
        return (dy9) Enum.valueOf(dy9.class, str);
    }

    public static dy9[] values() {
        return (dy9[]) c.clone();
    }
}
