package defpackage;

/* loaded from: classes2.dex */
public enum wt0 {
    DEFAULT("DEFAULT"),
    POSITIVE("POSITIVE"),
    NEGATIVE("NEGATIVE"),
    UNKNOWN("UNKNOWN");

    public static final wt0[] Y = values();
    public final String a;

    wt0(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return wn6.l(new StringBuilder("{value='"), this.a, "'}");
    }
}
