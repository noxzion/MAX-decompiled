package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class tcd {
    public static final tcd a;
    public static final /* synthetic */ tcd[] b;

    static {
        tcd tcdVar = new tcd("START", 0);
        a = tcdVar;
        b = new tcd[]{tcdVar, new tcd("STOP", 1), new tcd("STOP_AND_RESET_REPLAY_CACHE", 2)};
    }

    public static tcd valueOf(String str) {
        return (tcd) Enum.valueOf(tcd.class, str);
    }

    public static tcd[] values() {
        return (tcd[]) b.clone();
    }
}
