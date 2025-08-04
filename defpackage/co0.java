package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class co0 {
    public static final co0 a;
    public static final /* synthetic */ co0[] b;

    /* JADX INFO: Fake field, exist only in values array */
    co0 EF0;

    static {
        co0 co0Var = new co0("CLEAR", 0);
        co0 co0Var2 = new co0("SRC", 1);
        co0 co0Var3 = new co0("DST", 2);
        co0 co0Var4 = new co0("SRC_OVER", 3);
        co0 co0Var5 = new co0("DST_OVER", 4);
        co0 co0Var6 = new co0("SRC_IN", 5);
        co0 co0Var7 = new co0("DST_IN", 6);
        co0 co0Var8 = new co0("SRC_OUT", 7);
        co0 co0Var9 = new co0("DST_OUT", 8);
        co0 co0Var10 = new co0("SRC_ATOP", 9);
        a = co0Var10;
        b = new co0[]{co0Var, co0Var2, co0Var3, co0Var4, co0Var5, co0Var6, co0Var7, co0Var8, co0Var9, co0Var10, new co0("DST_ATOP", 10), new co0("XOR", 11), new co0("PLUS", 12), new co0("MODULATE", 13), new co0("SCREEN", 14), new co0("OVERLAY", 15), new co0("DARKEN", 16), new co0("LIGHTEN", 17), new co0("COLOR_DODGE", 18), new co0("COLOR_BURN", 19), new co0("HARD_LIGHT", 20), new co0("SOFT_LIGHT", 21), new co0("DIFFERENCE", 22), new co0("EXCLUSION", 23), new co0("MULTIPLY", 24), new co0("HUE", 25), new co0("SATURATION", 26), new co0("COLOR", 27), new co0("LUMINOSITY", 28)};
    }

    public static co0 valueOf(String str) {
        return (co0) Enum.valueOf(co0.class, str);
    }

    public static co0[] values() {
        return (co0[]) b.clone();
    }
}
