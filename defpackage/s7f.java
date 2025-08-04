package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class s7f {
    public static final /* synthetic */ s7f[] a = {new s7f("LOWEST", 0), new s7f("HIGHEST", 1), new s7f("MAX_QVGA", 2), new s7f("MAX_480P", 3), new s7f("MAX_720P", 4), new s7f("MAX_1080P", 5), new s7f("MAX_2160P", 6)};

    /* JADX INFO: Fake field, exist only in values array */
    s7f EF5;

    public static s7f valueOf(String str) {
        return (s7f) Enum.valueOf(s7f.class, str);
    }

    public static s7f[] values() {
        return (s7f[]) a.clone();
    }
}
