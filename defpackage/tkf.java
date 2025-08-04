package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class tkf implements kkf {
    public static final tkf b;
    public static final /* synthetic */ tkf[] c;
    public static final /* synthetic */ pz4 o;
    public final Integer a = null;

    static {
        tkf tkfVar = new tkf();
        b = tkfVar;
        tkf[] tkfVarArr = {tkfVar};
        c = tkfVarArr;
        o = new pz4(tkfVarArr);
    }

    public static tkf valueOf(String str) {
        return (tkf) Enum.valueOf(tkf.class, str);
    }

    public static tkf[] values() {
        return (tkf[]) c.clone();
    }

    @Override // defpackage.kkf
    public final Integer a() {
        return this.a;
    }

    @Override // defpackage.kkf
    public final String b() {
        return "WebAppRequestPhone";
    }

    @Override // defpackage.kkf
    public final String c() {
        return "request_phone";
    }
}
