package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p3b {
    public static final p3b a;
    public static final p3b b;
    public static final /* synthetic */ p3b[] c;

    static {
        p3b p3bVar = new p3b("Gallery", 0);
        a = p3bVar;
        p3b p3bVar2 = new p3b("Permissions", 1);
        b = p3bVar2;
        c = new p3b[]{p3bVar, p3bVar2};
    }

    public static p3b valueOf(String str) {
        return (p3b) Enum.valueOf(p3b.class, str);
    }

    public static p3b[] values() {
        return (p3b[]) c.clone();
    }
}
