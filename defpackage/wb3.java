package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class wb3 {
    public static final wb3 a;
    public static final wb3 b;
    public static final wb3 c;
    public static final /* synthetic */ wb3[] o;

    static {
        wb3 wb3Var = new wb3("DEFAULT", 0);
        a = wb3Var;
        wb3 wb3Var2 = new wb3("SUCCESS", 1);
        b = wb3Var2;
        wb3 wb3Var3 = new wb3("ERROR", 2);
        c = wb3Var3;
        o = new wb3[]{wb3Var, wb3Var2, wb3Var3};
    }

    public static wb3 valueOf(String str) {
        return (wb3) Enum.valueOf(wb3.class, str);
    }

    public static wb3[] values() {
        return (wb3[]) o.clone();
    }
}
