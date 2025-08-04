package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fjf implements kkf {
    public static final y76 a;
    public static final fjf b;
    public static final /* synthetic */ fjf[] c;
    public static final /* synthetic */ pz4 o;

    static {
        fjf fjfVar = new fjf("DOWNLOAD_FILE", 0);
        b = fjfVar;
        fjf[] fjfVarArr = {fjfVar};
        c = fjfVarArr;
        o = new pz4(fjfVarArr);
        a = new y76(19);
    }

    public static fjf valueOf(String str) {
        return (fjf) Enum.valueOf(fjf.class, str);
    }

    public static fjf[] values() {
        return (fjf[]) c.clone();
    }

    @Override // defpackage.kkf
    public final Integer a() {
        return 12;
    }

    @Override // defpackage.kkf
    public final String b() {
        return "WebAppDownloadFile";
    }

    @Override // defpackage.kkf
    public final String c() {
        return "download_file";
    }
}
