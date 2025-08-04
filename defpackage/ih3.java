package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ih3 {
    public static final ih3 a;
    public static final ih3 b;
    public static final /* synthetic */ ih3[] c;

    static {
        ih3 ih3Var = new ih3("NEUTRAL", 0);
        a = ih3Var;
        ih3 ih3Var2 = new ih3("NEGATIVE_AND_POSITIVE", 1);
        b = ih3Var2;
        c = new ih3[]{ih3Var, ih3Var2};
    }

    public static ih3 valueOf(String str) {
        return (ih3) Enum.valueOf(ih3.class, str);
    }

    public static ih3[] values() {
        return (ih3[]) c.clone();
    }
}
