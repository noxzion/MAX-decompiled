package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class uxb {
    public static final uxb A0;
    public static final uxb B0;
    public static final /* synthetic */ uxb[] C0;
    public static final /* synthetic */ pz4 D0;
    public static final uxb X;
    public static final uxb Y;
    public static final uxb Z;
    public static final smc b;
    public static final uxb c;
    public static final uxb o;
    public static final uxb w0;
    public static final uxb x0;
    public static final uxb y0;
    public static final uxb z0;
    public final String a;

    static {
        uxb uxbVar = new uxb("AUDIO_FREEZES", 0, "AUDIO_FREEZES");
        c = uxbVar;
        uxb uxbVar2 = new uxb("AUDIO_CALL_INTERRUPTION", 1, "AUDIO_CALL_INTERRUPTION");
        o = uxbVar2;
        uxb uxbVar3 = new uxb("VOICE_COMMUNICATION_PROBLEM", 2, "VOICE_COMMUNICATION_PROBLEM");
        X = uxbVar3;
        uxb uxbVar4 = new uxb("AUDIO_QUALITY", 3, "AUDIO_QUALITY");
        Y = uxbVar4;
        uxb uxbVar5 = new uxb("AUDIO_ECHO", 4, "AUDIO_ECHO");
        Z = uxbVar5;
        uxb uxbVar6 = new uxb("VIDEO_FREEZES", 5, "VIDEO_FREEZES");
        w0 = uxbVar6;
        uxb uxbVar7 = new uxb("VIDEO_QUALITY", 6, "VIDEO_QUALITY");
        x0 = uxbVar7;
        uxb uxbVar8 = new uxb("VIDEO_SYNC", 7, "VIDEO_SYNC");
        y0 = uxbVar8;
        uxb uxbVar9 = new uxb("VIDEO_CALL_INTERRUPTION", 8, "VIDEO_CALL_INTERRUPTION");
        z0 = uxbVar9;
        uxb uxbVar10 = new uxb("USERS_FREEZES", 9, "USERS_FREEZES");
        A0 = uxbVar10;
        uxb uxbVar11 = new uxb("OTHER", 10, null);
        B0 = uxbVar11;
        uxb[] uxbVarArr = {uxbVar, uxbVar2, uxbVar3, uxbVar4, uxbVar5, uxbVar6, uxbVar7, uxbVar8, uxbVar9, uxbVar10, uxbVar11};
        C0 = uxbVarArr;
        D0 = new pz4(uxbVarArr);
        b = new smc(15);
    }

    public uxb(String str, int i, String str2) {
        this.a = str2;
    }

    public static uxb valueOf(String str) {
        return (uxb) Enum.valueOf(uxb.class, str);
    }

    public static uxb[] values() {
        return (uxb[]) C0.clone();
    }
}
