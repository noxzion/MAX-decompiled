package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j3b {
    public static final j3b a;
    public static final j3b b;
    public static final /* synthetic */ j3b[] c;

    static {
        j3b j3bVar = new j3b("IDLE", 0);
        a = j3bVar;
        j3b j3bVar2 = new j3b("STREAMING", 1);
        b = j3bVar2;
        c = new j3b[]{j3bVar, j3bVar2};
    }

    public static j3b valueOf(String str) {
        return (j3b) Enum.valueOf(j3b.class, str);
    }

    public static j3b[] values() {
        return (j3b[]) c.clone();
    }
}
