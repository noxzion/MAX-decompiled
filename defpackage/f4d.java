package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class f4d {
    public static final f4d A0;
    public static final f4d B0;
    public static final f4d C0;
    public static final /* synthetic */ f4d[] D0;
    public static final /* synthetic */ pz4 E0;
    public static final f4d X;
    public static final f4d Y;
    public static final f4d Z;
    public static final kk9 b;
    public static final f4d c;
    public static final f4d o;
    public static final f4d w0;
    public static final f4d x0;
    public static final f4d y0;
    public static final f4d z0;
    public final long a = ordinal();

    static {
        f4d f4dVar = new f4d("FOLDERS", 0);
        c = f4dVar;
        f4d f4dVar2 = new f4d("APPEARANCE", 1);
        o = f4dVar2;
        f4d f4dVar3 = new f4d("NOTIFICATIONS", 2);
        X = f4dVar3;
        f4d f4dVar4 = new f4d("PRIVACY", 3);
        Y = f4dVar4;
        f4d f4dVar5 = new f4d("MESSAGES", 4);
        Z = f4dVar5;
        f4d f4dVar6 = new f4d("SAVED_MESSAGES", 5);
        w0 = f4dVar6;
        f4d f4dVar7 = new f4d("BATTERY", 6);
        x0 = f4dVar7;
        f4d f4dVar8 = new f4d("STORAGE", 7);
        y0 = f4dVar8;
        f4d f4dVar9 = new f4d("SUPPORT", 8);
        z0 = f4dVar9;
        f4d f4dVar10 = new f4d("ABOUT", 9);
        A0 = f4dVar10;
        f4d f4dVar11 = new f4d("DEV_MENU", 10);
        B0 = f4dVar11;
        f4d f4dVar12 = new f4d("ESIA_CONNECT", 11);
        C0 = f4dVar12;
        f4d[] f4dVarArr = {f4dVar, f4dVar2, f4dVar3, f4dVar4, f4dVar5, f4dVar6, f4dVar7, f4dVar8, f4dVar9, f4dVar10, f4dVar11, f4dVar12};
        D0 = f4dVarArr;
        E0 = new pz4(f4dVarArr);
        b = new kk9();
    }

    public f4d(String str, int i) {
    }

    public static f4d valueOf(String str) {
        return (f4d) Enum.valueOf(f4d.class, str);
    }

    public static f4d[] values() {
        return (f4d[]) D0.clone();
    }
}
