package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class kda {
    public static final kda a;
    public static final kda b;
    public static final /* synthetic */ kda[] c;

    static {
        kda kdaVar = new kda("ERROR", 0);
        a = kdaVar;
        kda kdaVar2 = new kda("HINT", 1);
        b = kdaVar2;
        c = new kda[]{kdaVar, kdaVar2};
    }

    public static kda valueOf(String str) {
        return (kda) Enum.valueOf(kda.class, str);
    }

    public static kda[] values() {
        return (kda[]) c.clone();
    }
}
