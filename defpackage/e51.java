package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class e51 {
    public static final /* synthetic */ e51[] X;
    public static final e51 a;
    public static final e51 b;
    public static final e51 c;
    public static final e51 o;

    static {
        e51 e51Var = new e51("ADD_PARTICIPANT", 0);
        a = e51Var;
        e51 e51Var2 = new e51("RECORD", 1);
        b = e51Var2;
        e51 e51Var3 = new e51("MOVIE_SHARE", 2);
        c = e51Var3;
        e51 e51Var4 = new e51("ASR_RECORD", 3);
        o = e51Var4;
        X = new e51[]{e51Var, e51Var2, e51Var3, e51Var4};
    }

    public static e51 valueOf(String str) {
        return (e51) Enum.valueOf(e51.class, str);
    }

    public static e51[] values() {
        return (e51[]) X.clone();
    }
}
