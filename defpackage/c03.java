package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c03 {
    public static final c03 a;
    public static final /* synthetic */ c03[] b;

    /* JADX INFO: Fake field, exist only in values array */
    c03 EF0;

    static {
        c03 c03Var = new c03("UNKNOWN", 0);
        c03 c03Var2 = new c03("ANDROID_FIREBASE", 1);
        a = c03Var2;
        b = new c03[]{c03Var, c03Var2};
    }

    public static c03 valueOf(String str) {
        return (c03) Enum.valueOf(c03.class, str);
    }

    public static c03[] values() {
        return (c03[]) b.clone();
    }
}
