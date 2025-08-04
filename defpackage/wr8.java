package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class wr8 {
    public static final /* synthetic */ pz4 X;
    public static final hk9 b;
    public static final wr8 c;
    public static final /* synthetic */ wr8[] o;
    public final int a;

    static {
        wr8 wr8Var = new wr8("EMOJI", 0, 0);
        c = wr8Var;
        wr8[] wr8VarArr = {wr8Var, new wr8("STICKER", 1, 1)};
        o = wr8VarArr;
        X = new pz4(wr8VarArr);
        b = new hk9(13);
    }

    public wr8(String str, int i, int i2) {
        this.a = i2;
    }

    public static wr8 valueOf(String str) {
        return (wr8) Enum.valueOf(wr8.class, str);
    }

    public static wr8[] values() {
        return (wr8[]) o.clone();
    }
}
