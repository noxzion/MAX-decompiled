package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o77 {
    public static final /* synthetic */ o77[] a = {new o77("PUBLIC", 0), new o77("PROTECTED", 1), new o77("INTERNAL", 2), new o77("PRIVATE", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    o77 EF5;

    public static o77 valueOf(String str) {
        return (o77) Enum.valueOf(o77.class, str);
    }

    public static o77[] values() {
        return (o77[]) a.clone();
    }
}
