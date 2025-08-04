package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class qz {
    public static final qz a;
    public static final qz b;
    public static final /* synthetic */ qz[] c;

    static {
        qz qzVar = new qz("Media", 0);
        a = qzVar;
        qz qzVar2 = new qz("Files", 1);
        b = qzVar2;
        c = new qz[]{qzVar, qzVar2};
    }

    public static qz valueOf(String str) {
        return (qz) Enum.valueOf(qz.class, str);
    }

    public static qz[] values() {
        return (qz[]) c.clone();
    }
}
