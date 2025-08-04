package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class zp8 {
    public static final zp8 a;
    public static final zp8 b;
    public static final zp8 c;
    public static final /* synthetic */ zp8[] o;

    static {
        zp8 zp8Var = new zp8("DISABLED", 0);
        a = zp8Var;
        zp8 zp8Var2 = new zp8("EXPANDED", 1);
        b = zp8Var2;
        zp8 zp8Var3 = new zp8("COLLAPSED", 2);
        c = zp8Var3;
        o = new zp8[]{zp8Var, zp8Var2, zp8Var3};
    }

    public static zp8 valueOf(String str) {
        return (zp8) Enum.valueOf(zp8.class, str);
    }

    public static zp8[] values() {
        return (zp8[]) o.clone();
    }
}
