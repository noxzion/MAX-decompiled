package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class zyb {
    public static final /* synthetic */ pz4 X;
    public static final j06 b;
    public static final zyb c;
    public static final /* synthetic */ zyb[] o;
    public final int a;

    static {
        zyb zybVar = new zyb("EMOJI", 0, 0);
        c = zybVar;
        zyb[] zybVarArr = {zybVar, new zyb("STICKER", 1, 1)};
        o = zybVarArr;
        X = new pz4(zybVarArr);
        b = new j06();
    }

    public zyb(String str, int i, int i2) {
        this.a = i2;
    }

    public static zyb valueOf(String str) {
        return (zyb) Enum.valueOf(zyb.class, str);
    }

    public static zyb[] values() {
        return (zyb[]) o.clone();
    }
}
