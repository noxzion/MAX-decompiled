package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ak4 {
    public static final ak4 X;
    public static final ak4 Y;
    public static final ak4 Z;
    public static final bqc a;
    public static final ak4 b;
    public static final ak4 c;
    public static final ak4 o;
    public static final ak4 w0;
    public static final /* synthetic */ ak4[] x0;
    public static final /* synthetic */ pz4 y0;

    static {
        ak4 ak4Var = new ak4("SHARE_VIDEO", 0);
        b = ak4Var;
        ak4 ak4Var2 = new ak4("DOWNLOAD_VIDEO", 1);
        c = ak4Var2;
        ak4 ak4Var3 = new ak4("SHARE_PHOTO", 2);
        o = ak4Var3;
        ak4 ak4Var4 = new ak4("DOWNLOAD_PHOTO", 3);
        X = ak4Var4;
        ak4 ak4Var5 = new ak4("SHARE_GIF", 4);
        Y = ak4Var5;
        ak4 ak4Var6 = new ak4("DOWNLOAD_GIF", 5);
        Z = ak4Var6;
        ak4 ak4Var7 = new ak4("SHARE_FILE", 6);
        w0 = ak4Var7;
        ak4[] ak4VarArr = {ak4Var, ak4Var2, ak4Var3, ak4Var4, ak4Var5, ak4Var6, ak4Var7};
        x0 = ak4VarArr;
        y0 = new pz4(ak4VarArr);
        a = new bqc();
    }

    public static ak4 valueOf(String str) {
        return (ak4) Enum.valueOf(ak4.class, str);
    }

    public static ak4[] values() {
        return (ak4[]) x0.clone();
    }
}
