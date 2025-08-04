package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class j88 {
    public static final /* synthetic */ j88[] X;
    public static final j88 a;
    public static final j88 b;
    public static final j88 c;
    public static final j88 o;

    static {
        j88 j88Var = new j88("AUDIO", 0);
        a = j88Var;
        j88 j88Var2 = new j88("VIDEO", 1);
        b = j88Var2;
        j88 j88Var3 = new j88("SCREEN_SHARING", 2);
        c = j88Var3;
        j88 j88Var4 = new j88("MOVIE_SHARING", 3);
        o = j88Var4;
        X = new j88[]{j88Var, j88Var2, j88Var3, j88Var4};
    }

    public static j88 valueOf(String str) {
        return (j88) Enum.valueOf(j88.class, str);
    }

    public static j88[] values() {
        return (j88[]) X.clone();
    }
}
