package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class rye {
    public static final rye X;
    public static final rye Y;
    public static final /* synthetic */ rye[] Z;
    public static final rye a;
    public static final rye b;
    public static final rye c;
    public static final rye o;

    static {
        rye ryeVar = new rye("IMAGE_CAPTURE", 0);
        a = ryeVar;
        rye ryeVar2 = new rye("PREVIEW", 1);
        b = ryeVar2;
        rye ryeVar3 = new rye("IMAGE_ANALYSIS", 2);
        c = ryeVar3;
        rye ryeVar4 = new rye("VIDEO_CAPTURE", 3);
        o = ryeVar4;
        rye ryeVar5 = new rye("STREAM_SHARING", 4);
        X = ryeVar5;
        rye ryeVar6 = new rye("METERING_REPEATING", 5);
        Y = ryeVar6;
        Z = new rye[]{ryeVar, ryeVar2, ryeVar3, ryeVar4, ryeVar5, ryeVar6};
    }

    public static rye valueOf(String str) {
        return (rye) Enum.valueOf(rye.class, str);
    }

    public static rye[] values() {
        return (rye[]) Z.clone();
    }
}
