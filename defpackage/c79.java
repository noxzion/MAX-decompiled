package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c79 {
    public static final c79 a;
    public static final c79 b;
    public static final /* synthetic */ c79[] c;

    static {
        c79 c79Var = new c79("MOVIE", 0);
        a = c79Var;
        c79 c79Var2 = new c79("STREAM", 1);
        b = c79Var2;
        c = new c79[]{c79Var, c79Var2};
    }

    public static c79 valueOf(String str) {
        return (c79) Enum.valueOf(c79.class, str);
    }

    public static c79[] values() {
        return (c79[]) c.clone();
    }
}
