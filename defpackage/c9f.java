package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c9f {
    public static final c9f a;
    public static final c9f b;
    public static final /* synthetic */ c9f[] c;

    static {
        c9f c9fVar = new c9f("ASPECT_RATIO", 0);
        a = c9fVar;
        c9f c9fVar2 = new c9f("FILL", 1);
        b = c9fVar2;
        c = new c9f[]{c9fVar, c9fVar2};
    }

    public static c9f valueOf(String str) {
        return (c9f) Enum.valueOf(c9f.class, str);
    }

    public static c9f[] values() {
        return (c9f[]) c.clone();
    }
}
