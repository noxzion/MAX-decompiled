package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class phf implements kkf {
    public static final phf X;
    public static final phf Y;
    public static final phf Z;
    public static final phf o;
    public static final phf w0;
    public static final /* synthetic */ phf[] x0;
    public static final /* synthetic */ pz4 y0;
    public final String a;
    public final String b;
    public final Integer c;

    static {
        phf phfVar = new phf("GET_INFO", 0, "WebAppBiometryGetInfo", "biometry_get_info", 8);
        o = phfVar;
        phf phfVar2 = new phf("REQUEST_ACCESS", 1, "WebAppBiometryRequestAccess", "biometry_request_access", 9);
        X = phfVar2;
        phf phfVar3 = new phf("UPDATE_TOKEN", 2, "WebAppBiometryUpdateToken", "biometry_update_token", 10);
        Y = phfVar3;
        phf phfVar4 = new phf("REQUEST_AUTH", 3, "WebAppBiometryRequestAuth", "biometry_request_auth", 11);
        Z = phfVar4;
        phf phfVar5 = new phf("OPEN_SETTINGS", 4, "WebAppBiometryOpenSettings", "biometry_open_settings", 13);
        w0 = phfVar5;
        phf[] phfVarArr = {phfVar, phfVar2, phfVar3, phfVar4, phfVar5};
        x0 = phfVarArr;
        y0 = new pz4(phfVarArr);
    }

    public phf(String str, int i, String str2, String str3, Integer num) {
        this.a = str2;
        this.b = str3;
        this.c = num;
    }

    public static phf valueOf(String str) {
        return (phf) Enum.valueOf(phf.class, str);
    }

    public static phf[] values() {
        return (phf[]) x0.clone();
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
