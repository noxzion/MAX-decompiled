package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class t98 {
    public static final /* synthetic */ t98[] X;
    public static final t98 a;
    public static final t98 b;
    public static final t98 c;
    public static final t98 o;

    static {
        t98 t98Var = new t98("GIF", 0);
        a = t98Var;
        t98 t98Var2 = new t98("STICKER", 1);
        b = t98Var2;
        t98 t98Var3 = new t98("VIDEO", 2);
        c = t98Var3;
        t98 t98Var4 = new t98("PIP", 3);
        o = t98Var4;
        X = new t98[]{t98Var, t98Var2, t98Var3, t98Var4};
    }

    public static t98 valueOf(String str) {
        return (t98) Enum.valueOf(t98.class, str);
    }

    public static t98[] values() {
        return (t98[]) X.clone();
    }
}
