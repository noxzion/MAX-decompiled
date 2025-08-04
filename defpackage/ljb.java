package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ljb {
    public static final ljb a;
    public static final /* synthetic */ ljb[] b;

    static {
        ljb ljbVar = new ljb("DEFAULT", 0);
        a = ljbVar;
        ljb ljbVar2 = new ljb("UNMETERED_ONLY", 1);
        ljb ljbVar3 = new ljb("UNMETERED_OR_DAILY", 2);
        ljb ljbVar4 = new ljb("FAST_IF_RADIO_AWAKE", 3);
        ljb ljbVar5 = new ljb("NEVER", 4);
        ljb ljbVar6 = new ljb("UNRECOGNIZED", 5);
        b = new ljb[]{ljbVar, ljbVar2, ljbVar3, ljbVar4, ljbVar5, ljbVar6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, ljbVar);
        sparseArray.put(1, ljbVar2);
        sparseArray.put(2, ljbVar3);
        sparseArray.put(3, ljbVar4);
        sparseArray.put(4, ljbVar5);
        sparseArray.put(-1, ljbVar6);
    }

    public static ljb valueOf(String str) {
        return (ljb) Enum.valueOf(ljb.class, str);
    }

    public static ljb[] values() {
        return (ljb[]) b.clone();
    }
}
