package defpackage;

import java.util.LinkedHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class dte {
    public static final /* synthetic */ dte[] A0;
    public static final dte X;
    public static final dte Y;
    public static final dte Z;
    public static final jk9 b;
    public static final LinkedHashMap c;
    public static final dte o;
    public static final dte w0;
    public static final dte x0;
    public static final dte y0;
    public static final dte z0;
    public final int a;

    static {
        dte dteVar = new dte("INTEGER", 0, 0);
        o = dteVar;
        dte dteVar2 = new dte("FLOAT", 1, 1);
        X = dteVar2;
        dte dteVar3 = new dte("LONG", 2, 2);
        Y = dteVar3;
        dte dteVar4 = new dte("STRING", 3, 3);
        Z = dteVar4;
        dte dteVar5 = new dte("STRINGS_SET", 4, 4);
        w0 = dteVar5;
        dte dteVar6 = new dte("BOOLEAN", 5, 5);
        x0 = dteVar6;
        dte dteVar7 = new dte("BIG_STRING", 6, 16);
        y0 = dteVar7;
        dte dteVar8 = new dte("BIG_STRINGS_SET", 7, 17);
        z0 = dteVar8;
        dte[] dteVarArr = {dteVar, dteVar2, dteVar3, dteVar4, dteVar5, dteVar6, dteVar7, dteVar8};
        A0 = dteVarArr;
        pz4 pz4Var = new pz4(dteVarArr);
        b = new jk9();
        int iS = ju7.S(q23.H(pz4Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS >= 16 ? iS : 16);
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            Object next = u1Var.next();
            linkedHashMap.put(Integer.valueOf(((dte) next).a), next);
        }
        c = linkedHashMap;
    }

    public dte(String str, int i, int i2) {
        this.a = i2;
    }

    public static dte valueOf(String str) {
        return (dte) Enum.valueOf(dte.class, str);
    }

    public static dte[] values() {
        return (dte[]) A0.clone();
    }

    public final int a() {
        return this == z0 ? y0.a() : this.a;
    }
}
