package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d2c {
    public static final d2c X;
    public static final /* synthetic */ d2c[] Y;
    public static final /* synthetic */ pz4 Z;
    public static final bqc b;
    public static final d2c c;
    public static final d2c o;
    public final String a;

    static {
        d2c d2cVar = new d2c("UNKNOWN", 0, "UNKNOWN");
        c = d2cVar;
        d2c d2cVar2 = new d2c("EMOJI", 1, "EMOJI");
        o = d2cVar2;
        d2c d2cVar3 = new d2c("ANIMOJI", 2, "ANIMOJI");
        X = d2cVar3;
        d2c[] d2cVarArr = {d2cVar, d2cVar2, d2cVar3};
        Y = d2cVarArr;
        Z = new pz4(d2cVarArr);
        b = new bqc();
    }

    public d2c(String str, int i, String str2) {
        this.a = str2;
    }

    public static d2c valueOf(String str) {
        return (d2c) Enum.valueOf(d2c.class, str);
    }

    public static d2c[] values() {
        return (d2c[]) Y.clone();
    }
}
