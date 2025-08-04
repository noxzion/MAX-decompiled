package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class mdf {
    public static final mdf a;
    public static final mdf b;
    public static final mdf c;
    public static final /* synthetic */ mdf[] o;

    static {
        mdf mdfVar = new mdf("UNKNOWN", 0);
        a = mdfVar;
        mdf mdfVar2 = new mdf("VISIBLE", 1);
        b = mdfVar2;
        mdf mdfVar3 = new mdf("INVISIBLE", 2);
        c = mdfVar3;
        o = new mdf[]{mdfVar, mdfVar2, mdfVar3};
        values();
    }

    public static mdf valueOf(String str) {
        return (mdf) Enum.valueOf(mdf.class, str);
    }

    public static mdf[] values() {
        return (mdf[]) o.clone();
    }
}
