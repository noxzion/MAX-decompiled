package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class jz4 {
    public static final jz4 a;
    public static final jz4 b;
    public static final /* synthetic */ jz4[] c;

    static {
        jz4 jz4Var = new jz4("SUCCESS", 0);
        a = jz4Var;
        jz4 jz4Var2 = new jz4("FAILURE", 1);
        b = jz4Var2;
        c = new jz4[]{jz4Var, jz4Var2};
    }

    public static jz4 valueOf(String str) {
        return (jz4) Enum.valueOf(jz4.class, str);
    }

    public static jz4[] values() {
        return (jz4[]) c.clone();
    }
}
