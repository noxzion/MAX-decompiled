package defpackage;

import org.apache.http.client.methods.HttpDelete;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class br5 {
    public static final br5 a;
    public static final br5 b;
    public static final /* synthetic */ br5[] c;

    static {
        br5 br5Var = new br5("EDIT", 0);
        a = br5Var;
        br5 br5Var2 = new br5(HttpDelete.METHOD_NAME, 1);
        b = br5Var2;
        c = new br5[]{br5Var, br5Var2};
    }

    public static br5 valueOf(String str) {
        return (br5) Enum.valueOf(br5.class, str);
    }

    public static br5[] values() {
        return (br5[]) c.clone();
    }
}
