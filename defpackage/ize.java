package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ize {
    public static final /* synthetic */ ize[] X;
    public static final ize a;
    public static final ize b;
    public static final ize c;
    public static final ize o;

    static {
        ize izeVar = new ize("MORE", 0);
        a = izeVar;
        ize izeVar2 = new ize("ROTATION", 1);
        b = izeVar2;
        ize izeVar3 = new ize("PIN", 2);
        c = izeVar3;
        ize izeVar4 = new ize("NONE", 3);
        o = izeVar4;
        X = new ize[]{izeVar, izeVar2, izeVar3, izeVar4};
    }

    public static ize valueOf(String str) {
        return (ize) Enum.valueOf(ize.class, str);
    }

    public static ize[] values() {
        return (ize[]) X.clone();
    }
}
