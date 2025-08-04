package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class mva {
    public static final mva a;
    public static final mva b;
    public static final /* synthetic */ mva[] c;

    static {
        mva mvaVar = new mva("COVER", 0);
        a = mvaVar;
        mva mvaVar2 = new mva("FIT", 1);
        b = mvaVar2;
        c = new mva[]{mvaVar, mvaVar2};
    }

    public static mva valueOf(String str) {
        return (mva) Enum.valueOf(mva.class, str);
    }

    public static mva[] values() {
        return (mva[]) c.clone();
    }
}
