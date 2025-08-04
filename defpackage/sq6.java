package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class sq6 {
    public static final sq6 X;
    public static final sq6 Y;
    public static final /* synthetic */ sq6[] Z;
    public static final sq6 a;
    public static final sq6 b;
    public static final sq6 c;
    public static final sq6 o;

    /* JADX INFO: Fake field, exist only in values array */
    sq6 EF0;

    static {
        sq6 sq6Var = new sq6("UNKNOWN", 0);
        sq6 sq6Var2 = new sq6("REQUESTED", 1);
        a = sq6Var2;
        sq6 sq6Var3 = new sq6("INTERMEDIATE_AVAILABLE", 2);
        b = sq6Var3;
        sq6 sq6Var4 = new sq6("SUCCESS", 3);
        c = sq6Var4;
        sq6 sq6Var5 = new sq6("ERROR", 4);
        o = sq6Var5;
        sq6 sq6Var6 = new sq6("EMPTY_EVENT", 5);
        X = sq6Var6;
        sq6 sq6Var7 = new sq6("RELEASED", 6);
        Y = sq6Var7;
        Z = new sq6[]{sq6Var, sq6Var2, sq6Var3, sq6Var4, sq6Var5, sq6Var6, sq6Var7};
        values();
    }

    public static sq6 valueOf(String str) {
        return (sq6) Enum.valueOf(sq6.class, str);
    }

    public static sq6[] values() {
        return (sq6[]) Z.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i = rq6.$EnumSwitchMapping$0[ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "unknown" : "released" : "error" : "intermediate_available" : "success" : "requested";
    }
}
