package defpackage;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c36 implements Comparator {
    public static final c36 a;
    public static final /* synthetic */ c36[] b;

    static {
        c36 c36Var = new c36("INSTANCE", 0);
        a = c36Var;
        b = new c36[]{c36Var};
    }

    public static c36 valueOf(String str) {
        return (c36) Enum.valueOf(c36.class, str);
    }

    public static c36[] values() {
        return (c36[]) b.clone();
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((Comparable) obj).compareTo(obj2);
    }
}
