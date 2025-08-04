package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class snc {
    public static final snc a;
    public static final snc b;
    public static final /* synthetic */ snc[] c;

    static {
        snc sncVar = new snc("PREVIEW_VIEW", 0);
        a = sncVar;
        snc sncVar2 = new snc("SCREEN_FLASH_VIEW", 1);
        b = sncVar2;
        c = new snc[]{sncVar, sncVar2};
    }

    public static snc valueOf(String str) {
        return (snc) Enum.valueOf(snc.class, str);
    }

    public static snc[] values() {
        return (snc[]) c.clone();
    }
}
