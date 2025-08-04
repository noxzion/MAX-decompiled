package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a3d {
    public static final /* synthetic */ a3d[] X;
    public static final a3d a;
    public static final a3d b;
    public static final a3d c;
    public static final a3d o;

    static {
        a3d a3dVar = new a3d("UPDATE", 0);
        a = a3dVar;
        a3d a3dVar2 = new a3d("REMOVE", 1);
        b = a3dVar2;
        a3d a3dVar3 = new a3d("ACTIVATE", 2);
        c = a3dVar3;
        a3d a3dVar4 = new a3d("TIMEOUT", 3);
        o = a3dVar4;
        X = new a3d[]{a3dVar, a3dVar2, a3dVar3, a3dVar4};
    }

    public static a3d valueOf(String str) {
        return (a3d) Enum.valueOf(a3d.class, str);
    }

    public static a3d[] values() {
        return (a3d[]) X.clone();
    }
}
