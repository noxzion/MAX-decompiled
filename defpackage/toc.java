package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class toc {
    public static final toc a;
    public static final toc b;
    public static final toc c;
    public static final /* synthetic */ toc[] o;

    static {
        toc tocVar = new toc("UNREAD", 0);
        a = tocVar;
        toc tocVar2 = new toc("MENTION", 1);
        b = tocVar2;
        toc tocVar3 = new toc("REACTION", 2);
        c = tocVar3;
        o = new toc[]{tocVar, tocVar2, tocVar3};
    }

    public static toc valueOf(String str) {
        return (toc) Enum.valueOf(toc.class, str);
    }

    public static toc[] values() {
        return (toc[]) o.clone();
    }
}
