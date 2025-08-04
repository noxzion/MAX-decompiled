package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class y0a {
    public static final y0a a;
    public static final y0a b;
    public static final /* synthetic */ y0a[] c;

    static {
        y0a y0aVar = new y0a("ICON", 0);
        a = y0aVar;
        y0a y0aVar2 = new y0a("ICON_WITH_TEXT", 1);
        b = y0aVar2;
        c = new y0a[]{y0aVar, y0aVar2};
    }

    public static y0a valueOf(String str) {
        return (y0a) Enum.valueOf(y0a.class, str);
    }

    public static y0a[] values() {
        return (y0a[]) c.clone();
    }
}
