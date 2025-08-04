package defpackage;

import org.apache.http.client.methods.HttpDelete;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class uf3 {
    public static final uf3 X;
    public static final uf3 Y;
    public static final uf3 Z;
    public static final uf3 a;
    public static final uf3 b;
    public static final uf3 c;
    public static final uf3 o;
    public static final uf3 w0;
    public static final uf3 x0;
    public static final /* synthetic */ uf3[] y0;

    static {
        uf3 uf3Var = new uf3("OPEN_PROFILE", 0);
        a = uf3Var;
        uf3 uf3Var2 = new uf3("SHARE_CONTACT", 1);
        b = uf3Var2;
        uf3 uf3Var3 = new uf3("WRITE", 2);
        c = uf3Var3;
        uf3 uf3Var4 = new uf3("SELECT", 3);
        o = uf3Var4;
        uf3 uf3Var5 = new uf3("BLOCK", 4);
        X = uf3Var5;
        uf3 uf3Var6 = new uf3(HttpDelete.METHOD_NAME, 5);
        Y = uf3Var6;
        uf3 uf3Var7 = new uf3("AUDIO_CALL", 6);
        Z = uf3Var7;
        uf3 uf3Var8 = new uf3("VIDEO_CALL", 7);
        w0 = uf3Var8;
        uf3 uf3Var9 = new uf3("SUSPEND", 8);
        x0 = uf3Var9;
        y0 = new uf3[]{uf3Var, uf3Var2, uf3Var3, uf3Var4, uf3Var5, uf3Var6, uf3Var7, uf3Var8, uf3Var9};
    }

    public static uf3 valueOf(String str) {
        return (uf3) Enum.valueOf(uf3.class, str);
    }

    public static uf3[] values() {
        return (uf3[]) y0.clone();
    }
}
