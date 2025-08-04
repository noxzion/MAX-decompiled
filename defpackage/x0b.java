package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class x0b {
    public static final /* synthetic */ pz4 X;
    public static final x0b a;
    public static final x0b b;
    public static final x0b c;
    public static final /* synthetic */ x0b[] o;

    static {
        x0b x0bVar = new x0b("INVISIBLE", 0);
        a = x0bVar;
        x0b x0bVar2 = new x0b("HALF_SCREEN", 1);
        b = x0bVar2;
        x0b x0bVar3 = new x0b("FULL_SCREEN", 2);
        c = x0bVar3;
        x0b[] x0bVarArr = {x0bVar, x0bVar2, x0bVar3};
        o = x0bVarArr;
        X = new pz4(x0bVarArr);
    }

    public static x0b valueOf(String str) {
        return (x0b) Enum.valueOf(x0b.class, str);
    }

    public static x0b[] values() {
        return (x0b[]) o.clone();
    }
}
