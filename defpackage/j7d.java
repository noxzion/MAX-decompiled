package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class j7d {
    public static final j7d a;
    public static final j7d b;
    public static final /* synthetic */ j7d[] c;

    static {
        j7d j7dVar = new j7d("NONE", 0);
        a = j7dVar;
        j7d j7dVar2 = new j7d("DARK", 1);
        b = j7dVar2;
        c = new j7d[]{j7dVar, j7dVar2};
    }

    public static j7d valueOf(String str) {
        return (j7d) Enum.valueOf(j7d.class, str);
    }

    public static j7d[] values() {
        return (j7d[]) c.clone();
    }
}
