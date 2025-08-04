package defpackage;

import java.util.HashSet;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a36 implements q3e {
    public static final a36 a;
    public static final /* synthetic */ a36[] b;

    static {
        a36 a36Var = new a36("INSTANCE", 0);
        a = a36Var;
        b = new a36[]{a36Var};
    }

    public static a36 valueOf(String str) {
        return (a36) Enum.valueOf(a36.class, str);
    }

    public static a36[] values() {
        return (a36[]) b.clone();
    }

    @Override // defpackage.q3e
    public final Object get() {
        return new HashSet();
    }
}
