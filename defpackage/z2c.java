package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class z2c {
    public static final z2c a;
    public static final z2c b;
    public static final /* synthetic */ z2c[] c;

    static {
        z2c z2cVar = new z2c("VIDEO_MSG", 0);
        a = z2cVar;
        z2c z2cVar2 = new z2c("AUDIO_MSG", 1);
        b = z2cVar2;
        c = new z2c[]{z2cVar, z2cVar2};
    }

    public static z2c valueOf(String str) {
        return (z2c) Enum.valueOf(z2c.class, str);
    }

    public static z2c[] values() {
        return (z2c[]) c.clone();
    }
}
