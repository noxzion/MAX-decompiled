package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class nh9 {
    public static final SparseArray a;
    public static final /* synthetic */ nh9[] b;

    /* JADX INFO: Fake field, exist only in values array */
    nh9 EF15;

    static {
        nh9 nh9Var = new nh9("UNKNOWN_MOBILE_SUBTYPE", 0);
        nh9 nh9Var2 = new nh9("GPRS", 1);
        nh9 nh9Var3 = new nh9("EDGE", 2);
        nh9 nh9Var4 = new nh9("UMTS", 3);
        nh9 nh9Var5 = new nh9("CDMA", 4);
        nh9 nh9Var6 = new nh9("EVDO_0", 5);
        nh9 nh9Var7 = new nh9("EVDO_A", 6);
        nh9 nh9Var8 = new nh9("RTT", 7);
        nh9 nh9Var9 = new nh9("HSDPA", 8);
        nh9 nh9Var10 = new nh9("HSUPA", 9);
        nh9 nh9Var11 = new nh9("HSPA", 10);
        nh9 nh9Var12 = new nh9("IDEN", 11);
        nh9 nh9Var13 = new nh9("EVDO_B", 12);
        nh9 nh9Var14 = new nh9("LTE", 13);
        nh9 nh9Var15 = new nh9("EHRPD", 14);
        nh9 nh9Var16 = new nh9("HSPAP", 15);
        nh9 nh9Var17 = new nh9("GSM", 16);
        nh9 nh9Var18 = new nh9("TD_SCDMA", 17);
        nh9 nh9Var19 = new nh9("IWLAN", 18);
        nh9 nh9Var20 = new nh9("LTE_CA", 19);
        b = new nh9[]{nh9Var, nh9Var2, nh9Var3, nh9Var4, nh9Var5, nh9Var6, nh9Var7, nh9Var8, nh9Var9, nh9Var10, nh9Var11, nh9Var12, nh9Var13, nh9Var14, nh9Var15, nh9Var16, nh9Var17, nh9Var18, nh9Var19, nh9Var20, new nh9("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, nh9Var);
        sparseArray.put(1, nh9Var2);
        sparseArray.put(2, nh9Var3);
        sparseArray.put(3, nh9Var4);
        sparseArray.put(4, nh9Var5);
        sparseArray.put(5, nh9Var6);
        sparseArray.put(6, nh9Var7);
        sparseArray.put(7, nh9Var8);
        sparseArray.put(8, nh9Var9);
        sparseArray.put(9, nh9Var10);
        sparseArray.put(10, nh9Var11);
        sparseArray.put(11, nh9Var12);
        sparseArray.put(12, nh9Var13);
        sparseArray.put(13, nh9Var14);
        sparseArray.put(14, nh9Var15);
        sparseArray.put(15, nh9Var16);
        sparseArray.put(16, nh9Var17);
        sparseArray.put(17, nh9Var18);
        sparseArray.put(18, nh9Var19);
        sparseArray.put(19, nh9Var20);
    }

    public static nh9 valueOf(String str) {
        return (nh9) Enum.valueOf(nh9.class, str);
    }

    public static nh9[] values() {
        return (nh9[]) b.clone();
    }
}
