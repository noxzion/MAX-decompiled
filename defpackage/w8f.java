package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class w8f {
    public static final w8f X;
    public static final /* synthetic */ w8f[] Y;
    public static final w8f a;
    public static final w8f b;
    public static final w8f c;
    public static final w8f o;

    static {
        w8f w8fVar = new w8f("VIDEO", 0);
        a = w8fVar;
        w8f w8fVar2 = new w8f("SCREEN_CAPTURE", 1);
        b = w8fVar2;
        w8f w8fVar3 = new w8f("ANIMOJI", 2);
        c = w8fVar3;
        w8f w8fVar4 = new w8f("MOVIE", 3);
        o = w8fVar4;
        w8f w8fVar5 = new w8f("STREAM", 4);
        X = w8fVar5;
        Y = new w8f[]{w8fVar, w8fVar2, w8fVar3, w8fVar4, w8fVar5};
    }

    public static w8f valueOf(String str) {
        return (w8f) Enum.valueOf(w8f.class, str);
    }

    public static w8f[] values() {
        return (w8f[]) Y.clone();
    }
}
