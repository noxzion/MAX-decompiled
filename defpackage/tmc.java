package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class tmc {
    public static final tmc a;
    public static final tmc b;
    public static final tmc c;
    public static final /* synthetic */ tmc[] o;

    static {
        tmc tmcVar = new tmc("NETWORK_UNMETERED", 0);
        a = tmcVar;
        tmc tmcVar2 = new tmc("DEVICE_IDLE", 1);
        b = tmcVar2;
        tmc tmcVar3 = new tmc("DEVICE_CHARGING", 2);
        c = tmcVar3;
        o = new tmc[]{tmcVar, tmcVar2, tmcVar3};
    }

    public static tmc valueOf(String str) {
        return (tmc) Enum.valueOf(tmc.class, str);
    }

    public static tmc[] values() {
        return (tmc[]) o.clone();
    }
}
