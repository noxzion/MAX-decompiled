package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class hkf implements kkf {
    public static final /* synthetic */ hkf[] X;
    public static final /* synthetic */ pz4 Y;
    public static final gf6 o;
    public final String a;
    public final String b;
    public final Integer c = null;

    static {
        hkf[] hkfVarArr = {new hkf("OPEN_LINK", 0, "WebAppOpenLink", "open_link"), new hkf("OPEN_MAX_LINK", 1, "WebAppOpenMaxLink", "open_max_link")};
        X = hkfVarArr;
        Y = new pz4(hkfVarArr);
        o = new gf6(19);
    }

    public hkf(String str, int i, String str2, String str3) {
        this.a = str2;
        this.b = str3;
    }

    public static hkf valueOf(String str) {
        return (hkf) Enum.valueOf(hkf.class, str);
    }

    public static hkf[] values() {
        return (hkf[]) X.clone();
    }

    @Override // defpackage.kkf
    public final Integer a() {
        return this.c;
    }

    @Override // defpackage.kkf
    public final String b() {
        return this.a;
    }

    @Override // defpackage.kkf
    public final String c() {
        return this.b;
    }
}
