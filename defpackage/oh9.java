package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class oh9 {
    public static final SparseArray a;
    public static final /* synthetic */ oh9[] b;

    /* JADX INFO: Fake field, exist only in values array */
    oh9 EF15;

    static {
        oh9 oh9Var = new oh9("MOBILE", 0);
        oh9 oh9Var2 = new oh9("WIFI", 1);
        oh9 oh9Var3 = new oh9("MOBILE_MMS", 2);
        oh9 oh9Var4 = new oh9("MOBILE_SUPL", 3);
        oh9 oh9Var5 = new oh9("MOBILE_DUN", 4);
        oh9 oh9Var6 = new oh9("MOBILE_HIPRI", 5);
        oh9 oh9Var7 = new oh9("WIMAX", 6);
        oh9 oh9Var8 = new oh9("BLUETOOTH", 7);
        oh9 oh9Var9 = new oh9("DUMMY", 8);
        oh9 oh9Var10 = new oh9("ETHERNET", 9);
        oh9 oh9Var11 = new oh9("MOBILE_FOTA", 10);
        oh9 oh9Var12 = new oh9("MOBILE_IMS", 11);
        oh9 oh9Var13 = new oh9("MOBILE_CBS", 12);
        oh9 oh9Var14 = new oh9("WIFI_P2P", 13);
        oh9 oh9Var15 = new oh9("MOBILE_IA", 14);
        oh9 oh9Var16 = new oh9("MOBILE_EMERGENCY", 15);
        oh9 oh9Var17 = new oh9("PROXY", 16);
        oh9 oh9Var18 = new oh9("VPN", 17);
        oh9 oh9Var19 = new oh9("NONE", 18);
        b = new oh9[]{oh9Var, oh9Var2, oh9Var3, oh9Var4, oh9Var5, oh9Var6, oh9Var7, oh9Var8, oh9Var9, oh9Var10, oh9Var11, oh9Var12, oh9Var13, oh9Var14, oh9Var15, oh9Var16, oh9Var17, oh9Var18, oh9Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, oh9Var);
        sparseArray.put(1, oh9Var2);
        sparseArray.put(2, oh9Var3);
        sparseArray.put(3, oh9Var4);
        sparseArray.put(4, oh9Var5);
        sparseArray.put(5, oh9Var6);
        sparseArray.put(6, oh9Var7);
        sparseArray.put(7, oh9Var8);
        sparseArray.put(8, oh9Var9);
        sparseArray.put(9, oh9Var10);
        sparseArray.put(10, oh9Var11);
        sparseArray.put(11, oh9Var12);
        sparseArray.put(12, oh9Var13);
        sparseArray.put(13, oh9Var14);
        sparseArray.put(14, oh9Var15);
        sparseArray.put(15, oh9Var16);
        sparseArray.put(16, oh9Var17);
        sparseArray.put(17, oh9Var18);
        sparseArray.put(-1, oh9Var19);
    }

    public static oh9 valueOf(String str) {
        return (oh9) Enum.valueOf(oh9.class, str);
    }

    public static oh9[] values() {
        return (oh9[]) b.clone();
    }
}
